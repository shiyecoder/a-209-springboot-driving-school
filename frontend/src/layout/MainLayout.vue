<template>
  <el-container class="main-container">
    <el-aside width="200px" class="sidebar">
      <div class="logo">
        <h3>驾校管理系统</h3>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        class="sidebar-menu"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409eff"
      >
        <!-- 管理员看到统计首页，普通用户看到欢迎页 -->
        <el-menu-item v-if="userStore.isAdmin" index="/dashboard">
          <el-icon><DataBoard /></el-icon>
          <span>首页</span>
        </el-menu-item>
        <el-menu-item v-if="userStore.isCoach || userStore.isStudent" index="/welcome">
          <el-icon><DataBoard /></el-icon>
          <span>首页</span>
        </el-menu-item>
        
        <!-- 管理员和教练可以看到学员管理 -->
        <el-menu-item v-if="hasPermission([1, 2])" index="/student">
          <el-icon><User /></el-icon>
          <span>学员管理</span>
        </el-menu-item>
        
        <!-- 只有管理员可以看到教练管理 -->
        <el-menu-item v-if="hasPermission([1])" index="/coach">
          <el-icon><Avatar /></el-icon>
          <span>教练管理</span>
        </el-menu-item>
        
        <!-- 所有角色都可以看到课程预约 -->
        <el-menu-item index="/appointment">
          <el-icon><Calendar /></el-icon>
          <span>课程预约</span>
        </el-menu-item>
        
        <!-- 管理员和教练可以看到考勤管理 -->
        <el-menu-item v-if="hasPermission([1, 2])" index="/attendance">
          <el-icon><DocumentChecked /></el-icon>
          <span>考勤管理</span>
        </el-menu-item>
        
        <!-- 管理员和教练看到考试管理，学生看到考试报名 -->
        <el-menu-item v-if="hasPermission([1, 2])" index="/exam">
          <el-icon><EditPen /></el-icon>
          <span>考试管理</span>
        </el-menu-item>
        <el-menu-item v-if="userStore.isStudent" index="/exam">
          <el-icon><EditPen /></el-icon>
          <span>考试报名</span>
        </el-menu-item>
        
        <!-- 只有管理员可以看到课程类型 -->
        <el-menu-item v-if="hasPermission([1])" index="/course-type">
          <el-icon><Reading /></el-icon>
          <span>课程类型</span>
        </el-menu-item>
        
        <!-- 只有管理员可以看到训练场地 -->
        <el-menu-item v-if="hasPermission([1])" index="/field">
          <el-icon><Location /></el-icon>
          <span>训练场地</span>
        </el-menu-item>
        
        <!-- 只有管理员可以看到系统公告 -->
        <el-menu-item v-if="hasPermission([1])" index="/notice">
          <el-icon><Bell /></el-icon>
          <span>系统公告</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container class="right-container">
      <el-header class="header">
        <div class="header-left">
          <h3>{{ currentTitle }}</h3>
        </div>
        <div class="header-right">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-icon><Avatar /></el-icon>
              <span>{{ userStore.userInfo?.realName || '用户' }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '../store/user'
import { ElMessage } from 'element-plus'
import {
  DataBoard,
  User,
  Avatar,
  Calendar,
  DocumentChecked,
  EditPen,
  Reading,
  Location,
  Bell,
  ArrowDown
} from '@element-plus/icons-vue'

export default {
  name: 'MainLayout',
  components: {
    DataBoard,
    User,
    Avatar,
    Calendar,
    DocumentChecked,
    EditPen,
    Reading,
    Location,
    Bell,
    ArrowDown
  },
  setup() {
    const route = useRoute()
    const router = useRouter()
    const userStore = useUserStore()

    const activeMenu = computed(() => route.path)
    const currentTitle = computed(() => route.meta.title || '首页')

    // 检查用户是否有权限访问某个菜单
    const hasPermission = (roles) => {
      const userRoleId = userStore.userRoleId
      if (!userRoleId) return false
      return roles.includes(userRoleId)
    }

    const handleCommand = (command) => {
      if (command === 'logout') {
        userStore.logout()
        ElMessage.success('退出成功')
        router.push('/login')
      }
    }

    return {
      userStore,
      activeMenu,
      currentTitle,
      handleCommand,
      hasPermission
    }
  }
}
</script>

<style scoped>
.main-container {
  height: 100vh;
  width: 100%;
  overflow: hidden;
}

.sidebar {
  background-color: #304156;
  overflow-y: auto;
  height: 100vh;
  position: fixed;
  left: 0;
  top: 0;
}

.right-container {
  margin-left: 200px;
  width: calc(100% - 200px);
  min-height: 100vh;
}

.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  background-color: #2b3a4a;
  color: #fff;
}

.logo h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 500;
}

.sidebar-menu {
  border-right: none;
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left h3 {
  margin: 0;
  color: #303133;
  font-size: 20px;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
  color: #303133;
}

.user-info span {
  margin: 0 8px;
}

.main-content {
  background-color: #f5f7fa;
  padding: 20px;
  overflow-y: auto;
  min-height: calc(100vh - 60px);
  width: 100%;
  box-sizing: border-box;
}

/* 菜单项图标样式 */
.sidebar-menu :deep(.el-menu-item) {
  height: 50px;
  line-height: 50px;
}

.sidebar-menu :deep(.el-icon) {
  margin-right: 8px;
  font-size: 18px;
}
</style>




