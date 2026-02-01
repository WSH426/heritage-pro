<template>
  <div class="profile-container">
    <el-card class="profile-card">
      <template #header>
        <div class="card-header">
          <span>个人信息</span>
        </div>
      </template>
      <el-form :model="form" label-width="100px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleUpdate">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useStore } from 'vuex'
import { getUserInfo, updateUserProfile } from '@/api/user'
import { ElMessage } from 'element-plus'

const store = useStore()
const form = reactive({
  id: '',
  username: '',
  phone: '',
  email: ''
})

const fetchInfo = async () => {
  try {
    const userId = store.state.user.userId
    if (!userId) {
      ElMessage.error('无法获取用户ID，请重新登录')
      return
    }
    const res = await getUserInfo(userId)
    const data = res.data || res
    Object.assign(form, data)
  } catch (error) {
    console.error(error)
    ElMessage.error('获取用户信息失败')
  }
}

const handleUpdate = async () => {
  try {
    const userId = store.state.user.userId
    const updateData = {
      userId: userId,
      phone: form.phone,
      email: form.email
    }
    await updateUserProfile(updateData)
    ElMessage.success('个人信息更新成功')
  } catch (error) {
    ElMessage.error('更新失败')
  }
}

onMounted(() => {
  fetchInfo()
})
</script>

<style scoped>
.profile-container {
  padding: 20px;
  display: flex;
  justify-content: center;
}
.profile-card {
  width: 600px;
}
</style>
