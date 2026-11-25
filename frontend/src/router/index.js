import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('../layout/MainLayout.vue'),
    redirect: () => {
      // 根据用户角色重定向到不同页面
      const userInfoStr = localStorage.getItem('userInfo')
      if (userInfoStr) {
        try {
          const userInfo = JSON.parse(userInfoStr)
          const roleId = userInfo.roleId || userInfo.role_id
          if (roleId === 1) {
            return '/dashboard'
          } else {
            return '/welcome'
          }
        } catch (e) {
          return '/welcome'
        }
      }
      return '/welcome'
    },
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue'),
        meta: { title: '首页', requiresAuth: true, roles: [1] }
      },
      {
        path: 'welcome',
        name: 'Welcome',
        component: () => import('../views/Welcome.vue'),
        meta: { title: '欢迎', requiresAuth: true, roles: [2, 3] }
      },
      {
        path: 'student',
        name: 'Student',
        component: () => import('../views/student/StudentList.vue'),
        meta: { title: '学员管理', requiresAuth: true, roles: [1, 2] }
      },
      {
        path: 'coach',
        name: 'Coach',
        component: () => import('../views/coach/CoachList.vue'),
        meta: { title: '教练管理', requiresAuth: true, roles: [1] }
      },
      {
        path: 'appointment',
        name: 'Appointment',
        component: () => import('../views/appointment/AppointmentList.vue'),
        meta: { title: '课程预约', requiresAuth: true, roles: [1, 2, 3] }
      },
      {
        path: 'attendance',
        name: 'Attendance',
        component: () => import('../views/attendance/AttendanceList.vue'),
        meta: { title: '考勤管理', requiresAuth: true, roles: [1, 2] }
      },
      {
        path: 'exam',
        name: 'Exam',
        component: () => import('../views/exam/ExamList.vue'),
        meta: { title: '考试管理', requiresAuth: true, roles: [1, 2, 3] }
      },
      {
        path: 'course-type',
        name: 'CourseType',
        component: () => import('../views/course/CourseTypeList.vue'),
        meta: { title: '课程类型', requiresAuth: true, roles: [1] }
      },
      {
        path: 'field',
        name: 'Field',
        component: () => import('../views/field/FieldList.vue'),
        meta: { title: '训练场地', requiresAuth: true, roles: [1] }
      },
      {
        path: 'notice',
        name: 'Notice',
        component: () => import('../views/notice/NoticeList.vue'),
        meta: { title: '系统公告', requiresAuth: true, roles: [1] }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

router.beforeEach((to, from, next) => {
  // 如果访问登录页，直接通过
  if (to.path === '/login') {
    next()
    return
  }

  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next('/login')
      return
    }
    
    // 检查角色权限
    if (to.meta.roles) {
      const userInfoStr = localStorage.getItem('userInfo')
      if (!userInfoStr) {
        // 没有用户信息，跳转到登录页
        next('/login')
        return
      }
      
      try {
        const userInfo = JSON.parse(userInfoStr)
        const userRoleId = userInfo.roleId || userInfo.role_id
        
        if (!userRoleId) {
          // 没有角色信息，跳转到登录页
          next('/login')
          return
        }
        
        if (!to.meta.roles.includes(userRoleId)) {
          // 没有权限访问当前路由，根据角色跳转到对应的首页
          if (userRoleId === 1) {
            // 管理员跳转到dashboard
            if (to.path !== '/dashboard') {
              next('/dashboard')
              return
            }
          } else {
            // 普通用户跳转到welcome
            if (to.path !== '/welcome') {
              next('/welcome')
              return
            }
          }
          // 如果已经在对应首页但没有权限，说明用户信息有问题，跳转到登录页
          next('/login')
          return
        }
      } catch (e) {
        // 解析用户信息失败，跳转到登录页
        next('/login')
        return
      }
    }
  }
  next()
})

export default router



