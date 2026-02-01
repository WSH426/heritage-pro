// 充电站相关接口返回类型
interface StationResponse {
  id: number
  stationName: string
  address: string
  parkingSpace: number
  chargerCount: number
  status: number
  createTime: string
  updateTime: string
}

// 充电桩相关接口返回类型
interface ChargerResponse {
  id: number
  chargerNo: string
  stationId: number
  status: number
  voltage: number
  current: number
  power: number
  temperature: number
  createTime: string
  updateTime: string
}

// 用户相关接口返回类型
interface UserResponse {
  id: number
  username: string
  phone: string
  status: number
  createTime: string
  updateTime: string
}

// 分页响应类型
interface PageResponse<T> {
  records: T[]
  total: number
  size: number
  current: number
} 