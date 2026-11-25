<template>
  <div class="page-container">
    <div class="table-header">
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增场地
      </el-button>
    </div>

    <el-table :data="fieldList" border stripe v-loading="loading">
      <el-table-column prop="fieldId" label="ID" width="80" />
      <el-table-column prop="fieldName" label="场地名称" width="200" />
      <el-table-column prop="fieldAddress" label="场地地址" min-width="250" />
      <el-table-column prop="fieldArea" label="面积(m²)" width="120" />
      <el-table-column prop="capacity" label="容纳人数" width="120" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.status)">
            {{ row.status }}
          </el-tag>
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
        <el-form-item label="场地名称" prop="fieldName">
          <el-input v-model="formData.fieldName" placeholder="请输入场地名称" />
        </el-form-item>
        <el-form-item label="场地地址" prop="fieldAddress">
          <el-input v-model="formData.fieldAddress" placeholder="请输入场地地址" />
        </el-form-item>
        <el-form-item label="场地面积" prop="fieldArea">
          <el-input-number 
            v-model="formData.fieldArea" 
            :min="0" 
            :precision="2"
            placeholder="平方米"
          />
          <span style="margin-left: 10px">m²</span>
        </el-form-item>
        <el-form-item label="容纳人数" prop="capacity">
          <el-input-number v-model="formData.capacity" :min="1" />
          <span style="margin-left: 10px">人</span>
        </el-form-item>
        <el-form-item label="场地状态" prop="status">
          <el-select v-model="formData.status" placeholder="请选择状态">
            <el-option label="可用" value="可用" />
            <el-option label="维护中" value="维护中" />
            <el-option label="停用" value="停用" />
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
import { getFieldList, addField, updateField, deleteField } from '../../api/field'

export default {
  name: 'FieldList',
  setup() {
    const fieldList = ref([])
    const dialogVisible = ref(false)
    const dialogTitle = ref('新增场地')
    const formRef = ref(null)
    const loading = ref(false)
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })

    const formData = reactive({
      fieldId: null,
      fieldName: '',
      fieldAddress: '',
      fieldArea: null,
      capacity: null,
      status: '可用'
    })

    const formRules = {
      fieldName: [{ required: true, message: '请输入场地名称', trigger: 'blur' }],
      fieldAddress: [{ required: true, message: '请输入场地地址', trigger: 'blur' }],
      fieldArea: [{ required: true, message: '请输入场地面积', trigger: 'blur' }],
      capacity: [{ required: true, message: '请输入容纳人数', trigger: 'blur' }]
    }

    const loadData = async () => {
      loading.value = true
      try {
        const res = await getFieldList({
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        })
        if (res.code === 200) {
          if (res.data.records) {
            fieldList.value = res.data.records || []
            pagination.value.total = res.data.total || 0
          } else {
            fieldList.value = res.data || []
            pagination.value.total = fieldList.value.length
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
      dialogTitle.value = '新增场地'
      Object.assign(formData, {
        fieldId: null,
        fieldName: '',
        fieldAddress: '',
        fieldArea: null,
        capacity: null,
        status: '可用'
      })
      dialogVisible.value = true
    }

    const handleEdit = (row) => {
      dialogTitle.value = '编辑场地'
      Object.assign(formData, row)
      dialogVisible.value = true
    }

    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该场地吗？', '提示', {
          type: 'warning'
        })
        await deleteField(row.fieldId)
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
            if (formData.fieldId) {
              await updateField(formData)
              ElMessage.success('更新成功')
            } else {
              await addField(formData)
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
        '可用': 'success',
        '维护中': 'warning',
        '停用': 'info'
      }
      return map[status] || ''
    }

    onMounted(() => {
      loadData()
    })

    return {
      fieldList,
      dialogVisible,
      dialogTitle,
      formRef,
      formData,
      formRules,
      loading,
      pagination,
      handleAdd,
      handleEdit,
      handleDelete,
      handleSubmit,
      handleSizeChange,
      handleCurrentChange,
      getStatusType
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
</style>
