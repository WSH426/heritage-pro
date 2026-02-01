<template>
  <div class="manage-container">
    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column prop="userId" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="role_type" label="角色" width="120">
        <template #default="scope">
          <el-tag :type="getRoleTagType(scope.row.role_type)">
            {{ getRoleTagName(scope.row.role_type) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="300">
        <template #default="scope">
          <div style="display: flex; gap: 5px; align-items: center;">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-select 
              v-model="scope.row.role_type" 
              size="small" 
              style="width: 120px" 
              @change="(val) => handleRoleChange(scope.row, val)"
            >
              <el-option label="传承人" :value="0" />
              <el-option label="普通用户" :value="1" />
              <el-option label="管理员" :value="2" />
            </el-select>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      background
      layout="prev, pager, next"
      :total="total"
      :page-size="query.size"
      @current-change="handlePageChange"
      class="pagination"
    />

    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" title="编辑用户信息" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useStore } from 'vuex'
import { getAllUsers, updateUserRoleType, updateUser, deleteUser } from '@/api/user'
import { ElMessage, ElMessageBox } from 'element-plus'

const store = useStore()
const currentUserRole = computed(() => store.state.user.roleType)

const list = ref([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)

const query = reactive({
  page: 1,
  size: 10
})

const form = reactive({
  id: '',
  userId: '',
  username: '',
  phone: '',
  email: ''
})

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getAllUsers(query)
    const data = res.data || res
    if (Array.isArray(data)) {
        list.value = data
        total.value = data.length
    } else {
        list.value = data.records || data.list || []
        total.value = data.total || 0
    }
  } catch (error) {
    console.error(error)
    ElMessage.error('获取用户列表失败')
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page) => {
  query.page = page
  fetchList()
}

const handleEdit = (row) => {
  if (currentUserRole.value !== 2) {
    ElMessage.warning('没有权限修改个人信息')
    return
  }
  Object.assign(form, row)
  if (!form.id && row.userId) {
    form.id = row.userId
  }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  try {
    const id = form.id || form.userId
    await updateUser(id, form)
    ElMessage.success('修改成功')
    dialogVisible.value = false
    fetchList()
  } catch (error) {
    ElMessage.error('修改失败')
  }
}

const handleRoleChange = async (row, newRole) => {
  if (currentUserRole.value !== 2) {
    ElMessage.warning('没有权限改变角色类型')
    fetchList()
    return
  }

  const roleMap = { 0: '传承人', 1: '普通用户', 2: '管理员' }
  const actionText = `设为${roleMap[newRole]}`
  
  // Optimistic update is already handled by v-model
  try {
    const id = row.id || row.userId
    await updateUserRoleType(id, newRole)
    ElMessage.success(`${actionText}成功`)
  } catch (error) {
    ElMessage.error(`${actionText}失败`)
    fetchList() // Revert to original state from server
  }
}

const handleDelete = (row) => {
  if (currentUserRole.value !== 2) {
    ElMessage.warning('没有权限删除用户')
    return
  }

  ElMessageBox.confirm(`确认删除用户 ${row.username} 吗？`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const id = row.id || row.userId
      await deleteUser(id)
      ElMessage.success('删除成功')
      fetchList()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

const getRoleTagName = (role) => {
  const map = { 0: '传承人', 1: '普通用户', 2: '管理员' }
  return map[role] || '未知'
}

const getRoleTagType = (role) => {
  const map = { 0: 'warning', 1: 'info', 2: 'danger' }
  return map[role] || 'info'
}

onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.manage-container {
  padding: 20px;
}
.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
