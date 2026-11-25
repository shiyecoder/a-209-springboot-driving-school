import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => {
    const storedUserInfo = localStorage.getItem('userInfo')
    return {
      userInfo: storedUserInfo ? JSON.parse(storedUserInfo) : null,
      token: localStorage.getItem('token') || ''
    }
  },
  getters: {
    userRoleId: (state) => {
      return state.userInfo?.roleId || state.userInfo?.role_id || null
    },
    isAdmin: (state) => {
      const roleId = state.userInfo?.roleId || state.userInfo?.role_id
      return roleId === 1
    },
    isCoach: (state) => {
      const roleId = state.userInfo?.roleId || state.userInfo?.role_id
      return roleId === 2
    },
    isStudent: (state) => {
      const roleId = state.userInfo?.roleId || state.userInfo?.role_id
      return roleId === 3
    }
  },
  actions: {
    setUserInfo(userInfo) {
      this.userInfo = userInfo
      localStorage.setItem('userInfo', JSON.stringify(userInfo))
    },
    setToken(token) {
      this.token = token
      localStorage.setItem('token', token)
    },
    logout() {
      this.userInfo = null
      this.token = ''
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }
})





