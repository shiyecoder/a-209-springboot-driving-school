const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true,
  devServer: {
    port: 8081,
    client: {
      overlay: {
        errors: true,
        warnings: false,
        runtimeErrors: (error) => {
          // 忽略 ResizeObserver 相关的运行时错误
          const errorMessage = error?.message || error?.toString() || ''
          if (errorMessage.includes('ResizeObserver')) {
            return false
          }
          return true
        }
      }
    },
    // 如果上面的配置不起作用，可以完全禁用 overlay（取消下面的注释）
    // overlay: false,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        ws: true
      }
    }
  }
})





