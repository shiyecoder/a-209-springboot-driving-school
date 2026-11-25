<template>
  <div class="page-container">
    <div class="table-header">
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        记录考勤
      </el-button>
      <div>
        <el-date-picker
          v-model="searchDate"
          type="date"
          placeholder="选择日期"
          style="width: 200px; margin-right: 10px"
          value-format="YYYY-MM-DD"
          @change="handleSearch"
        />
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
    </div>

    <el-table :data="attendanceList" border stripe>
      <el-table-column prop="attendanceId" label="ID" width="80" />
      <el-table-column prop="studentName" label="学员" width="120" />
      <el-table-column prop="coachName" label="教练" width="120" />
      <el-table-column prop="attendanceDate" label="考勤日期" width="120">
        <template #default="{ row }">
          {{ formatDate(row.attendanceDate) || '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="attendanceStatus" label="考勤状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.attendanceStatus)">
            {{ row.attendanceStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="checkInTime" label="签到时间" width="180">
        <template #default="{ row }">
          {{ formatDateTime(row.checkInTime) || '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="checkOutTime" label="签退时间" width="180">
        <template #default="{ row }">
          {{ formatDateTime(row.checkOutTime) || '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" min-width="150" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button 
            v-if="!row.checkInTime" 
            type="success" 
            size="small" 
            @click="handleCheckIn(row)"
          >
            签到
          </el-button>
          <el-button 
            v-if="row.checkInTime && !row.checkOutTime" 
            type="warning" 
            size="small" 
            @click="handleCheckOut(row)"
          >
            签退
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="600px"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="学员ID" prop="studentId">
          <el-input-number v-model="formData.studentId" :min="1" />
        </el-form-item>
        <el-form-item label="教练ID" prop="coachId">
          <el-input-number v-model="formData.coachId" :min="1" />
        </el-form-item>
        <el-form-item label="考勤日期" prop="attendanceDate">
          <el-date-picker
            v-model="formData.attendanceDate"
            type="date"
            placeholder="选择日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="考勤状态" prop="attendanceStatus">
          <el-select v-model="formData.attendanceStatus">
            <el-option label="到场" value="到场" />
            <el-option label="缺席" value="缺席" />
            <el-option label="迟到" value="迟到" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="formData.remark" type="textarea" rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../../store/user'
import { getCoachByUserId } from '../../api/coach'
import { getAttendancesByCoachId, getAllAttendances, addAttendance, updateAttendance } from '../../api/attendance'

export default {
  name: 'AttendanceList',
  setup() {
    const userStore = useUserStore()
    const attendanceList = ref([])
    const searchDate = ref('')
    const dialogVisible = ref(false)
    const dialogTitle = ref('记录考勤')
    const formRef = ref(null)
    const currentCoachId = ref(null)

    const formData = reactive({
      attendanceId: null,
      studentId: null,
      coachId: null,
      attendanceDate: '',
      attendanceStatus: '到场',
      remark: ''
    })

    const formRules = {
      studentId: [{ required: true, message: '请输入学员ID', trigger: 'blur' }],
      coachId: [{ required: true, message: '请输入教练ID', trigger: 'blur' }],
      attendanceDate: [{ required: true, message: '请选择考勤日期', trigger: 'change' }],
      attendanceStatus: [{ required: true, message: '请选择考勤状态', trigger: 'change' }]
    }

    // 加载当前教练信息
    const loadCurrentCoachInfo = async () => {
      if (userStore.isCoach) {
        const userId = userStore.userInfo?.userId || userStore.userInfo?.user_id
        if (!userId) {
          ElMessage.error('无法获取用户ID')
          return false
        }
        try {
          const res = await getCoachByUserId(userId)
          if (res.code === 200 && res.data && res.data.coachId) {
            currentCoachId.value = res.data.coachId
            return true
          } else {
            ElMessage.error('未找到教练信息，请确认账号是否正确')
            return false
          }
        } catch (error) {
          console.error('加载教练信息失败:', error)
          ElMessage.error('加载教练信息失败: ' + (error.message || '未知错误'))
          return false
        }
      }
      return false
    }

    const loadData = async () => {
      try {
        // 如果是管理员，获取所有考勤记录
        if (userStore.isAdmin) {
          const res = await getAllAttendances()
          if (res.code === 200) {
            let list = res.data || []
            // 如果选择了日期，进行筛选
            if (searchDate.value) {
              list = list.filter(item => item.attendanceDate === searchDate.value)
            }
            attendanceList.value = list
          } else {
            ElMessage.error('获取考勤数据失败')
            attendanceList.value = []
          }
          return
        }
        
        // 教练需要获取自己的考勤记录
        if (userStore.isCoach) {
          if (!currentCoachId.value) {
            const success = await loadCurrentCoachInfo()
            if (!success) {
              attendanceList.value = []
              return
            }
          }
          
          if (currentCoachId.value) {
            const res = await getAttendancesByCoachId(currentCoachId.value)
            if (res.code === 200) {
              let list = res.data || []
              // 如果选择了日期，进行筛选
              if (searchDate.value) {
                list = list.filter(item => item.attendanceDate === searchDate.value)
              }
              attendanceList.value = list
            } else {
              ElMessage.error('获取考勤数据失败')
              attendanceList.value = []
            }
          } else {
            attendanceList.value = []
          }
        } else {
          attendanceList.value = []
        }
      } catch (error) {
        ElMessage.error('加载数据失败: ' + (error.message || '未知错误'))
        attendanceList.value = []
      }
    }

    const handleSearch = () => {
      loadData()
    }

    const handleAdd = () => {
      dialogTitle.value = '记录考勤'
      Object.assign(formData, {
        attendanceId: null,
        studentId: null,
        coachId: 1,
        attendanceDate: new Date().toISOString().split('T')[0],
        attendanceStatus: '到场',
        remark: ''
      })
      dialogVisible.value = true
    }

    const handleEdit = (row) => {
      dialogTitle.value = '编辑考勤'
      Object.assign(formData, row)
      dialogVisible.value = true
    }

    const handleCheckIn = async (row) => {
      try {
        const now = new Date().toISOString().slice(0, 19).replace('T', ' ')
        await updateAttendance({
          attendanceId: row.attendanceId,
          checkInTime: now,
          attendanceStatus: '到场'
        })
        ElMessage.success('签到成功')
        loadData()
      } catch (error) {
        ElMessage.error('签到失败')
      }
    }

    const handleCheckOut = async (row) => {
      try {
        const now = new Date().toISOString().slice(0, 19).replace('T', ' ')
        await updateAttendance({
          attendanceId: row.attendanceId,
          checkOutTime: now
        })
        ElMessage.success('签退成功')
        loadData()
      } catch (error) {
        ElMessage.error('签退失败')
      }
    }

    const handleSubmit = async () => {
      if (!formRef.value) return
      await formRef.value.validate(async (valid) => {
        if (valid) {
          try {
            if (formData.attendanceId) {
              await updateAttendance(formData)
              ElMessage.success('更新成功')
            } else {
              await addAttendance(formData)
              ElMessage.success('添加成功')
            }
            dialogVisible.value = false
            loadData()
          } catch (error) {
            ElMessage.error('操作失败')
          }
        }
      })
    }

    const getStatusType = (status) => {
      const map = {
        '到场': 'success',
        '缺席': 'danger',
        '迟到': 'warning'
      }
      return map[status] || ''
    }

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

    const formatDateTime = (dateTime) => {
      if (!dateTime) return ''
      
      // 处理数字时间戳（毫秒或秒）
      if (typeof dateTime === 'number') {
        const d = dateTime > 1000000000000 ? new Date(dateTime) : new Date(dateTime * 1000)
        if (isNaN(d.getTime())) return ''
        const year = d.getFullYear()
        const month = String(d.getMonth() + 1).padStart(2, '0')
        const day = String(d.getDate()).padStart(2, '0')
        const hours = String(d.getHours()).padStart(2, '0')
        const minutes = String(d.getMinutes()).padStart(2, '0')
        return `${year}-${month}-${day} ${hours}:${minutes}`
      }
      
      // 如果已经是 YYYY-MM-DD 格式，只显示日期
      if (typeof dateTime === 'string' && /^\d{4}-\d{2}-\d{2}$/.test(dateTime)) {
        return dateTime
      }
      
      // 处理Date对象或需要解析的字符串
      let d
      if (dateTime instanceof Date) {
        d = dateTime
      } else {
        const dateStr = String(dateTime).trim()
        // 如果是纯数字字符串，可能是时间戳
        if (/^\d+$/.test(dateStr)) {
          const timestamp = parseInt(dateStr)
          d = timestamp > 1000000000000 ? new Date(timestamp) : new Date(timestamp * 1000)
        } else if (/^\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}:\d{2}/.test(dateStr)) {
          // 如果是 YYYY-MM-DD HH:mm:ss 格式，解析为本地时间
          const [datePart, timePart] = dateStr.split(' ')
          const [year, month, day] = datePart.split('-')
          const [hours, minutes] = timePart.split(':')
          d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day), parseInt(hours), parseInt(minutes))
        } else if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
          const [year, month, day] = dateStr.split('-')
          d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day))
        } else if (dateStr.includes('T')) {
          // 处理 ISO 8601 格式
          const [datePart, timePart] = dateStr.split('T')
          if (datePart && timePart) {
            const [year, month, day] = datePart.split('-')
            const timeMatch = timePart.match(/(\d{2}):(\d{2})/)
            if (timeMatch) {
              d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day), parseInt(timeMatch[1]), parseInt(timeMatch[2]))
            } else {
              d = new Date(dateStr)
            }
          } else {
            d = new Date(dateStr)
          }
        } else {
          d = new Date(dateStr)
        }
      }
      
      if (isNaN(d.getTime())) return ''
      const year = d.getFullYear()
      const month = String(d.getMonth() + 1).padStart(2, '0')
      const day = String(d.getDate()).padStart(2, '0')
      const hours = String(d.getHours()).padStart(2, '0')
      const minutes = String(d.getMinutes()).padStart(2, '0')
      return `${year}-${month}-${day} ${hours}:${minutes}`
    }

    onMounted(async () => {
      await loadCurrentCoachInfo()
      loadData()
    })

    return {
      attendanceList,
      searchDate,
      dialogVisible,
      dialogTitle,
      formRef,
      formData,
      formRules,
      handleSearch,
      handleAdd,
      handleEdit,
      handleCheckIn,
      handleCheckOut,
      handleSubmit,
      getStatusType,
      formatDate,
      formatDateTime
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
</style>
