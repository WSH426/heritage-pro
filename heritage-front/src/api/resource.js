import request from '@/utils/request'

export function getResources(params) {
  return request({
    url: '/api/resources',
    method: 'get',
    params
  })
}

export function viewResource(id) {
  return request({
    url: `/api/resources/${id}/view`,
    method: 'post'
  })
}

export function downloadResource(id) {
  return request({
    url: `/api/resources/${id}/download`,
    method: 'post'
  })
}

export function createResource(data) {
  return request({
    url: '/api/resources',
    method: 'post',
    data
  })
}

export function updateResource(id, data) {
  return request({
    url: `/api/resources/${id}`,
    method: 'put',
    data
  })
}

export function deleteResource(id) {
  return request({
    url: `/api/resources/${id}`,
    method: 'delete'
  })
}

export function auditResource(id, status) {
  return request({
    url: `/api/resources/${id}`,
    method: 'put',
    data: { auditStatus: status }
  })
}

export function shareResource(id, status) {
  return request({
    url: `/api/resources/${id}`,
    method: 'put',
    data: { shareStatus: status }
  })
}

export function toggleDeleteStatus(id, status) {
  return request({
    url: `/api/resources/${id}`,
    method: 'put',
    data: { deleteStatus: status }
  })
}
