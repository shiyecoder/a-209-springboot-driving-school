<template>
  <div class="page-container">
    <div class="table-header">
      <el-button type="primary" @click="handleAdd">新增课程类型</el-button>
    </div>
    <el-table :data="courseTypeList" border v-loading="loading">
      <el-table-column prop="courseTypeId" label="ID" width="80" />
      <el-table-column prop="courseName" label="课程名称" />
      <el-table-column prop="courseDescription" label="课程描述" />
      <el-table-column prop="courseDuration" label="课程时长(小时)" width="120" />
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">
            {{ row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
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
      :title="dialogTitle"
      v-model="dialogVisible"
      width="600px"
      @close="resetForm"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="120px"
      >
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="formData.courseName" placeholder="请输入课程名称" />
        </el-form-item>
        <el-form-item label="课程描述" prop="courseDescription">
          <el-input
            v-model="formData.courseDescription"
            type="textarea"
            :rows="3"
            placeholder="请输入课程描述"
          />
        </el-form-item>
        <el-form-item label="课程时长(小时)" prop="courseDuration">
          <el-input-number
            v-model="formData.courseDuration"
            :min="0"
            :precision="2"
            placeholder="请输入课程时长"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="排序" prop="sortOrder">
          <el-input-number
            v-model="formData.sortOrder"
            :min="0"
            placeholder="请输入排序值"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="formData.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import {
  getCourseTypeList,
  addCourseType,
  updateCourseType,
  deleteCourseType
} from '../../api/courseType'
import { ElMessage, ElMessageBox } from 'element-plus'

export default {
  name: 'CourseTypeList',
  setup() {
    const courseTypeList = ref([])
    const dialogVisible = ref(false)
    const dialogTitle = ref('新增课程类型')
    const formRef = ref(null)
    const loading = ref(false)
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })
    const formData = ref({
      courseTypeId: null,
      courseName: '',
      courseDescription: '',
      courseDuration: null,
      sortOrder: 0,
      status: 1
    })

    const formRules = {
      courseName: [
        { required: true, message: '请输入课程名称', trigger: 'blur' },
        { min: 1, max: 50, message: '长度在 1 到 50 个字符', trigger: 'blur' }
      ],
      courseDescription: [
        { max: 255, message: '长度不能超过 255 个字符', trigger: 'blur' }
      ],
      courseDuration: [
        { required: true, message: '请输入课程时长', trigger: 'blur' },
        { type: 'number', min: 0, message: '课程时长必须大于等于0', trigger: 'blur' }
      ],
      sortOrder: [
        { type: 'number', min: 0, message: '排序值必须大于等于0', trigger: 'blur' }
      ]
    }

    const loadData = async () => {
      loading.value = true
      try {
        const res = await getCourseTypeList({
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        })
        if (res.code === 200) {
          if (res.data.records) {
            courseTypeList.value = res.data.records || []
            pagination.value.total = res.data.total || 0
          } else {
            courseTypeList.value = res.data || []
            pagination.value.total = courseTypeList.value.length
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
      dialogTitle.value = '新增课程类型'
      resetForm()
      dialogVisible.value = true
    }

    const handleEdit = (row) => {
      dialogTitle.value = '编辑课程类型'
      formData.value = {
        courseTypeId: row.courseTypeId,
        courseName: row.courseName,
        courseDescription: row.courseDescription || '',
        courseDuration: row.courseDuration || null,
        sortOrder: row.sortOrder || 0,
        status: row.status !== undefined ? row.status : 1
      }
      dialogVisible.value = true
    }

    const handleDelete = async (row) => {
      try {
        await ElMessageBox.confirm(
          `确定要删除课程类型"${row.courseName}"吗？`,
          '提示',
          {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }
        )
        const res = await deleteCourseType(row.courseTypeId)
        if (res.code === 200) {
          ElMessage.success('删除成功')
          loadData()
        } else {
          ElMessage.error(res.msg || '删除失败')
        }
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }

    const resetForm = () => {
      formData.value = {
        courseTypeId: null,
        courseName: '',
        courseDescription: '',
        courseDuration: null,
        sortOrder: 0,
        status: 1
      }
      if (formRef.value) {
        formRef.value.clearValidate()
      }
    }

    const handleSubmit = async () => {
      if (!formRef.value) return
      try {
        await formRef.value.validate()
        const isEdit = formData.value.courseTypeId !== null
        const res = isEdit
          ? await updateCourseType(formData.value)
          : await addCourseType(formData.value)
        if (res.code === 200) {
          ElMessage.success(isEdit ? '更新成功' : '添加成功')
          dialogVisible.value = false
          loadData()
        } else {
          ElMessage.error(res.msg || (isEdit ? '更新失败' : '添加失败'))
        }
      } catch (error) {
        if (error !== false) {
          ElMessage.error('操作失败')
        }
      }
    }

    onMounted(() => {
      loadData()
    })

    return {
      courseTypeList,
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
      resetForm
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






