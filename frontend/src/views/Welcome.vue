<template>
  <div class="welcome-container">
    <!-- 欢迎横幅 -->
    <div class="welcome-banner">
      <div class="banner-content">
        <el-icon :size="80" class="welcome-icon"><Guide /></el-icon>
        <h1 class="welcome-title">欢迎使用驾校管理系统</h1>
        <p class="welcome-subtitle">Welcome to Driving School Management System</p>
        <p class="welcome-greeting">您好，{{ userStore.userInfo?.realName || '用户' }}！</p>
      </div>
    </div>

    <!-- 系统介绍 -->
    <el-card class="intro-card">
      <template #header>
        <div class="card-header">
          <el-icon :size="24"><InfoFilled /></el-icon>
          <span>系统介绍</span>
        </div>
      </template>
      <div class="intro-content">
        <p class="intro-text">
          驾校管理系统是一套专业的驾校业务管理平台，旨在为驾校提供全方位的数字化管理解决方案。
          系统涵盖了学员管理、教练管理、课程预约、考试管理、考勤管理等核心功能模块，
          帮助驾校提高管理效率，优化业务流程，提升服务质量。
        </p>
        <div class="feature-grid">
          <div class="feature-item">
            <el-icon :size="32" class="feature-icon"><UserFilled /></el-icon>
            <h3>学员管理</h3>
            <p>完善的学员信息管理，包括基本信息、学习进度、考试记录等</p>
          </div>
          <div class="feature-item">
            <el-icon :size="32" class="feature-icon"><Avatar /></el-icon>
            <h3>教练管理</h3>
            <p>教练信息管理，工作安排，教学评价等功能</p>
          </div>
          <div class="feature-item">
            <el-icon :size="32" class="feature-icon"><Calendar /></el-icon>
            <h3>课程预约</h3>
            <p>灵活的课程预约系统，支持在线预约、取消、改期等操作</p>
          </div>
          <div class="feature-item">
            <el-icon :size="32" class="feature-icon"><DocumentChecked /></el-icon>
            <h3>考试管理</h3>
            <p>考试报名、成绩查询、证书管理等完整的考试流程管理</p>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 使用指南 -->
    <el-card class="guide-card">
      <template #header>
        <div class="card-header">
          <el-icon :size="24"><Reading /></el-icon>
          <span>使用指南</span>
        </div>
      </template>
      <div class="guide-content">
        <el-steps :active="activeStep" direction="vertical" finish-status="success">
          <el-step title="登录系统">
            <template #description>
              <div class="step-content">
                <p>使用您的用户名和密码登录系统。首次登录后，建议及时修改密码以确保账户安全。</p>
              </div>
            </template>
          </el-step>
          <el-step title="浏览功能模块">
            <template #description>
              <div class="step-content">
                <p>通过左侧导航菜单访问各个功能模块。根据您的角色权限，系统会显示相应的功能菜单。</p>
                <ul class="guide-list">
                  <li v-if="userStore.isCoach || userStore.isAdmin">
                    <strong>学员管理：</strong>查看和管理学员信息
                  </li>
                  <li>
                    <strong>课程预约：</strong>预约或查看课程安排
                  </li>
                  <li v-if="userStore.isCoach || userStore.isAdmin">
                    <strong>考勤管理：</strong>记录和查看考勤信息
                  </li>
                  <li>
                    <strong>考试管理：</strong>报名考试、查询成绩
                  </li>
                </ul>
              </div>
            </template>
          </el-step>
          <el-step title="进行操作">
            <template #description>
              <div class="step-content">
                <p>在各个功能模块中进行相应的操作，如添加、编辑、删除、查询等。系统会实时保存您的操作结果。</p>
              </div>
            </template>
          </el-step>
          <el-step title="查看信息">
            <template #description>
              <div class="step-content">
                <p>随时查看您的个人信息、学习进度、考试记录等重要信息。</p>
              </div>
            </template>
          </el-step>
        </el-steps>
      </div>
    </el-card>

    <!-- 快速操作 -->
    <el-card class="quick-actions-card">
      <template #header>
        <div class="card-header">
          <el-icon :size="24"><Operation /></el-icon>
          <span>快速操作</span>
        </div>
      </template>
      <div class="actions-grid">
        <el-button 
          type="primary" 
          :icon="Calendar" 
          size="large"
          @click="goToAppointment"
        >
          课程预约
        </el-button>
        <el-button 
          type="success" 
          :icon="EditPen" 
          size="large"
          @click="goToExam"
        >
          考试管理
        </el-button>
        <el-button 
          v-if="userStore.isCoach || userStore.isAdmin"
          type="warning" 
          :icon="User" 
          size="large"
          @click="goToStudent"
        >
          学员管理
        </el-button>
        <el-button 
          v-if="userStore.isCoach || userStore.isAdmin"
          type="info" 
          :icon="DocumentChecked" 
          size="large"
          @click="goToAttendance"
        >
          考勤管理
        </el-button>
      </div>
    </el-card>

    <!-- 注意事项 -->
    <el-card class="notice-card">
      <template #header>
        <div class="card-header">
          <el-icon :size="24"><Bell /></el-icon>
          <span>注意事项</span>
        </div>
      </template>
      <div class="notice-content">
        <el-alert
          title="系统使用提示"
          type="info"
          :closable="false"
          show-icon
        >
          <ul class="notice-list">
            <li>请妥善保管您的登录账号和密码，不要泄露给他人</li>
            <li>课程预约后请按时参加，如需取消请提前通知</li>
            <li>考试报名前请确认个人信息准确无误</li>
            <li>如有任何问题，请联系系统管理员</li>
            <li>系统数据会定期备份，请放心使用</li>
          </ul>
        </el-alert>
      </div>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../store/user'
import {
  Guide,
  InfoFilled,
  UserFilled,
  Avatar,
  Calendar,
  DocumentChecked,
  Reading,
  Operation,
  EditPen,
  User,
  Bell
} from '@element-plus/icons-vue'

export default {
  name: 'WelcomeView',
  components: {
    Guide,
    InfoFilled,
    UserFilled,
    Avatar,
    Calendar,
    DocumentChecked,
    Reading,
    Operation,
    Bell
  },
  setup() {
    const router = useRouter()
    const userStore = useUserStore()
    const activeStep = ref(0)

    onMounted(() => {
      // 自动播放步骤动画
      const steps = [0, 1, 2, 3]
      let current = 0
      const timer = setInterval(() => {
        if (current < steps.length) {
          activeStep.value = steps[current]
          current++
        } else {
          clearInterval(timer)
        }
      }, 2000)
    })

    const goToAppointment = () => {
      router.push('/appointment')
    }

    const goToExam = () => {
      router.push('/exam')
    }

    const goToStudent = () => {
      router.push('/student')
    }

    const goToAttendance = () => {
      router.push('/attendance')
    }

    return {
      userStore,
      activeStep,
      Calendar,
      EditPen,
      User,
      DocumentChecked,
      goToAppointment,
      goToExam,
      goToStudent,
      goToAttendance
    }
  }
}
</script>

<style scoped>
.welcome-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

/* 欢迎横幅 */
.welcome-banner {
  background: linear-gradient(135deg, #409eff 0%, #66b1ff 100%);
  border-radius: 12px;
  padding: 60px 40px;
  margin-bottom: 30px;
  text-align: center;
  color: #fff;
  box-shadow: 0 4px 20px rgba(64, 158, 255, 0.3);
}

.banner-content {
  animation: fadeInDown 0.8s ease-out;
}

@keyframes fadeInDown {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.welcome-icon {
  margin-bottom: 20px;
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-10px);
  }
}

.welcome-title {
  font-size: 36px;
  font-weight: 600;
  margin: 20px 0 10px 0;
  letter-spacing: 2px;
}

.welcome-subtitle {
  font-size: 18px;
  opacity: 0.9;
  margin-bottom: 15px;
  letter-spacing: 1px;
}

.welcome-greeting {
  font-size: 20px;
  margin-top: 20px;
  font-weight: 500;
}

/* 卡片样式 */
.intro-card,
.guide-card,
.quick-actions-card,
.notice-card {
  margin-bottom: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

/* 系统介绍 */
.intro-content {
  padding: 10px 0;
}

.intro-text {
  font-size: 16px;
  line-height: 1.8;
  color: #606266;
  margin-bottom: 30px;
  text-align: justify;
}

.feature-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 25px;
  margin-top: 30px;
}

.feature-item {
  text-align: center;
  padding: 25px;
  background: #f5f7fa;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.feature-item:hover {
  background: #ecf5ff;
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.2);
}

.feature-icon {
  color: #409eff;
  margin-bottom: 15px;
}

.feature-item h3 {
  font-size: 18px;
  color: #303133;
  margin: 15px 0 10px 0;
}

.feature-item p {
  font-size: 14px;
  color: #606266;
  line-height: 1.6;
  margin: 0;
}

/* 使用指南 */
.guide-content {
  padding: 20px 0;
}

.step-content {
  padding: 10px 0;
}

.step-content p {
  margin-bottom: 10px;
  color: #606266;
  line-height: 1.8;
}

.guide-list {
  margin: 15px 0 0 20px;
  color: #606266;
  line-height: 2;
}

.guide-list li {
  margin-bottom: 8px;
}

.guide-list strong {
  color: #409eff;
}

/* 快速操作 */
.actions-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  padding: 20px 0;
}

.actions-grid .el-button {
  height: 60px;
  font-size: 16px;
}

/* 注意事项 */
.notice-content {
  padding: 10px 0;
}

.notice-list {
  margin: 15px 0 0 20px;
  line-height: 2;
  color: #606266;
}

.notice-list li {
  margin-bottom: 8px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .welcome-title {
    font-size: 28px;
  }

  .welcome-subtitle {
    font-size: 16px;
  }

  .feature-grid {
    grid-template-columns: 1fr;
  }

  .actions-grid {
    grid-template-columns: 1fr;
  }
}
</style>

