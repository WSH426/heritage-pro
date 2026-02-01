import axios from 'axios'
import { ElMessage } from 'element-plus'

const service = axios.create({
  baseURL: '/api',
  timeout: 5000
})

service.interceptors.response.use(
  response => {
    const res = response.data
    // 处理直接返回数组的情况
    if (Array.isArray(res)) {
      return res
    }
    if (res.code === 200) {
      return res.data
    } else {
      ElMessage.error(res.msg || '请求失败')
      return Promise.reject(res)
    }
  },
  error => {
    console.error('请求错误:', error)
    ElMessage.error(error.message || '服务器错误')
    return Promise.reject(error)
  }
)

export default service
