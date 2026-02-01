import request from '@/utils/request'

export function getHeritages(params) {
  return request({
    url: '/api/heritages',
    method: 'get',
    params
  })
}

export function getHeritageById(id) {
  return request({
    url: `/api/heritages/${id}`,
    method: 'get'
  })
}

export function createHeritage(data) {
  return request({
    url: '/api/heritages',
    method: 'post',
    data
  })
}

export function updateHeritage(id, data) {
  return request({
    url: `/api/heritages/${id}`,
    method: 'put',
    data
  })
}

export function deleteHeritage(id) {
  return request({
    url: `/api/heritages/${id}`,
    method: 'delete'
  })
}
