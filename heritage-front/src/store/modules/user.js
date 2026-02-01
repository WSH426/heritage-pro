import { login, getUserInfo } from '@/api/user'
import { getToken, setToken, removeToken, setUserId, removeUserId, getUserId } from '@/utils/auth'

const state = {
  token: getToken(),
  name: '',
  roles: [], // 'admin' or 'user'
  userId: getUserId(),
  roleType: 0 // 0: user, 1: admin
}

const mutations = {
  SET_TOKEN: (state, token) => {
    state.token = token
  },
  SET_NAME: (state, name) => {
    state.name = name
  },
  SET_ROLES: (state, roles) => {
    state.roles = roles
  },
  SET_USERID: (state, userId) => {
    state.userId = userId
  },
  SET_ROLE_TYPE: (state, roleType) => {
    state.roleType = roleType
  },
  RESET_STATE: (state) => {
    state.token = ''
    state.name = ''
    state.roles = []
    state.userId = ''
    state.roleType = 0
  }
}

const actions = {
  // 登录
  login({ commit }, userInfo) {
    const { username, password } = userInfo
    return new Promise((resolve, reject) => {
      login({ username: username.trim(), password: password }).then(response => {
        const { data } = response
        // 假设登录接口返回 token 和 userId
        commit('SET_TOKEN', data.token)
        setToken(data.token)
        
        // 保存 userId
        const uid = data.userId || data.id // 兼容 userId 或 id
        if (uid) {
          commit('SET_USERID', uid)
          setUserId(uid)
        }
        
        resolve()
      }).catch(error => {
        reject(error)
      })
    })
  },

  // 获取用户信息
  getInfo({ commit, state }) {
    return new Promise((resolve, reject) => {
      // 使用 state.userId 获取信息
      const uid = state.userId
      if (!uid) {
        reject('No user ID found, please Login again.')
        return
      }
      
      getUserInfo(uid).then(response => {
        const { data } = response
        
        if (!data) {
          reject('Verification failed, please Login again.')
        }

        // 兼容字段: roleType (API) vs role_type (Req), id vs userId
        const username = data.username
        const roleType = data.roleType !== undefined ? data.roleType : data.role_type
        const id = data.userId || data.id
        
        // 严格按照要求：role_type === 2 为管理员
        const isAdmin = roleType === 2
        const roles = isAdmin ? ['admin'] : ['user']

        commit('SET_ROLES', roles)
        commit('SET_NAME', username)
        commit('SET_USERID', id)
        commit('SET_ROLE_TYPE', roleType)
        
        resolve({ roles })
      }).catch(error => {
        reject(error)
      })
    })
  },

  // 退出
  logout({ commit, state }) {
    return new Promise((resolve, reject) => {
      removeToken()
      removeUserId()
      commit('RESET_STATE')
      resolve()
    })
  },

  // 重置 Token
  resetToken({ commit }) {
    return new Promise(resolve => {
      removeToken()
      removeUserId()
      commit('RESET_STATE')
      resolve()
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
