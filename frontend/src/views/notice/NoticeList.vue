<template>
  <div class="page-container">
    <div class="table-header">
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        发布公告
      </el-button>
    </div>

    <el-table :data="noticeList" border stripe v-loading="loading">
      <el-table-column prop="noticeId" label="ID" width="80" />
      <el-table-column prop="noticeTitle" label="公告标题" min-width="200" />
      <el-table-column prop="noticeType" label="公告类型" width="120">
        <template #default="{ row }">
          <el-tag>{{ row.noticeType }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="publisherName" label="发布人" width="120" />
      <el-table-column prop="publishTime" label="发布时间" width="180">
        <template #default="{ row }">
          {{ formatDateTime(row.publishTime) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === '已发布' ? 'success' : 'info'">
            {{ row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="250" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="handleView(row)">查看</el-button>
          <el-button type="warning" size="small" @click="handleEdit(row)">编辑</el-button>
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
      width="700px"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="公告标题" prop="noticeTitle">
          <el-input v-model="formData.noticeTitle" placeholder="请输入公告标题" />
        </el-form-item>
        <el-form-item label="公告类型" prop="noticeType">
          <el-select v-model="formData.noticeType" placeholder="请选择类型">
            <el-option label="系统公告" value="系统公告" />
            <el-option label="考试通知" value="考试通知" />
            <el-option label="培训通知" value="培训通知" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="公告内容" prop="noticeContent">
          <el-input
            v-model="formData.noticeContent"
            type="textarea"
            :rows="10"
            placeholder="请输入公告内容"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="formData.status">
            <el-radio label="已发布">立即发布</el-radio>
            <el-radio label="已下架">保存草稿</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 查看公告对话框 -->
    <el-dialog
      v-model="viewDialogVisible"
      title="公告详情"
      width="700px"
    >
      <div class="notice-detail">
        <h2>{{ currentNotice.noticeTitle }}</h2>
        <div class="notice-meta">
          <el-tag>{{ currentNotice.noticeType }}</el-tag>
          <span>发布人：{{ currentNotice.publisherName }}</span>
          <span>发布时间：{{ formatDateTime(currentNotice.publishTime) }}</span>
        </div>
        <div class="notice-content">
          {{ currentNotice.noticeContent }}
        </div>
      </div>
      <template #footer>
        <el-button type="primary" @click="viewDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '../../store/user'
import { getNoticeList, addNotice, updateNotice, deleteNotice } from '../../api/notice'

export default {
  name: 'NoticeList',
  setup() {
    const userStore = useUserStore()
    const noticeList = ref([])
    const dialogVisible = ref(false)
    const viewDialogVisible = ref(false)
    const dialogTitle = ref('发布公告')
    const formRef = ref(null)
    const currentNotice = ref({})
    const loading = ref(false)
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })

    const formData = reactive({
      noticeId: null,
      noticeTitle: '',
      noticeType: '系统公告',
      noticeContent: '',
      publisherId: userStore.userInfo?.userId || userStore.userInfo?.user_id || null,
      status: '已发布'
    })

    const formRules = {
      noticeTitle: [{ required: true, message: '请输入公告标题', trigger: 'blur' }],
      noticeType: [{ required: true, message: '请选择公告类型', trigger: 'change' }],
      noticeContent: [{ required: true, message: '请输入公告内容', trigger: 'blur' }]
    }

    const loadData = async () => {
      loading.value = true
      try {
        const res = await getNoticeList({
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        })
        if (res.code === 200) {
          if (res.data.records) {
            noticeList.value = res.data.records || []
            pagination.value.total = res.data.total || 0
          } else {
            noticeList.value = res.data || []
            pagination.value.total = noticeList.value.length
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

    const handleAdd = () => {
      dialogTitle.value = '发布公告'
      Object.assign(formData, {
        noticeId: null,
        noticeTitle: '',
        noticeType: '系统公告',
        noticeContent: '',
        publisherId: userStore.userInfo?.userId || userStore.userInfo?.user_id || null,
        status: '已发布'
      })
      dialogVisible.value = true
    }

    const handleView = (row) => {
      currentNotice.value = row
      viewDialogVisible.value = true
    }

    const handleEdit = (row) => {
      dialogTitle.value = '编辑公告'
      Object.assign(formData, row)
      dialogVisible.value = true
    }

    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该公告吗？', '提示', {
          type: 'warning'
        })
        await deleteNotice(row.noticeId)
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
            if (formData.noticeId) {
              await updateNotice(formData)
              ElMessage.success('更新成功')
            } else {
              await addNotice(formData)
              ElMessage.success('发布成功')
            }
            dialogVisible.value = false
            loadData()
          } catch (error) {
            ElMessage.error('操作失败')
          }
        }
      })
    }

    const formatDateTime = (dateTime) => {
      if (!dateTime) return ''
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
        // 如果是 YYYY-MM-DD HH:mm:ss 格式，解析为本地时间
        if (/^\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}:\d{2}/.test(dateStr)) {
          const [datePart, timePart] = dateStr.split(' ')
          const [year, month, day] = datePart.split('-')
          const [hours, minutes] = timePart.split(':')
          d = new Date(parseInt(year), parseInt(month) - 1, parseInt(day), parseInt(hours), parseInt(minutes))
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
      const hours = String(d.getHours()).padStart(2, '0')
      const minutes = String(d.getMinutes()).padStart(2, '0')
      return `${year}-${month}-${day} ${hours}:${minutes}`
    }

    onMounted(() => {
      loadData()
    })

    return {
      noticeList,
      dialogVisible,
      viewDialogVisible,
      dialogTitle,
      formRef,
      formData,
      formRules,
      currentNotice,
      loading,
      pagination,
      handleAdd,
      handleView,
      handleEdit,
      handleDelete,
      handleSubmit,
      handleSizeChange,
      handleCurrentChange,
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
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.notice-detail {
  padding: 20px;
}

.notice-detail h2 {
  margin-bottom: 15px;
  color: #303133;
}

.notice-meta {
  display: flex;
  gap: 15px;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ebeef5;
  color: #909399;
  font-size: 14px;
}

.notice-content {
  line-height: 1.8;
  color: #606266;
  white-space: pre-wrap;
  word-wrap: break-word;
}
</style>
