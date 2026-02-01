import { createStore } from 'vuex'
import user from './modules/user'  // 导入 user 模块

export default createStore({
  modules: {
    user  // 注册 user 模块
  },
  state: {
    token: '',
    userInfo: null
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
    },
    SET_USER_INFO(state, userInfo) {
      state.userInfo = userInfo
    },
    RESET_STATE(state) {
      state.token = ''
      state.userInfo = null
    }
  },
  getters: {
    isAuthenticated: state => !!state.token,
    userRoles: state => state.userInfo?.roles || []
  }
}) 