import request from '@/utils/request'

// 获取账户余额
export function getAccountBalance(userId) {
  return request({
    url: `/api/accounts/${userId}/balance`,
    method: 'get'
  })
}

// 扣除账户余额
export function deductBalance(userId, amount) {
  return request({
    url: `/api/accounts/${userId}/deduct`,
    method: 'post',
    data: { amount }
  })
}

// 充值账户余额
export function rechargeBalance(userId, amount) {
  return request({
    url: `/api/accounts/${userId}/recharge`,
    method: 'post',
    data: { amount }
  })
}

// 获取账户信息
export function getAccountInfo(userId) {
  return request({
    url: `/api/accounts/${userId}`,
    method: 'get'
  })
}

// 创建账户
export function createAccount(data) {
  return request({
    url: '/api/accounts',
    method: 'post',
    data
  })
} 