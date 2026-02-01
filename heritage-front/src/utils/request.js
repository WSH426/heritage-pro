// import axios from 'axios'
// import { ElMessage } from 'element-plus'

// // 创建axios实例
// const service = axios.create({
//   timeout: 10000,
//   headers: {
//     'Content-Type': 'application/json;charset=UTF-8'
//   }
// })

// // 请求拦截器
// service.interceptors.request.use(
//   config => {
//     const token = localStorage.getItem('token')
//     if (token) {
//       config.headers.Authorization = token
//     }
//     return config
//   },
//   error => {
//     console.error('Request error:', error)
//     return Promise.reject(error)
//   }
// )

// // 响应拦截器
// service.interceptors.response.use(
//   response => {
//     return response.data  // 直接返回数据，不做额外处理
//   },
//   error => {
//     console.error('Response error:', error)
//     ElMessage.error(error.message || '网络错误')
//     return Promise.reject(error)
//   }
// )

// export default service 
// request.js
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { getToken } from '@/utils/auth'

const service = axios.create({
  baseURL: '',  // 保持为空，使用代理配置
  timeout: 10000,
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    const token = getToken()
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    console.log('发送请求:', {
      url: config.url,
      method: config.method,
      headers: config.headers,
      data: config.data
    })
    return config
  },
  error => {
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    console.log('收到响应:', response)
    
    // 如果响应状态码为 200，但数据为空，返回成功状态
    if (response.status === 200 && !response.data) {
      return {
        code: 200,
        data: null,
        message: '操作成功'
      }
    }

    const res = response.data
    
    // 处理支付记录响应
    if (response.config.url.includes('/api/payments/all')) {
      return {
        code: 200,
        data: res
      }
    }
    
    // 处理账户相关响应
    if (response.config.url.includes('/api/accounts/')) {
      if (response.config.url.match(/\/api\/accounts\/[\w-]+$/)) {
        return {
          code: 200,
          data: Array.isArray(res) ? res[0] : res
        }
      }
      if (response.config.url.includes('/flows')) {
        return {
          code: 200,
          data: Array.isArray(res) ? res : [res]
        }
      }
    }
    
    // 如果响应已经是标准格式，直接返回
    if (res && res.code === 200) {
      return res
    }
    
    // 处理数组响应
    if (Array.isArray(res)) {
      return {
        code: 200,
        data: res
      }
    }
    
    // 处理普通对象响应
    if (typeof res === 'object' && res !== null) {
      return {
        code: 200,
        data: res
      }
    }
    
    // 其他情况返回成功状态
    return {
      code: 200,
      data: res,
      message: '操作成功'
    }
  },
  error => {
    console.error('响应错误:', error)
    ElMessage.error(error?.response?.data?.message || error.message || '请求失败')
    return Promise.reject(error)
  }
)

export default service
