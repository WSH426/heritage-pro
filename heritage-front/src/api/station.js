import request from '@/utils/request'

// 获取充电站列表
export function getStations() {
  return request({
    url: '/api/stations',
    method: 'get'
  })
}

// 获取充电站数量
export function getStationCount() {
  return request({
    url: '/api/stations/count',
    method: 'get'
  })
}

// 添加充电站
export function addStation(data) {
  return request({
    url: '/api/stations',
    method: 'post',
    data
  })
}

// 更新充电站
export function updateStation(id, data) {
  return request({
    url: `/api/stations/${id}`,
    method: 'put',
    data
  })
}

// 删除充电站
export function deleteStation(id) {
  return request({
    url: `/api/stations/${id}`,
    method: 'delete'
  })
}

// 更新充电站状态
export function updateStationStatus(id, status) {
  return request({
    url: `/api/stations/${id}/status`,
    method: 'put',
    params: { status }
  })
}
