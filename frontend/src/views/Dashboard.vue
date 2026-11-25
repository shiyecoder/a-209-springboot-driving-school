<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6" v-for="(stat, index) in stats" :key="index">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" :style="{ backgroundColor: stat.color }">
              <el-icon :size="30">
                <component :is="stat.icon" />
              </el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stat.value }}</div>
              <div class="stat-label">{{ stat.label }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>学员学习状态统计</span>
          </template>
          <div ref="statusChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>课程预约趋势</span>
          </template>
          <div ref="appointmentChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>考试通过率统计</span>
          </template>
          <div ref="examPassChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>每月预约数量统计</span>
          </template>
          <div ref="monthlyAppointmentChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>教练工作量统计</span>
          </template>
          <div ref="coachWorkloadChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>学员年龄分布</span>
          </template>
          <div ref="ageDistributionChartRef" style="height: 300px"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>课程类型学习进度</span>
          </template>
          <div ref="courseProgressChartRef" style="height: 350px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import { User, Avatar, Calendar, DocumentChecked } from '@element-plus/icons-vue'
import { getDashboardStatistics } from '../api/statistics'
import { ElMessage } from 'element-plus'

export default {
  name: 'DashboardView',
  components: {
    User,
    Avatar,
    Calendar,
    DocumentChecked
  },
  setup() {
    const statusChartRef = ref(null)
    const appointmentChartRef = ref(null)
    const examPassChartRef = ref(null)
    const monthlyAppointmentChartRef = ref(null)
    const coachWorkloadChartRef = ref(null)
    const ageDistributionChartRef = ref(null)
    const courseProgressChartRef = ref(null)

    const stats = ref([
      { label: '学员总数', value: 0, icon: User, color: '#409eff' },
      { label: '教练总数', value: 0, icon: Avatar, color: '#67c23a' },
      { label: '今日预约', value: 0, icon: Calendar, color: '#e6a23c' },
      { label: '待审核', value: 0, icon: DocumentChecked, color: '#f56c6c' }
    ])

    // 加载统计数据
    const loadStatistics = async () => {
      try {
        const res = await getDashboardStatistics()
        if (res.code === 200 && res.data) {
          stats.value[0].value = res.data.totalStudents || 0
          stats.value[1].value = res.data.totalCoaches || 0
          stats.value[2].value = res.data.todayAppointments || 0
          stats.value[3].value = res.data.pendingCoaches || 0
        }
      } catch (error) {
        console.error('加载统计数据失败:', error)
        ElMessage.error('加载统计数据失败')
      }
    }

    const initCharts = () => {
      // 等待DOM渲染完成
      setTimeout(() => {
        if (!statusChartRef.value || !appointmentChartRef.value) return
        
        // 1. 学员学习状态统计（饼图）
        const statusChart = echarts.init(statusChartRef.value)
        statusChart.setOption({
          tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b}: {c} ({d}%)'
          },
          legend: {
            orient: 'vertical',
            left: 'left'
          },
          series: [
            {
              name: '学习状态',
              type: 'pie',
              radius: ['40%', '70%'],
              avoidLabelOverlap: false,
              itemStyle: {
                borderRadius: 10,
                borderColor: '#fff',
                borderWidth: 2
              },
              label: {
                show: true,
                formatter: '{b}: {c}\n({d}%)'
              },
              emphasis: {
                label: {
                  show: true,
                  fontSize: 16,
                  fontWeight: 'bold'
                }
              },
              data: [
                { value: 45, name: '待学', itemStyle: { color: '#909399' } },
                { value: 78, name: '在学', itemStyle: { color: '#409eff' } },
                { value: 33, name: '结业', itemStyle: { color: '#67c23a' } }
              ]
            }
          ]
        })

        // 2. 课程预约趋势（折线图）
        const appointmentChart = echarts.init(appointmentChartRef.value)
        appointmentChart.setOption({
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'cross'
            }
          },
          grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
          },
          xAxis: {
            type: 'category',
            boundaryGap: false,
            data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
          },
          yAxis: {
            type: 'value'
          },
          series: [
            {
              name: '预约数量',
              type: 'line',
              stack: 'Total',
              smooth: true,
              lineStyle: {
                width: 3
              },
              showSymbol: false,
              areaStyle: {
                opacity: 0.8,
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                  { offset: 0, color: '#409eff' },
                  { offset: 1, color: '#c6e2ff' }
                ])
              },
              data: [20, 32, 28, 35, 40, 45, 38]
            }
          ]
        })

        // 3. 考试通过率统计（饼图）
        if (examPassChartRef.value) {
          const examPassChart = echarts.init(examPassChartRef.value)
          examPassChart.setOption({
            tooltip: {
              trigger: 'item',
              formatter: '{a} <br/>{b}: {c}人 ({d}%)'
            },
            legend: {
              bottom: '5%',
              left: 'center'
            },
            series: [
              {
                name: '考试通过率',
                type: 'pie',
                radius: ['50%', '70%'],
                avoidLabelOverlap: false,
                itemStyle: {
                  borderRadius: 10,
                  borderColor: '#fff',
                  borderWidth: 2
                },
                label: {
                  show: true,
                  formatter: '{b}\n{d}%'
                },
                data: [
                  { value: 142, name: '已通过', itemStyle: { color: '#67c23a' } },
                  { value: 14, name: '未通过', itemStyle: { color: '#f56c6c' } }
                ]
              }
            ]
          })
        }

        // 4. 每月预约数量统计（柱状图）
        if (monthlyAppointmentChartRef.value) {
          const monthlyChart = echarts.init(monthlyAppointmentChartRef.value)
          monthlyChart.setOption({
            tooltip: {
              trigger: 'axis',
              axisPointer: {
                type: 'shadow'
              }
            },
            grid: {
              left: '3%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            xAxis: {
              type: 'category',
              data: ['1月', '2月', '3月', '4月', '5月', '6月'],
              axisTick: {
                alignWithLabel: true
              }
            },
            yAxis: {
              type: 'value'
            },
            series: [
              {
                name: '预约数量',
                type: 'bar',
                barWidth: '60%',
                itemStyle: {
                  borderRadius: [4, 4, 0, 0],
                  color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                    { offset: 0, color: '#409eff' },
                    { offset: 1, color: '#79bbff' }
                  ])
                },
                data: [120, 135, 145, 158, 142, 165]
              }
            ]
          })
        }

        // 5. 教练工作量统计（柱状图）
        if (coachWorkloadChartRef.value) {
          const coachChart = echarts.init(coachWorkloadChartRef.value)
          coachChart.setOption({
            tooltip: {
              trigger: 'axis',
              axisPointer: {
                type: 'shadow'
              }
            },
            grid: {
              left: '3%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            xAxis: {
              type: 'category',
              data: ['王教练', '李教练', '张教练', '刘教练', '陈教练']
            },
            yAxis: {
              type: 'value',
              name: '学员数'
            },
            series: [
              {
                name: '负责学员数',
                type: 'bar',
                itemStyle: {
                  color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                    { offset: 0, color: '#67c23a' },
                    { offset: 1, color: '#95d475' }
                  ])
                },
                data: [18, 22, 15, 20, 12]
              }
            ]
          })
        }

        // 6. 学员年龄分布（饼图）
        if (ageDistributionChartRef.value) {
          const ageChart = echarts.init(ageDistributionChartRef.value)
          ageChart.setOption({
            tooltip: {
              trigger: 'item',
              formatter: '{a} <br/>{b}: {c}人 ({d}%)'
            },
            legend: {
              orient: 'vertical',
              left: 'left'
            },
            series: [
              {
                name: '年龄分布',
                type: 'pie',
                radius: '60%',
                data: [
                  { value: 45, name: '18-22岁', itemStyle: { color: '#409eff' } },
                  { value: 68, name: '23-25岁', itemStyle: { color: '#67c23a' } },
                  { value: 32, name: '26-30岁', itemStyle: { color: '#e6a23c' } },
                  { value: 11, name: '30岁以上', itemStyle: { color: '#f56c6c' } }
                ],
                emphasis: {
                  itemStyle: {
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                  }
                }
              }
            ]
          })
        }

        // 7. 课程类型学习进度（堆叠柱状图）
        if (courseProgressChartRef.value) {
          const courseChart = echarts.init(courseProgressChartRef.value)
          courseChart.setOption({
            tooltip: {
              trigger: 'axis',
              axisPointer: {
                type: 'shadow'
              }
            },
            legend: {
              data: ['已完成', '进行中', '未开始']
            },
            grid: {
              left: '3%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            xAxis: {
              type: 'category',
              data: ['科目一', '科目二', '科目三', '科目四']
            },
            yAxis: {
              type: 'value',
              name: '学员数'
            },
            series: [
              {
                name: '已完成',
                type: 'bar',
                stack: '总量',
                itemStyle: { color: '#67c23a' },
                data: [120, 85, 45, 30]
              },
              {
                name: '进行中',
                type: 'bar',
                stack: '总量',
                itemStyle: { color: '#409eff' },
                data: [20, 50, 35, 10]
              },
              {
                name: '未开始',
                type: 'bar',
                stack: '总量',
                itemStyle: { color: '#e4e7ed' },
                data: [16, 21, 20, 10]
              }
            ]
          })
        }
      }, 100)
    }

    onMounted(() => {
      loadStatistics()
      initCharts()
    })

    return {
      stats,
      statusChartRef,
      appointmentChartRef,
      examPassChartRef,
      monthlyAppointmentChartRef,
      coachWorkloadChartRef,
      ageDistributionChartRef,
      courseProgressChartRef
    }
  }
}
</script>

<style scoped>
.dashboard {
  width: 100%;
  padding: 0;
  min-height: 100%;
}

.stat-card {
  margin-bottom: 20px;
}

.stat-card :deep(.el-card__body) {
  padding: 20px;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  margin-right: 15px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #909399;
}

/* 图表容器样式 */
.dashboard :deep(.el-card) {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.dashboard :deep(.el-card__header) {
  padding: 18px 20px;
  border-bottom: 1px solid #ebeef5;
  font-weight: 500;
  color: #303133;
}

.dashboard :deep(.el-card__body) {
  padding: 20px;
}
</style>



