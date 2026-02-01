import request from '@/utils/request'

// 获取所有充电桩列表
export function getAllChargers() {
  return request({
    url: '/api/chargers/list',
    method: 'get'
  })
}

// 获取某个充电站的充电桩列表
export function getStationChargers(stationId) {
  return request({
    url: `/api/chargers/station/${stationId}`,
    method: 'get'
  })
}

// 根据充电桩ID获取充电桩详情
export function getChargerById(id) {
  return request({
    url: `/api/chargers/${id}`,
    method: 'get'
  })
}

// 开始充电
export function startCharging(id) {
  return request({
    url: `/api/chargers/${id}/start`,
    method: 'post'
  })
}

// 停止充电
export function stopCharging(id) {
  return request({
    url: `/api/chargers/${id}/stop`,
    method: 'post'
  })
}

// 获取充电桩状态
export function getChargerStatus(id) {
  return request({
    url: `/api/chargers/${id}/status`,
    method: 'get'
  })
}

// 添加新的充电桩
export function addCharger(charger) {
  return request({
    url: '/api/chargers',
    method: 'post',
    data: charger
  })
}

// 更新充电桩信息
export function updateCharger(chargerNo, payload) {
  return request({
    url: `/api/chargers/${encodeURIComponent(chargerNo)}`, // 将chargerNo放入路径
    method: 'put',
    data: payload
  })
}

// 更新充电桩的状态
export function updateChargerStatus(id, status) {
  return request({
    url: `/api/chargers/${id}/status`,
    method: 'put',
    params: { status: status }
  })
}

// 根据充电桩ID删除充电桩
export function deleteCharger(id) {
  return request({
    url: `/api/chargers/${id}`,
    method: 'delete'
  })
}

// 获取充电桩总数
export function getChargerCount() {
  return request({
    url: '/api/chargers/count',
    method: 'get'
  })
}
