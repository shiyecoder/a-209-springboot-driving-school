<template>
  <div class="page-container">
    <div class="table-header">
      <h2 v-if="userStore.isAdmin">课程预约管理</h2>
      <h2 v-else-if="userStore.isCoach">我的课程预约</h2>
      <h2 v-else>我的预约记录</h2>
      <el-button v-if="userStore.isStudent" type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增预约
      </el-button>
    </div>

    <!-- 搜索栏（仅管理员显示） -->
    <el-card v-if="userStore.isAdmin" class="search-card" style="margin-bottom: 20px">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="学员">
          <el-input v-model="searchForm.studentName" placeholder="请输入学员姓名" clearable />
        </el-form-item>
        <el-form-item label="教练">
          <el-input v-model="searchForm.coachName" placeholder="请输入教练姓名" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="待确认" value="待确认" />
            <el-option label="已确认" value="已确认" />
            <el-option label="已完成" value="已完成" />
            <el-option label="已取消" value="已取消" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-table :data="appointmentList" border stripe v-loading="loading">
      <el-table-column prop="appointmentId" label="ID" width="80" />
      <el-table-column v-if="userStore.isAdmin || userStore.isCoach" prop="studentName" label="学员" />
      <el-table-column v-if="userStore.isAdmin || userStore.isStudent" prop="coachName" label="教练" />
      <el-table-column prop="courseName" label="课程类型" />
      <el-table-column prop="appointmentDate" label="预约日期" width="120">
        <template #default="{ row }">
          {{ formatDate(row.appointmentDate) || '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="startTime" label="开始时间" width="100" />
      <el-table-column prop="endTime" label="结束时间" width="100" />
      <el-table-column prop="appointmentStatus" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.appointmentStatus)">
            {{ row.appointmentStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <!-- 教练和管理员可以确认预约 -->
          <el-button 
            v-if="(userStore.isCoach || userStore.isAdmin) && row.appointmentStatus === '待确认'" 
            type="success" 
            size="small" 
            @click="handleConfirm(row)"
          >
            确认
          </el-button>
          <!-- 学员只能取消自己的预约，且状态为待确认或已确认 -->
          <el-button 
            v-if="userStore.isStudent && (row.appointmentStatus === '待确认' || row.appointmentStatus === '已确认')" 
            type="danger" 
            size="small" 
            @click="handleCancel(row)"
          >
            取消
          </el-button>
          <!-- 教练和管理员可以取消预约 -->
          <el-button 
            v-if="(userStore.isCoach || userStore.isAdmin) && row.appointmentStatus !== '已完成' && row.appointmentStatus !== '已取消'" 
            type="danger" 
            size="small" 
            @click="handleCancel(row)"
          >
            取消
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-container">
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>

    <!-- 新增预约对话框 -->
    <el-dialog v-model="dialogVisible" title="新增预约" width="600px" @close="handleDialogClose">
      <el-form ref="appointmentFormRef" :model="appointmentForm" :rules="appointmentRules" label-width="100px">
        <el-form-item label="教练" prop="coachId">
          <el-select v-model="appointmentForm.coachId" placeholder="请选择教练" style="width: 100%">
            <el-option
              v-for="coach in coachList"
              :key="coach.coachId"
              :label="coach.coachName || coach.realName"
              :value="coach.coachId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="课程类型" prop="courseTypeId">
          <el-select v-model="appointmentForm.courseTypeId" placeholder="请选择课程类型" style="width: 100%">
            <el-option
              v-for="course in courseTypeList"
              :key="course.courseTypeId"
              :label="course.courseName"
              :value="course.courseTypeId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="训练场地" prop="fieldId">
          <el-select v-model="appointmentForm.fieldId" placeholder="请选择训练场地" style="width: 100%">
            <el-option
              v-for="field in fieldList"
              :key="field.fieldId"
              :label="field.fieldName"
              :value="field.fieldId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="预约日期" prop="appointmentDate">
          <el-date-picker
            v-model="appointmentForm.appointmentDate"
            type="date"
            placeholder="请选择预约日期"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-time-picker
            v-model="appointmentForm.startTime"
            placeholder="请选择开始时间"
            style="width: 100%"
            format="HH:mm"
            value-format="HH:mm"
          />
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime">
          <el-time-picker
            v-model="appointmentForm.endTime"
            placeholder="请选择结束时间"
            style="width: 100%"
            format="HH:mm"
            value-format="HH:mm"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { useUserStore } from '../../store/user'
import { getAppointmentList, addAppointment, confirmAppointment, cancelAppointment } from '../../api/appointment'
import { getStudentByUserId } from '../../api/student'
import { getCoachByUserId, getCoachList } from '../../api/coach'
import { getCourseTypeList } from '../../api/courseType'
import { getFieldList } from '../../api/field'

export default {
  name: 'AppointmentList',
  components: {
    Plus
  },
  setup() {
    const userStore = useUserStore()
    const appointmentList = ref([])
    const loading = ref(false)
    const dialogVisible = ref(false)
    const submitting = ref(false)
    const appointmentFormRef = ref(null)
    const currentStudentId = ref(null)
    const currentCoachId = ref(null)
    const coachList = ref([])
    const courseTypeList = ref([])
    const fieldList = ref([])
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })

    const searchForm = reactive({
      studentName: '',
      coachName: '',
      status: ''
    })

    const appointmentForm = reactive({
      studentId: null,
      coachId: null,
      courseTypeId: null,
      fieldId: null,
      appointmentDate: '',
      startTime: '',
      endTime: ''
    })

    const appointmentRules = {
      coachId: [{ required: true, message: '请选择教练', trigger: 'change' }],
      courseTypeId: [{ required: true, message: '请选择课程类型', trigger: 'change' }],
      fieldId: [{ required: true, message: '请选择训练场地', trigger: 'change' }],
      appointmentDate: [{ required: true, message: '请选择预约日期', trigger: 'change' }],
      startTime: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
      endTime: [{ required: true, message: '请选择结束时间', trigger: 'change' }]
    }

    // 加载当前用户的学生或教练信息
    const loadCurrentUserInfo = async () => {
      const userId = userStore.userInfo?.userId || userStore.userInfo?.user_id
      if (!userId) return

      try {
        if (userStore.isStudent) {
          const res = await getStudentByUserId(userId)
          if (res.code === 200 && res.data) {
            currentStudentId.value = res.data.studentId
            appointmentForm.studentId = res.data.studentId
          }
        } else if (userStore.isCoach) {
          const res = await getCoachByUserId(userId)
          if (res.code === 200 && res.data) {
            currentCoachId.value = res.data.coachId
          }
        }
      } catch (error) {
        console.error('加载用户信息失败:', error)
      }
    }

    // 加载预约列表
    const loadData = async () => {
      loading.value = true
      try {
        const params = {
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        }
        
        // 根据角色过滤数据
        if (userStore.isStudent && currentStudentId.value) {
          params.studentId = currentStudentId.value
        } else if (userStore.isCoach && currentCoachId.value) {
          params.coachId = currentCoachId.value
        }
        
        // 管理员搜索条件
        if (userStore.isAdmin) {
          if (searchForm.status) {
            params.status = searchForm.status
          }
        }

        const res = await getAppointmentList(params)
        if (res.code === 200) {
          if (res.data.records) {
            let list = res.data.records || []
            
            // 前端过滤（如果后端没有完全支持）
            if (userStore.isAdmin && searchForm.studentName) {
              list = list.filter(item => item.studentName?.includes(searchForm.studentName))
            }
            if (userStore.isAdmin && searchForm.coachName) {
              list = list.filter(item => item.coachName?.includes(searchForm.coachName))
            }
            
            appointmentList.value = list
            pagination.value.total = res.data.total || 0
          } else {
            let list = res.data || []
            
            // 前端过滤（如果后端没有完全支持）
            if (userStore.isAdmin && searchForm.studentName) {
              list = list.filter(item => item.studentName?.includes(searchForm.studentName))
            }
            if (userStore.isAdmin && searchForm.coachName) {
              list = list.filter(item => item.coachName?.includes(searchForm.coachName))
            }
            
            appointmentList.value = list
            pagination.value.total = list.length
          }
        }
      } catch (error) {
        ElMessage.error('加载数据失败')
      } finally {
        loading.value = false
      }
    }

    const handleSizeChange = (val) => {
      pagination.value.pageSize = val
      pagination.value.pageNum = 1
      loadData()
    }

    const handleCurrentChange = (val) => {
      pagination.value.pageNum = val
      loadData()
    }

    // 加载教练列表（用于学员创建预约）
    const loadCoachList = async () => {
      try {
        const res = await getCoachList({ status: '在职' })
        if (res.code === 200) {
          coachList.value = res.data || []
        }
      } catch (error) {
        console.error('加载教练列表失败:', error)
      }
    }

    // 加载课程类型列表
    const loadCourseTypeList = async () => {
      try {
        const res = await getCourseTypeList()
        if (res.code === 200) {
          courseTypeList.value = res.data || []
        }
      } catch (error) {
        console.error('加载课程类型失败:', error)
      }
    }

    // 加载训练场地列表
    const loadFieldList = async () => {
      try {
        const res = await getFieldList()
        if (res.code === 200) {
          fieldList.value = res.data || []
        }
      } catch (error) {
        console.error('加载训练场地失败:', error)
      }
    }

    const handleAdd = () => {
      dialogVisible.value = true
    }

    const handleDialogClose = () => {
      appointmentFormRef.value?.resetFields()
      Object.assign(appointmentForm, {
        studentId: currentStudentId.value,
        coachId: null,
        courseTypeId: null,
        fieldId: null,
        appointmentDate: '',
        startTime: '',
        endTime: ''
      })
    }

    const handleSubmit = async () => {
      if (!appointmentFormRef.value) return
      await appointmentFormRef.value.validate(async (valid) => {
        if (valid) {
          submitting.value = true
          try {
            const formData = {
              ...appointmentForm,
              appointmentDate: appointmentForm.appointmentDate
            }
            const res = await addAppointment(formData)
            if (res.code === 200) {
              ElMessage.success('预约成功')
              dialogVisible.value = false
              loadData()
            }
          } catch (error) {
            ElMessage.error(error.message || '预约失败')
          } finally {
            submitting.value = false
          }
        }
      })
    }

    const handleConfirm = async (row) => {
      try {
        await ElMessageBox.confirm('确认该预约吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        await confirmAppointment(row.appointmentId)
        ElMessage.success('确认成功')
        loadData()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('操作失败')
        }
      }
    }

    const handleCancel = async (row) => {
      try {
        const { value: cancelReason } = await ElMessageBox.prompt('请输入取消原因', '取消预约', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          inputPlaceholder: '请输入取消原因',
          inputValidator: (value) => {
            if (!value || value.trim() === '') {
              return '请输入取消原因'
            }
            return true
          }
        })
        await cancelAppointment(row.appointmentId, cancelReason)
        ElMessage.success('取消成功')
        loadData()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('操作失败')
        }
      }
    }

    const handleSearch = () => {
      pagination.value.pageNum = 1
      loadData()
    }

    const handleReset = () => {
      Object.assign(searchForm, {
        studentName: '',
        coachName: '',
        status: ''
      })
      loadData()
    }

    const getStatusType = (status) => {
      const map = {
        '待确认': 'warning',
        '已确认': 'success',
        '已完成': 'info',
        '已取消': 'danger'
      }
      return map[status] || ''
    }

    // 使用统一的日期格式化函数
    const formatDate = (date) => {
      if (!date) return ''
      
      // 处理数字时间戳（毫秒或秒）
      if (typeof date === 'number') {
        const d = date > 1000000000000 ? new Date(date) : new Date(date * 1000)
        if (isNaN(d.getTime())) return ''
        const year = d.getFullYear()
        const month = String(d.getMonth() + 1).padStart(2, '0')
        const day = String(d.getDate()).padStart(2, '0')
        return `${year}-${month}-${day}`
      }
      
      // 如果已经是 YYYY-MM-DD 格式，直接返回
      if (typeof date === 'string' && /^\d{4}-\d{2}-\d{2}$/.test(date)) {
        return date
      }
      
      // 如果是 YYYY-MM-DD HH:mm:ss 格式，只取日期部分
      if (typeof date === 'string' && /^\d{4}-\d{2}-\d{2}/.test(date)) {
        return date.split(' ')[0].split('T')[0]
      }
      
      // 处理 ISO 8601 格式 (YYYY-MM-DDTHH:mm:ss.sssZ)
      if (typeof date === 'string' && date.includes('T')) {
        const datePart = date.split('T')[0]
        if (/^\d{4}-\d{2}-\d{2}$/.test(datePart)) {
          return datePart
        }
      }
      
      // 处理Date对象或需要解析的字符串
      let d
      if (date instanceof Date) {
        d = date
      } else {
        const dateStr = String(date).trim()
        // 如果是纯数字字符串，可能是时间戳
        if (/^\d+$/.test(dateStr)) {
          const timestamp = parseInt(dateStr)
          d = timestamp > 1000000000000 ? new Date(timestamp) : new Date(timestamp * 1000)
        } else if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
          const [year, month, day] = dateStr.split('-')
          d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day))
        } else {
          d = new Date(dateStr)
        }
      }
      
      if (isNaN(d.getTime())) return ''
      const year = d.getFullYear()
      const month = String(d.getMonth() + 1).padStart(2, '0')
      const day = String(d.getDate()).padStart(2, '0')
      return `${year}-${month}-${day}`
    }

    onMounted(async () => {
      await loadCurrentUserInfo()
      await loadData()
      
      // 学员需要加载教练、课程类型、场地列表
      if (userStore.isStudent) {
        await loadCoachList()
        await loadCourseTypeList()
        await loadFieldList()
      }
    })

    return {
      userStore,
      appointmentList,
      loading,
      dialogVisible,
      submitting,
      appointmentFormRef,
      searchForm,
      appointmentForm,
      appointmentRules,
      coachList,
      courseTypeList,
      fieldList,
      pagination,
      handleAdd,
      handleDialogClose,
      handleSubmit,
      handleConfirm,
      handleCancel,
      handleSearch,
      handleReset,
      handleSizeChange,
      handleCurrentChange,
      getStatusType,
      formatDate
    }
  }
}
</script>

<style scoped>
.page-container {
  background-color: #fff;
  padding: 20px;
  border-radius: 4px;
}

.table-header {
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.table-header h2 {
  margin: 0;
  font-size: 20px;
  color: #303133;
}

.search-card {
  margin-bottom: 20px;
  overflow: visible;
}

/* 确保搜索卡片内的下拉框不被裁剪 */
.search-card :deep(.el-card__body) {
  overflow: visible;
}

.search-card :deep(.el-form) {
  overflow: visible;
}

.search-card :deep(.el-form-item) {
  overflow: visible;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
