<template>
  <div class="login-container">
    <!-- 左侧装饰区域 -->
    <div class="login-left">
      <div class="left-content">
        <div class="logo-section">
          <div class="logo-icon">
            <el-icon :size="60"><Guide /></el-icon>
          </div>
          <h1 class="system-title">驾校管理系统</h1>
          <p class="system-subtitle">Driving School Management System</p>
        </div>
        <div class="feature-list">
          <div class="feature-item">
            <el-icon :size="24" class="feature-icon"><UserFilled /></el-icon>
            <span>学员信息管理</span>
          </div>
          <div class="feature-item">
            <el-icon :size="24" class="feature-icon"><Calendar /></el-icon>
            <span>课程预约系统</span>
          </div>
          <div class="feature-item">
            <el-icon :size="24" class="feature-icon"><DocumentChecked /></el-icon>
            <span>考试管理平台</span>
          </div>
          <div class="feature-item">
            <el-icon :size="24" class="feature-icon"><DataAnalysis /></el-icon>
            <span>数据统计分析</span>
          </div>
        </div>
      </div>
      <div class="decoration-shapes">
        <div class="shape shape-1"></div>
        <div class="shape shape-2"></div>
        <div class="shape shape-3"></div>
      </div>
    </div>

    <!-- 右侧登录表单区域 -->
    <div class="login-right">
      <div class="login-box">
        <div class="login-header">
          <h2>欢迎登录</h2>
          <p>Welcome Back</p>
        </div>
        <el-form
          ref="loginFormRef"
          :model="loginForm"
          :rules="loginRules"
          class="login-form"
          size="large"
        >
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              :prefix-icon="User"
              clearable
              class="login-input"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              :prefix-icon="Lock"
              show-password
              @keyup.enter="handleLogin"
              class="login-input"
            />
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              class="login-button"
              :loading="loading"
              @click="handleLogin"
            >
              {{ loading ? '登录中...' : '立即登录' }}
            </el-button>
          </el-form-item>
        </el-form>
        <div class="login-footer">
          <div class="tips">
            <el-icon><InfoFilled /></el-icon>
            <span>默认账号：admin / 123456</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../store/user'
import { login } from '../api/user'
import { ElMessage } from 'element-plus'
import { User, Lock, Guide, UserFilled, Calendar, DocumentChecked, DataAnalysis, InfoFilled } from '@element-plus/icons-vue'

export default {
  name: 'LoginView',
  components: {
    Guide,
    UserFilled,
    Calendar,
    DocumentChecked,
    DataAnalysis,
    InfoFilled
  },
  setup() {
    const router = useRouter()
    const userStore = useUserStore()
    const loginFormRef = ref(null)
    const loading = ref(false)

    const loginForm = reactive({
      username: '',
      password: ''
    })

    const loginRules = {
      username: [
        { required: true, message: '请输入用户名', trigger: 'blur' }
      ],
      password: [
        { required: true, message: '请输入密码', trigger: 'blur' },
        { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
      ]
    }

    const handleLogin = async () => {
      if (!loginFormRef.value) return
      await loginFormRef.value.validate(async (valid) => {
        if (valid) {
          loading.value = true
          try {
            const res = await login(loginForm)
            if (res.code === 200) {
              userStore.setUserInfo(res.data.user)
              userStore.setToken(res.data.token)
              ElMessage.success('登录成功')
              // 根据角色跳转到不同首页
              const roleId = res.data.user?.roleId || res.data.user?.role_id
              if (roleId === 1) {
                router.push('/dashboard')
              } else {
                router.push('/welcome')
              }
            }
          } catch (error) {
            ElMessage.error(error.message || '登录失败')
          } finally {
            loading.value = false
          }
        }
      })
    }

    return {
      loginFormRef,
      loginForm,
      loginRules,
      loading,
      handleLogin,
      User,
      Lock
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  height: 100vh;
  width: 100%;
  overflow: hidden;
  background: #f5f7fa;
}

/* 左侧装饰区域 */
.login-left {
  flex: 1;
  position: relative;
  background: linear-gradient(135deg, #409eff 0%, #66b1ff 50%, #79bbff 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.left-content {
  position: relative;
  z-index: 2;
  color: #fff;
  text-align: center;
  padding: 60px 40px;
}

.logo-section {
  margin-bottom: 60px;
}

.logo-icon {
  margin-bottom: 20px;
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-20px);
  }
}

.system-title {
  font-size: 42px;
  font-weight: 600;
  margin: 0 0 15px 0;
  letter-spacing: 2px;
  text-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.system-subtitle {
  font-size: 16px;
  opacity: 0.9;
  letter-spacing: 1px;
  margin: 0;
}

.feature-list {
  display: flex;
  flex-direction: column;
  gap: 25px;
  margin-top: 50px;
}

.feature-item {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  font-size: 16px;
  padding: 12px 20px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(10px);
  border-radius: 8px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  transition: all 0.3s ease;
}

.feature-item:hover {
  background: rgba(255, 255, 255, 0.25);
  transform: translateX(10px);
}

.feature-icon {
  color: #fff;
}

/* 装饰形状 */
.decoration-shapes {
  position: absolute;
  width: 100%;
  height: 100%;
  top: 0;
  left: 0;
  overflow: hidden;
  z-index: 1;
}

.shape {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.1);
  animation: move 20s infinite;
}

.shape-1 {
  width: 300px;
  height: 300px;
  top: -100px;
  left: -100px;
  animation-delay: 0s;
}

.shape-2 {
  width: 200px;
  height: 200px;
  bottom: -50px;
  right: -50px;
  animation-delay: 5s;
}

.shape-3 {
  width: 150px;
  height: 150px;
  top: 50%;
  right: 10%;
  animation-delay: 10s;
}

@keyframes move {
  0%, 100% {
    transform: translate(0, 0) scale(1);
  }
  33% {
    transform: translate(50px, 50px) scale(1.1);
  }
  66% {
    transform: translate(-30px, 30px) scale(0.9);
  }
}

/* 右侧登录表单区域 */
.login-right {
  flex: 0 0 500px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  padding: 40px;
  box-shadow: -4px 0 20px rgba(0, 0, 0, 0.05);
}

.login-box {
  width: 100%;
  max-width: 420px;
  animation: slideIn 0.5s ease-out;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateX(30px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.login-header h2 {
  color: #303133;
  font-size: 32px;
  font-weight: 600;
  margin: 0 0 8px 0;
  letter-spacing: 1px;
}

.login-header p {
  color: #909399;
  font-size: 14px;
  margin: 0;
  letter-spacing: 0.5px;
}

.login-form {
  margin-top: 10px;
}

.login-form :deep(.el-form-item) {
  margin-bottom: 24px;
}

.login-input :deep(.el-input__wrapper) {
  padding: 12px 15px;
  border-radius: 8px;
  box-shadow: 0 0 0 1px #dcdfe6 inset;
  transition: all 0.3s ease;
}

.login-input :deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px #409eff inset;
}

.login-input :deep(.el-input.is-focus .el-input__wrapper) {
  box-shadow: 0 0 0 1px #409eff inset;
}

.login-input :deep(.el-input__inner) {
  font-size: 15px;
}

.login-button {
  width: 100%;
  height: 48px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 8px;
  background: linear-gradient(135deg, #409eff 0%, #66b1ff 100%);
  border: none;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.3);
}

.login-button:hover {
  background: linear-gradient(135deg, #66b1ff 0%, #409eff 100%);
  box-shadow: 0 6px 16px rgba(64, 158, 255, 0.4);
  transform: translateY(-2px);
}

.login-button:active {
  transform: translateY(0);
}

.login-footer {
  margin-top: 30px;
  text-align: center;
}

.tips {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 10px 16px;
  background: #ecf5ff;
  border-radius: 6px;
  color: #409eff;
  font-size: 13px;
}

.tips .el-icon {
  font-size: 16px;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .login-left {
    display: none;
  }
  
  .login-right {
    flex: 1;
  }
}

@media (max-width: 768px) {
  .login-right {
    padding: 20px;
  }
  
  .login-box {
    max-width: 100%;
  }
  
  .system-title {
    font-size: 32px;
  }
}
</style>



