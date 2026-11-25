<template>
  <div class="page-container">
    <el-tabs v-model="activeTab">
      <!-- 考试列表/管理 -->
      <el-tab-pane :label="userStore.isAdmin ? '考试管理' : '考试列表'" name="exam">
        <div class="table-header">
          <h2 v-if="userStore.isAdmin">考试管理</h2>
          <h2 v-else-if="userStore.isCoach">考试列表</h2>
          <h2 v-else>可报名考试</h2>
          <el-button v-if="userStore.isAdmin" type="primary" @click="handleAddExam">
            <el-icon><Plus /></el-icon>
            新增考试
          </el-button>
        </div>

        <!-- 搜索栏（仅管理员显示） -->
        <el-card v-if="userStore.isAdmin" class="search-card" style="margin-bottom: 20px">
          <el-form :inline="true" :model="searchForm">
            <el-form-item label="课程类型">
              <el-select v-model="searchForm.courseTypeId" placeholder="请选择课程类型" clearable>
                <el-option
                  v-for="course in courseTypeList"
                  :key="course.courseTypeId"
                  :label="course.courseName"
                  :value="course.courseTypeId"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                <el-option label="报名中" value="报名中" />
                <el-option label="进行中" value="进行中" />
                <el-option label="已结束" value="已结束" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleSearch">查询</el-button>
              <el-button @click="handleReset">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>

        <!-- 管理员和教练：表格视图 -->
        <el-table v-if="userStore.isAdmin || userStore.isCoach" :data="examList" border stripe v-loading="loading">
          <el-table-column prop="examId" label="ID" width="80" />
          <el-table-column prop="examName" label="考试名称" width="200" />
          <el-table-column prop="courseName" label="课程类型" width="120" />
          <el-table-column prop="examDate" label="考试日期" width="120">
            <template #default="{ row }">
              {{ formatDate(row.examDate) || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="startTime" label="开始时间" width="100" />
          <el-table-column prop="examLocation" label="考试地点" min-width="150" />
          <el-table-column label="报名情况" width="150">
            <template #default="{ row }">
              {{ row.registeredCount || 0 }} / {{ row.maxCapacity }}
            </template>
          </el-table-column>
          <el-table-column prop="examStatus" label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getExamStatusType(row.examStatus)">
                {{ row.examStatus }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="{ row }">
              <el-button v-if="userStore.isAdmin" type="primary" size="small" @click="handleEditExam(row)">编辑</el-button>
              <el-button v-if="userStore.isAdmin" type="danger" size="small" @click="handleDeleteExam(row)">删除</el-button>
              <el-button v-if="userStore.isAdmin || userStore.isCoach" type="info" size="small" @click="handleViewRegistrations(row)">查看报名</el-button>
            </template>
          </el-table-column>
        </el-table>

        <!-- 学员：卡片视图 -->
        <el-row v-else :gutter="20">
          <el-col :span="8" v-for="exam in examList" :key="exam.examId">
            <el-card class="exam-card" shadow="hover">
              <template #header>
                <div class="card-header">
                  <span>{{ exam.examName }}</span>
                  <el-tag :type="getExamStatusType(exam.examStatus)">
                    {{ exam.examStatus }}
                  </el-tag>
                </div>
              </template>
              <div class="exam-info">
                <p><strong>课程：</strong>{{ exam.courseName }}</p>
                <p><strong>日期：</strong>{{ formatDate(exam.examDate) || '-' }} {{ exam.startTime || '' }}</p>
                <p><strong>地点：</strong>{{ exam.examLocation }}</p>
                <p><strong>名额：</strong>{{ exam.registeredCount || 0 }} / {{ exam.maxCapacity }}</p>
              </div>
              <el-button 
                type="primary" 
                style="width: 100%; margin-top: 10px"
                :disabled="exam.examStatus !== '报名中' || (exam.registeredCount || 0) >= exam.maxCapacity || isRegistered(exam.examId)"
                @click="handleRegister(exam)"
              >
                {{ isRegistered(exam.examId) ? '已报名' : '立即报名' }}
              </el-button>
            </el-card>
          </el-col>
        </el-row>

        <!-- 分页（仅表格视图显示） -->
        <div v-if="userStore.isAdmin || userStore.isCoach" class="pagination-container">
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
      </el-tab-pane>

      <!-- 我的报名（仅学员） -->
      <el-tab-pane v-if="userStore.isStudent" label="我的报名" name="myRegistrations">
        <el-table :data="myRegistrations" border stripe v-loading="loading">
          <el-table-column prop="examName" label="考试名称" />
          <el-table-column prop="courseName" label="课程类型" />
          <el-table-column prop="examDate" label="考试日期" width="120">
            <template #default="{ row }">
              {{ formatDate(row.examDate) || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="startTime" label="开始时间" width="100" />
          <el-table-column prop="examLocation" label="考试地点" />
          <el-table-column prop="registrationStatus" label="报名状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getRegistrationStatusType(row.registrationStatus)">
                {{ row.registrationStatus }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="score" label="成绩" width="100">
            <template #default="{ row }">
              {{ row.score !== null && row.score !== undefined ? row.score : '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="passStatus" label="通过状态" width="100">
            <template #default="{ row }">
              <el-tag v-if="row.passStatus" :type="getPassStatusType(row.passStatus)">
                {{ row.passStatus }}
              </el-tag>
              <span v-else>-</span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 成绩录入（管理员和教练） -->
      <el-tab-pane v-if="userStore.isAdmin || userStore.isCoach" label="成绩录入" name="score">
        <div class="table-header">
          <el-select v-model="selectedExamId" placeholder="选择考试" @change="loadScores" style="width: 300px">
            <el-option 
              v-for="exam in examList" 
              :key="exam.examId" 
              :label="exam.examName" 
              :value="exam.examId" 
            />
          </el-select>
        </div>

        <el-table :data="scoreList" border stripe v-loading="scoreLoading">
          <el-table-column prop="studentName" label="学员" />
          <el-table-column prop="examName" label="考试" />
          <el-table-column prop="courseName" label="科目" />
          <el-table-column prop="score" label="成绩" width="100">
            <template #default="{ row }">
              {{ row.score !== null && row.score !== undefined ? row.score : '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="passStatus" label="状态" width="100">
            <template #default="{ row }">
              <el-tag v-if="row.passStatus" :type="getPassStatusType(row.passStatus)">
                {{ row.passStatus }}
              </el-tag>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="150">
            <template #default="{ row }">
              <el-button type="primary" size="small" @click="handleAddScore(row)">录入/修改成绩</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 我的成绩（仅学员） -->
      <el-tab-pane v-if="userStore.isStudent" label="我的成绩" name="myScores">
        <el-table :data="myScores" border stripe v-loading="loading">
          <el-table-column prop="examName" label="考试名称" />
          <el-table-column prop="courseName" label="课程类型" />
          <el-table-column prop="examDate" label="考试日期" width="120">
            <template #default="{ row }">
              {{ formatDate(row.examDate) || '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="score" label="成绩" width="100">
            <template #default="{ row }">
              {{ row.score !== null && row.score !== undefined ? row.score : '-' }}
            </template>
          </el-table-column>
          <el-table-column prop="passStatus" label="通过状态" width="100">
            <template #default="{ row }">
              <el-tag v-if="row.passStatus" :type="getPassStatusType(row.passStatus)">
                {{ row.passStatus }}
              </el-tag>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column prop="remark" label="备注" />
        </el-table>
      </el-tab-pane>
    </el-tabs>

    <!-- 新增/编辑考试对话框 -->
    <el-dialog v-model="examDialogVisible" :title="examDialogTitle" width="600px" @close="handleDialogClose">
      <el-form ref="examFormRef" :model="examFormData" :rules="examFormRules" label-width="100px">
        <el-form-item label="考试名称" prop="examName">
          <el-input v-model="examFormData.examName" />
        </el-form-item>
        <el-form-item label="课程类型" prop="courseTypeId">
          <el-select v-model="examFormData.courseTypeId" placeholder="请选择课程类型" style="width: 100%">
            <el-option
              v-for="course in courseTypeList"
              :key="course.courseTypeId"
              :label="course.courseName"
              :value="course.courseTypeId"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="考试日期" prop="examDate">
          <el-date-picker
            v-model="examFormData.examDate"
            type="date"
            placeholder="选择日期"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-time-picker
            v-model="examFormData.startTime"
            placeholder="选择时间"
            style="width: 100%"
            format="HH:mm"
            value-format="HH:mm"
          />
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime">
          <el-time-picker
            v-model="examFormData.endTime"
            placeholder="选择时间"
            style="width: 100%"
            format="HH:mm"
            value-format="HH:mm"
          />
        </el-form-item>
        <el-form-item label="考试地点" prop="examLocation">
          <el-input v-model="examFormData.examLocation" />
        </el-form-item>
        <el-form-item label="人数上限" prop="maxCapacity">
          <el-input-number v-model="examFormData.maxCapacity" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="状态" prop="examStatus">
          <el-select v-model="examFormData.examStatus" style="width: 100%">
            <el-option label="报名中" value="报名中" />
            <el-option label="进行中" value="进行中" />
            <el-option label="已结束" value="已结束" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="examDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitExam" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>

    <!-- 成绩录入对话框 -->
    <el-dialog v-model="scoreDialogVisible" title="录入成绩" width="500px">
      <el-form ref="scoreFormRef" :model="scoreFormData" :rules="scoreFormRules" label-width="100px">
        <el-form-item label="学员">
          <el-input v-model="scoreFormData.studentName" disabled />
        </el-form-item>
        <el-form-item label="考试">
          <el-input v-model="scoreFormData.examName" disabled />
        </el-form-item>
        <el-form-item label="成绩" prop="score">
          <el-input-number v-model="scoreFormData.score" :min="0" :max="100" style="width: 100%" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="scoreFormData.remark" type="textarea" rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="scoreDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitScore" :loading="submitting">确定</el-button>
      </template>
    </el-dialog>

    <!-- 报名列表对话框 -->
    <el-dialog v-model="registrationDialogVisible" title="报名列表" width="800px">
      <el-table :data="registrationList" border stripe>
        <el-table-column prop="studentName" label="学员" />
        <el-table-column prop="registrationTime" label="报名时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.registrationTime) || '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="registrationStatus" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getRegistrationStatusType(row.registrationStatus)">
              {{ row.registrationStatus }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted, watch } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { useUserStore } from '../../store/user'
import { 
  getExamList, 
  addExam, 
  updateExam, 
  deleteExam, 
  registerExam, 
  addExamScore,
  updateExamScore,
  getScoresByExamId,
  getScoresByStudentId,
  getRegistrationsByExamId,
  getRegistrationsByStudentId
} from '../../api/exam'
import { getStudentByUserId } from '../../api/student'
import { getCourseTypeList } from '../../api/courseType'

export default {
  name: 'ExamList',
  components: {
    Plus
  },
  setup() {
    const userStore = useUserStore()
    const activeTab = ref('exam')
    const examList = ref([])
    const scoreList = ref([])
    const myRegistrations = ref([])
    const myScores = ref([])
    const registrationList = ref([])
    const selectedExamId = ref(null)
    const loading = ref(false)
    const scoreLoading = ref(false)
    const submitting = ref(false)
    const currentStudentId = ref(null)
    const pagination = ref({
      pageNum: 1,
      pageSize: 10,
      total: 0
    })
    
    const examDialogVisible = ref(false)
    const examDialogTitle = ref('新增考试')
    const examFormRef = ref(null)
    
    const scoreDialogVisible = ref(false)
    const scoreFormRef = ref(null)

    const registrationDialogVisible = ref(false)
    
    const courseTypeList = ref([])

    const searchForm = reactive({
      courseTypeId: null,
      status: ''
    })

    const examFormData = reactive({
      examId: null,
      examName: '',
      courseTypeId: null,
      examDate: '',
      startTime: '',
      endTime: '',
      examLocation: '',
      maxCapacity: 30,
      examStatus: '报名中'
    })

    const examFormRules = {
      examName: [{ required: true, message: '请输入考试名称', trigger: 'blur' }],
      courseTypeId: [{ required: true, message: '请选择课程类型', trigger: 'change' }],
      examDate: [{ required: true, message: '请选择考试日期', trigger: 'change' }],
      startTime: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
      endTime: [{ required: true, message: '请选择结束时间', trigger: 'change' }],
      examLocation: [{ required: true, message: '请输入考试地点', trigger: 'blur' }],
      maxCapacity: [{ required: true, message: '请输入人数上限', trigger: 'blur' }]
    }

    const scoreFormData = reactive({
      scoreId: null,
      examId: null,
      studentId: null,
      studentName: '',
      examName: '',
      score: 0,
      remark: ''
    })

    const scoreFormRules = {
      score: [{ required: true, message: '请输入成绩', trigger: 'blur' }]
    }

    // 检查是否已报名
    const isRegistered = (examId) => {
      return myRegistrations.value.some(reg => reg.examId === examId)
    }

    // 加载当前用户的学生信息
    const loadCurrentUserInfo = async () => {
      if (!userStore.isStudent) return
      const userId = userStore.userInfo?.userId || userStore.userInfo?.user_id
      if (!userId) {
        console.error('无法获取用户ID')
        ElMessage.error('无法获取用户信息，请重新登录')
        return
      }

      try {
        const res = await getStudentByUserId(userId)
        if (res.code === 200 && res.data) {
          currentStudentId.value = res.data.studentId
          console.log('成功加载学员信息，studentId:', currentStudentId.value)
        } else {
          console.error('加载学员信息失败:', res.message)
          ElMessage.warning('加载学员信息失败，部分功能可能无法使用')
        }
      } catch (error) {
        console.error('加载用户信息失败:', error)
        ElMessage.error('加载用户信息失败，请刷新页面重试')
      }
    }

    // 加载考试列表
    const loadExams = async () => {
      loading.value = true
      try {
        const params = {
          pageNum: pagination.value.pageNum,
          pageSize: pagination.value.pageSize
        }
        if (userStore.isAdmin && searchForm.courseTypeId) {
          params.courseTypeId = searchForm.courseTypeId
        }
        if (userStore.isAdmin && searchForm.status) {
          params.status = searchForm.status
        }
        
        const res = await getExamList(params)
        if (res.code === 200) {
          if (res.data.records) {
            examList.value = res.data.records || []
            pagination.value.total = res.data.total || 0
          } else {
            examList.value = res.data || []
            pagination.value.total = examList.value.length
          }
          
          // 如果是学员，加载报名信息以判断是否已报名
          if (userStore.isStudent && currentStudentId.value) {
            await loadMyRegistrations()
          }
        }
      } catch (error) {
        ElMessage.error('加载考试列表失败')
      } finally {
        loading.value = false
      }
    }

    const handleSizeChange = (val) => {
      pagination.value.pageSize = val
      pagination.value.pageNum = 1
      loadExams()
    }

    const handleCurrentChange = (val) => {
      pagination.value.pageNum = val
      loadExams()
    }

    // 加载我的报名（学员）
    const loadMyRegistrations = async () => {
      if (!currentStudentId.value) {
        console.warn('currentStudentId 未设置，无法加载报名列表')
        return
      }
      loading.value = true
      try {
        const res = await getRegistrationsByStudentId(currentStudentId.value)
        if (res.code === 200) {
          myRegistrations.value = res.data || []
        } else {
          ElMessage.error(res.message || '加载报名列表失败')
        }
      } catch (error) {
        console.error('加载报名列表失败:', error)
        ElMessage.error('加载报名列表失败')
      } finally {
        loading.value = false
      }
    }

    // 加载我的成绩（学员）
    const loadMyScores = async () => {
      if (!currentStudentId.value) {
        console.warn('currentStudentId 未设置，无法加载成绩')
        return
      }
      loading.value = true
      try {
        const res = await getScoresByStudentId(currentStudentId.value)
        if (res.code === 200) {
          myScores.value = res.data || []
        } else {
          ElMessage.error(res.message || '加载成绩失败')
        }
      } catch (error) {
        console.error('加载成绩失败:', error)
        ElMessage.error('加载成绩失败')
      } finally {
        loading.value = false
      }
    }

    // 加载成绩列表（管理员和教练）
    const loadScores = async () => {
      if (!selectedExamId.value) return
      scoreLoading.value = true
      try {
        const res = await getScoresByExamId(selectedExamId.value)
        if (res.code === 200) {
          scoreList.value = res.data || []
        }
      } catch (error) {
        ElMessage.error('加载成绩列表失败')
      } finally {
        scoreLoading.value = false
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

    const handleAddExam = () => {
      examDialogTitle.value = '新增考试'
      Object.assign(examFormData, {
        examId: null,
        examName: '',
        courseTypeId: null,
        examDate: '',
        startTime: '',
        endTime: '',
        examLocation: '',
        maxCapacity: 30,
        examStatus: '报名中'
      })
      examDialogVisible.value = true
    }

    const handleDialogClose = () => {
      examFormRef.value?.resetFields()
    }

    const handleEditExam = (row) => {
      examDialogTitle.value = '编辑考试'
      Object.assign(examFormData, {
        examId: row.examId,
        examName: row.examName,
        courseTypeId: row.courseTypeId,
        examDate: row.examDate,
        startTime: row.startTime,
        endTime: row.endTime,
        examLocation: row.examLocation,
        maxCapacity: row.maxCapacity,
        examStatus: row.examStatus
      })
      examDialogVisible.value = true
    }

    const handleDeleteExam = async (row) => {
      try {
        await ElMessageBox.confirm('确定要删除该考试吗？', '提示', { type: 'warning' })
        await deleteExam(row.examId)
        ElMessage.success('删除成功')
        loadExams()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }

    const handleSubmitExam = async () => {
      if (!examFormRef.value) return
      await examFormRef.value.validate(async (valid) => {
        if (valid) {
          submitting.value = true
          try {
            if (examFormData.examId) {
              await updateExam(examFormData)
              ElMessage.success('更新成功')
            } else {
              await addExam(examFormData)
              ElMessage.success('添加成功')
            }
            examDialogVisible.value = false
            loadExams()
          } catch (error) {
            ElMessage.error(error.message || '操作失败')
          } finally {
            submitting.value = false
          }
        }
      })
    }

    const handleRegister = async (exam) => {
      if (!currentStudentId.value) {
        ElMessage.error('无法获取学员信息')
        return
      }
      try {
        await ElMessageBox.confirm(`确定要报名 ${exam.examName} 吗？`, '提示', { type: 'info' })
        await registerExam({
          examId: exam.examId,
          studentId: currentStudentId.value
        })
        ElMessage.success('报名成功')
        await loadExams()
        await loadMyRegistrations()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error(error.message || '报名失败')
        }
      }
    }

    const handleViewRegistrations = async (row) => {
      try {
        const res = await getRegistrationsByExamId(row.examId)
        if (res.code === 200) {
          registrationList.value = res.data || []
          registrationDialogVisible.value = true
        }
      } catch (error) {
        ElMessage.error('加载报名列表失败')
      }
    }

    const handleAddScore = (row) => {
      Object.assign(scoreFormData, {
        scoreId: row.scoreId || null,
        examId: row.examId,
        studentId: row.studentId,
        studentName: row.studentName,
        examName: row.examName,
        score: row.score || 0,
        remark: row.remark || ''
      })
      scoreDialogVisible.value = true
    }

    const handleSubmitScore = async () => {
      if (!scoreFormRef.value) return
      await scoreFormRef.value.validate(async (valid) => {
        if (valid) {
          submitting.value = true
          try {
            const userId = userStore.userInfo?.userId || userStore.userInfo?.user_id
            const scoreData = {
              examId: scoreFormData.examId,
              studentId: scoreFormData.studentId,
              score: scoreFormData.score,
              entryPersonId: userId,
              remark: scoreFormData.remark
            }
            
            if (scoreFormData.scoreId) {
              scoreData.scoreId = scoreFormData.scoreId
              await updateExamScore(scoreData)
              ElMessage.success('成绩更新成功')
            } else {
              await addExamScore(scoreData)
              ElMessage.success('成绩录入成功')
            }
            scoreDialogVisible.value = false
            loadScores()
          } catch (error) {
            ElMessage.error(error.message || '操作失败')
          } finally {
            submitting.value = false
          }
        }
      })
    }

    const handleSearch = () => {
      pagination.value.pageNum = 1
      loadExams()
    }

    const handleReset = () => {
      Object.assign(searchForm, {
        courseTypeId: null,
        status: ''
      })
      loadExams()
    }

    const getExamStatusType = (status) => {
      const map = {
        '报名中': 'success',
        '进行中': 'warning',
        '已结束': 'info'
      }
      return map[status] || ''
    }

    const getPassStatusType = (status) => {
      const map = {
        '未考试': 'info',
        '已通过': 'success',
        '未通过': 'danger'
      }
      return map[status] || ''
    }

    const getRegistrationStatusType = (status) => {
      const map = {
        '已报名': 'success',
        '已取消': 'danger'
      }
      return map[status] || 'info'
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

    // 监听标签页切换，重新加载数据
    watch(activeTab, async (newTab) => {
      if (newTab === 'myRegistrations' && userStore.isStudent) {
        // 确保 studentId 已加载
        if (!currentStudentId.value) {
          await loadCurrentUserInfo()
        }
        if (currentStudentId.value) {
          loadMyRegistrations()
        }
      } else if (newTab === 'myScores' && userStore.isStudent) {
        // 确保 studentId 已加载
        if (!currentStudentId.value) {
          await loadCurrentUserInfo()
        }
        if (currentStudentId.value) {
          loadMyScores()
        }
      }
    })

    onMounted(async () => {
      await loadCourseTypeList()
      await loadCurrentUserInfo()
      await loadExams()
      
      // 学员加载我的成绩和报名
      if (userStore.isStudent && currentStudentId.value) {
        await loadMyScores()
        await loadMyRegistrations()
      }
    })

    return {
      userStore,
      activeTab,
      examList,
      scoreList,
      myRegistrations,
      myScores,
      registrationList,
      selectedExamId,
      loading,
      scoreLoading,
      submitting,
      examDialogVisible,
      examDialogTitle,
      examFormRef,
      examFormData,
      examFormRules,
      scoreDialogVisible,
      scoreFormRef,
      scoreFormData,
      scoreFormRules,
      registrationDialogVisible,
      courseTypeList,
      searchForm,
      pagination,
      isRegistered,
      loadScores,
      handleAddExam,
      handleDialogClose,
      handleEditExam,
      handleDeleteExam,
      handleSubmitExam,
      handleRegister,
      handleViewRegistrations,
      handleAddScore,
      handleSubmitScore,
      handleSearch,
      handleReset,
      handleSizeChange,
      handleCurrentChange,
      getExamStatusType,
      getPassStatusType,
      getRegistrationStatusType,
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

.table-header h2 {
  margin: 0;
  font-size: 20px;
  color: #303133;
}

.search-card {
  margin-bottom: 20px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.exam-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.exam-info p {
  margin: 8px 0;
  color: #606266;
}
</style>
