<template>
  <div class="page-container">
    <div class="table-header">
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增学员
      </el-button>
      <div>
        <el-input
          v-model="searchKeyword"
          placeholder="搜索学员"
          style="width: 200px; margin-right: 10px"
          clearable
          @clear="handleSearch"
          @keyup.enter="handleSearch"
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
        </el-input>
        <el-select
          v-model="searchStatus"
          placeholder="学习状态"
          style="width: 150px; margin-right: 10px"
          clearable
          @change="handleSearch"
        >
          <el-option label="待学" value="待学" />
          <el-option label="在学" value="在学" />
          <el-option label="结业" value="结业" />
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
    </div>

    <el-table :data="studentList" border stripe v-loading="loading">
      <el-table-column prop="studentId" label="ID" width="80" />
      <el-table-column prop="realName" label="姓名" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="gender" label="性别" width="80">
        <template #default="{ row }">
          {{ row.gender === 1 ? '男' : '女' }}
        </template>
      </el-table-column>
      <el-table-column prop="age" label="年龄" width="80" />
      <el-table-column prop="learningStatus" label="学习状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.learningStatus)">
            {{ row.learningStatus }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="registrationDate" label="报名时间" width="120">
        <template #default="{ row }">
          {{ formatDate(row.registrationDate) || '-' }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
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
        <el-form-item label="姓名" prop="realName">
          <el-input v-model="formData.realName" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="formData.phone" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="formData.gender">
            <el-radio :label="1">男</el-radio>
            <el-radio :label="2">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="formData.age" :min="18" :max="70" />
        </el-form-item>
        <el-form-item label="学习状态" prop="learningStatus">
          <el-select v-model="formData.learningStatus">
            <el-option label="待学" value="待学" />
            <el-option label="在学" value="在学" />
            <el-option label="结业" value="结业" />
          </el-select>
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
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStudentList, addStudent, updateStudent, deleteStudent } from '../../api/student'

export default {
  name: 'StudentList',
  setup() {
    const studentList = ref([])
    const searchKeyword = ref('')
    const searchStatus = ref('')
    const dialogVisible = ref(false)
    const dialogTitle = ref('新增学员')
    const formRef = ref(null)
    const loading = ref(false)
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })

    const formData = reactive({
      studentId: null,
      realName: '',
      phone: '',
      gender: 1,
      age: null,
      learningStatus: '待学'
    })

    const formRules = {
      realName: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
      phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }],
      age: [{ required: true, message: '请输入年龄', trigger: 'blur' }]
    }

    const loadData = async () => {
      loading.value = true
      try {
        const res = await getStudentList({
          keyword: searchKeyword.value,
          learningStatus: searchStatus.value,
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        })
        if (res.code === 200) {
          if (res.data.records) {
            studentList.value = res.data.records || []
            pagination.value.total = res.data.total || 0
          } else {
            // 兼容旧接口（返回数组）
            studentList.value = res.data || []
            pagination.value.total = studentList.value.length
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

    const handleSearch = () => {
      pagination.value.pageNum = 1
      loadData()
    }

    const handleAdd = () => {
      dialogTitle.value = '新增学员'
      Object.assign(formData, {
        studentId: null,
        realName: '',
        phone: '',
        gender: 1,
        age: null,
        learningStatus: '待学'
      })
      dialogVisible.value = true
    }

    const handleEdit = (row) => {
      dialogTitle.value = '编辑学员'
      Object.assign(formData, row)
      dialogVisible.value = true
    }

    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该学员吗？', '提示', {
          type: 'warning'
        })
        await deleteStudent(row.studentId)
        ElMessage.success('删除成功')
        loadData()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }

    const handleSubmit = async () => {
      if (!formRef.value) return
      await formRef.value.validate(async (valid) => {
        if (valid) {
          try {
            if (formData.studentId) {
              await updateStudent(formData)
              ElMessage.success('更新成功')
              dialogVisible.value = false
            } else {
              const res = await addStudent(formData)
              if (res.code === 200) {
                dialogVisible.value = false
                ElMessageBox.alert(
                  `<div style="line-height: 2;">
                    <p><strong>学员添加成功！</strong></p>
                    <p>登录账号：<span style="color: #409EFF;">${formData.phone}</span></p>
                    <p>初始密码：<span style="color: #409EFF;">123456</span></p>
                    <p style="color: #E6A23C; font-size: 12px;">请提醒学员首次登录后修改密码</p>
                  </div>`,
                  '账号信息',
                  {
                    dangerouslyUseHTMLString: true,
                    confirmButtonText: '我知道了'
                  }
                )
              } else {
                throw new Error(res.message || '添加失败')
              }
            }
            loadData()
          } catch (error) {
            ElMessage.error('操作失败')
          }
        }
      })
    }

    const getStatusType = (status) => {
      const map = {
        '待学': 'info',
        '在学': 'success',
        '结业': 'warning'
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

    onMounted(() => {
      loadData()
    })

    return {
      studentList,
      searchKeyword,
      searchStatus,
      dialogVisible,
      dialogTitle,
      formRef,
      formData,
      formRules,
      loading,
      pagination,
      handleSearch,
      handleAdd,
      handleEdit,
      handleDelete,
      handleSubmit,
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

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>






