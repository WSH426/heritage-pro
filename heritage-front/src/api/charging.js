import request from '@/utils/request'

// 获取充电站列表
export function getStations() {
  return request({
    url: '/api/stations',
    method: 'get'
  }).then(res => {
    // 确保返回数据格式统一
    return {
      code: 200,
      data: Array.isArray(res) ? res : (res.data || [])
    }
  })
}

// 获取充电站的充电桩列表 - 修改函数名以匹配调用
export function getStationChargers(stationId) {
  return request({
    url: `/api/chargers/station/${stationId}`,
    method: 'get'
  }).then(res => {
    return {
      code: 200,
      data: Array.isArray(res) ? res : (res.data || [])
    }
  })
}

// 获取当前充电状态
export function getCurrentCharger(chargerId, status) {
  return request({
    url: `/api/chargers/${chargerId}/${status}`,
    method: 'get'
  })
}

// 创建充电订单
export function createChargingOrder(data) {
  return request({
    url: '/api/orders',
    method: 'post',
    data: {
      accountId: data.accountId,
      stationId: data.stationId,
      chargerId: data.chargerId,
      chargerNo: data.chargerNo,
      chargingFee: data.chargingFee,
      serviceFee: data.serviceFee,
      userId: data.userId
    }
  })
}

// 更新充电桩状态
export function updateChargerStatus(chargerNo, status) {
  return request({
    url: `/chargers/${chargerNo}/status`,
    method: 'put',
    params: { status }
  })
}

// 结束充电
export function stopCharging(orderNo) {
  return request({
    url: `/api/orders/${orderNo}/stop`,
    method: 'put'
  })
}

// 支付订单
export function payOrder(orderId) {
  return request({
    url: `/orders/${orderId}/pay`,
    method: 'post'
  })
}

// 获取用户当前充电状态
export function getUserCurrentCharging(userId) {
  return request({
    url: `/orders/current/${userId}`,
    method: 'get'
  })
}

// 获取订单数量
export function getOrderCount() {
  return request({
    url: '/api/orders/count',
    method: 'get'
  }).then(res => {
    return {
      code: 200,
      data: res || { count: 0 }
    }
  })
}

// 添加充电桩
export function addCharger(data) {
  return request({
    url: '/api/chargers',
    method: 'post',
    data: {
      stationId: data.stationId,
      chargerNo: data.chargerNo,
      type: data.type,
      power: data.power,
      voltage: data.voltage,
      current: data.current,
      chargingFee: data.chargingFee,
      serviceFee: data.serviceFee,
      status: data.status,
      remark: data.remark,
      temperature: data.temperature
    }
  })
}

// 更新充电桩
export function updateCharger(chargerNo, data) {
  return request({
    url: `/api/chargers/${chargerNo}`,
    method: 'put',
    data: {
      stationId: data.stationId,
      type: data.type,
      power: data.power,
      voltage: data.voltage,
      current: data.current,
      chargingFee: data.chargingFee,
      serviceFee: data.serviceFee,
      status: data.status,
      remark: data.remark,
      temperature: data.temperature
    }
  }).then(res => {
    if (res && res.code === 200) {
      return res
    }
    // 如果后端返回成功但没有标准格式，也认为是成功的
    return {
      code: 200,
      data: res
    }
  }).catch(error => {
    // 检查是否是网络错误
    if (error.response) {
      console.error('更新充电桩失败，服务器响应:', error.response)
    } else if (error.request) {
      console.error('更新充电桩失败，未收到响应:', error.request)
    } else {
      console.error('更新充电桩失败:', error.message)
    }
    throw error
  })
} 