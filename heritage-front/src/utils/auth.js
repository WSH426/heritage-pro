const TokenKey = 'Admin-Token'

export function getToken() {
  return localStorage.getItem(TokenKey)
}

export function setToken(token) {
  return localStorage.setItem(TokenKey, token)
}

export function removeToken() {
  return localStorage.removeItem(TokenKey)
}

const UserIdKey = 'User-Id'

export function getUserId() {
  return localStorage.getItem(UserIdKey)
}

export function setUserId(id) {
  return localStorage.setItem(UserIdKey, id)
}

export function removeUserId() {
  return localStorage.removeItem(UserIdKey)
} 