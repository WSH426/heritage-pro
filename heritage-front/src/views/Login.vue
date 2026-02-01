<template>
  <div class="login-container">
    <el-card class="login-card">
      <div class="login-header">
        <h2>非遗数字化管理平台</h2>
      </div>
      <el-form :model="loginForm" :rules="rules" ref="loginFormRef" label-width="0">
        <el-form-item prop="username">
          <el-input v-model="loginForm.username" placeholder="用户名" prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="密码" prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin">
            登录
          </el-button>
        </el-form-item>
        <div class="login-footer">
          <router-link to="/register">没有账号？立即注册</router-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useStore } from 'vuex'
import { User, Lock } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()
const store = useStore()

const loginFormRef = ref(null)
const loading = ref(false)

const loginForm = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const handleLogin = () => {
  loginFormRef.value.validate(valid => {
    if (valid) {
      loading.value = true
      store.dispatch('user/login', loginForm)
        .then(() => {
          store.dispatch('user/getInfo').then(({ roles }) => {
            ElMessage.success('登录成功')
            if (roles.includes('admin')) {
              router.push('/admin/heritages')
            } else {
              router.push('/user/dashboard')
            }
          })
        })
        .catch(error => {
          console.error(error)
          ElMessage.error(error.message || '登录失败')
        })
        .finally(() => {
          loading.value = false
        })
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f9f6f0;
  background-image: linear-gradient(135deg, #C3272B 0%, #f9f6f0 100%);
}

.login-card {
  width: 400px;
  padding: 20px;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
  color: #C3272B;
}

.login-btn {
  width: 100%;
  background-color: #C3272B;
  border-color: #C3272B;
}

.login-btn:hover {
  background-color: #a81f23;
  border-color: #a81f23;
}

.login-footer {
  text-align: center;
}

.login-footer a {
  color: #666;
  text-decoration: none;
  font-size: 14px;
}

.login-footer a:hover {
  color: #C3272B;
}
</style>
