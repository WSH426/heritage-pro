import { login, getAccountInfo, createAccount } from '@/api/user'

const state = {
  token: localStorage.getItem('token') || '',
  userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null')
}

const mutations = {
  SET_TOKEN: (state, token) => {
    state.token = token
    localStorage.setItem('token', token)
  },
  SET_USER_INFO: (state, info) => {
    state.userInfo = info
    localStorage.setItem('userInfo', JSON.stringify(info))
  }
}

const actions = {
  login({ commit }, userInfo) {
    return new Promise((resolve, reject) => {
      login(userInfo)
        .then(response => {
          console.log('Login response:', response)
          if (response.code === 200 && response.data) {
            const { token, userId, username, roles, type } = response.data
            
            // 保存用户信息
            commit('SET_TOKEN', token)
            commit('SET_USER_INFO', {
              userId,
              username,
              roles: roles || [],
              type
            })
            
            resolve(response)
          } else {
            reject(new Error(response.message || '登录失败'))
          }
        })
        .catch(error => {
          console.error('Login error:', error)
          reject(error)
        })
    })
  },
  
  logout({ commit }) {
    commit('SET_TOKEN', '')
    commit('SET_USER_INFO', null)
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
  }
}

// src/store/user.js
export default {
  namespaced: true,
  state: () => ({
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null')
  }),
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    SET_USER_INFO(state, info) {
      state.userInfo = info
      localStorage.setItem('userInfo', JSON.stringify(info))
    }
  },
  actions: {
    logout({ commit }) {
      commit('SET_TOKEN', '')
      commit('SET_USER_INFO', null)
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }
}
