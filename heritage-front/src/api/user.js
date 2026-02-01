import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/api/users/login',
    method: 'post',
    data
  })
}

export function register(data) {
  return request({
    url: '/api/users/register',
    method: 'post',
    data
  })
}

export function getUserInfo(userId) {
  return request({
    url: `/api/users/userId/${userId}`,
    method: 'get'
  })
}

export function getAllUsers(params) {
  return request({
    url: '/api/users/list',
    method: 'get',
    params
  })
}

export function deleteUser(id) {
  return request({
    url: `/api/users/${id}`,
    method: 'delete'
  })
}

export function updateUser(id, data) {
  return request({
    url: `/api/users/${id}`,
    method: 'put',
    data
  })
}

export function updateUserRoleType(id, roleType) {
  return request({
    url: `/api/users/${id}/role-type`,
    method: 'put',
    params: { roleType }
  })
}
