import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
import './styles/index.css'

const app = createApp(App)

// 注册所有图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.use(store)
app.use(router)
app.use(ElementPlus, {
  locale: zhCn
})

// 忽略 ResizeObserver 的警告（这是 Element Plus 的内部问题，不影响功能）
const originalError = console.error
console.error = (...args) => {
  if (args[0]?.includes?.('ResizeObserver loop completed with undelivered notifications')) {
    return
  }
  originalError.apply(console, args)
}

// 全局错误处理 - 忽略 ResizeObserver 相关错误
window.addEventListener('error', (event) => {
  if (event.message?.includes?.('ResizeObserver')) {
    event.preventDefault()
    return false
  }
})

// Vue 错误处理
app.config.errorHandler = (err, instance, info) => {
  if (err?.message?.includes?.('ResizeObserver')) {
    return
  }
  console.error('Vue Error:', err, info)
}

app.mount('#app')





