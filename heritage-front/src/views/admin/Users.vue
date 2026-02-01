<template>
  <div class="users-container">
    <div class="toolbar">
      <el-button type="primary" @click="loadUsers">刷新</el-button>
      <span class="stats">共 {{ users.length }} 个用户</span>
    </div>

    <el-table :data="users" v-loading="loading" style="width: 100%">
      <el-table-column prop="username" label="用户名" width="120" />
      <el-table-column prop="realName" label="真实姓名" width="120" />
      <el-table-column prop="phone" label="手机号" width="120" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column label="用户类型" width="120">
        <template #default="{ row }">
          <el-tag :type="row.type === 1 ? 'info' : 'success'">
            {{ row.type === 1 ? '普通用户' : '管理员' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="注册时间" width="180">
        <template #default="{ row }">
          {{ formatTime(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button
            v-if="row.type === 1"
            type="primary"
            size="small"
            @click="handleSetUserType(row.id, 2)"
          >
            设为管理员
          </el-button>
          <el-button
            v-else
            type="info"
            size="small"
            @click="handleSetUserType(row.id, 1)"
          >
            设为普通用户
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import dayjs from 'dayjs'

export default {
  name: 'UserManagement',
  setup() {
    const users = ref([])
    const loading = ref(false)

    const loadUsers = async () => {
      try {
        loading.value = true
        const response = await request({
          url: '/api/users/list',
          method: 'get'
        })

        if (response.code === 200) {
          users.value = response.data
        } else {
          throw new Error(response.message || '获取用户列表失败')
        }
      } catch (error) {
        console.error('获取用户列表失败:', error)
        ElMessage.error(error.message || '获取用户列表失败')
      } finally {
        loading.value = false
      }
    }

    const handleSetUserType = async (id, type) => {
      try {
        const response = await request({
          url: `/api/users/${id}/type`,
          method: 'put',
          params: { type }
        })

        if (response.code === 200) {
          ElMessage.success(`设置用户类型${type === 1 ? '普通用户' : '管理员'}成功`)
          await loadUsers()
        } else {
          throw new Error(response.message || '设置用户类型失败')
        }
      } catch (error) {
        console.error('设置用户类型失败:', error)
        ElMessage.error(error.message || '设置用户类型失败')
      }
    }

    const formatTime = (time) => {
      return time ? dayjs(time).format('YYYY-MM-DD HH:mm:ss') : '-'
    }

    onMounted(() => {
      loadUsers()
    })

    return {
      users,
      loading,
      loadUsers,
      handleSetUserType,
      formatTime
    }
  }
}
</script>

<style scoped>
.users-container {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

.stats {
  margin-left: 20px;
  color: #666;
}

.el-tag {
  margin-right: 8px;
}
</style> 