const { defineConfig } = require('@vue/cli-service')
const path = require('path')

function resolve(dir) {
  return path.join(__dirname, dir)
}

module.exports = defineConfig({
  transpileDependencies: true,
  lintOnSave: false,

  devServer: {
    port: 3000,
    host: "localhost",
    open: true,
    proxy: {
      '/api/users': {
        target: 'http://localhost:8086',
        changeOrigin: true,
        pathRewrite: {
          '^/api/users': '/api/users'
        }
      },
      '/api/heritages': {
        target: 'http://localhost:8084',
        changeOrigin: true,
        pathRewrite: {
          '^/api/heritages': '/api/heritages'
        }
      },
      '/api/artists': {
        target: 'http://localhost:8083',
        changeOrigin: true,
        pathRewrite: {
          '^/api/artists': '/api/artists'
        }
      },
      '/api/resources': {
        target: 'http://localhost:8085',
        changeOrigin: true,
        pathRewrite: {
          '^/api/resources': '/api/resources'
        }
      }
    }
  },

  configureWebpack: {
    resolve: {
      alias: {
        '@': resolve('src'),
        '@api': resolve('src/api'),
        '@assets': resolve('src/assets'),
        '@components': resolve('src/components'),
        '@views': resolve('src/views'),
        '@store': resolve('src/store'),
        '@utils': resolve('src/utils')
      }
    }
  }
})
