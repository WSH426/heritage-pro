<template>
  <div class="manage-container">
    <div class="table-actions">
      <el-button type="primary" @click="handleAdd">新增传承人</el-button>
    </div>

    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column prop="artistId" label="ID" width="80" />
      <el-table-column prop="artistName" label="姓名" />
      <el-table-column prop="certificateNo" label="证书编号" />
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      background
      layout="prev, pager, next"
      :total="total"
      :page-size="query.limit"
      @current-change="handlePageChange"
      class="pagination"
    />

    <el-dialog v-model="dialogVisible" :title="dialogType === 'add' ? '新增传承人' : '编辑传承人'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="关联用户" required>
          <el-select v-model="form.userId" placeholder="请选择关联用户" filterable style="width: 100%">
            <el-option
              v-for="user in userList"
              :key="user.userId || user.id"
              :label="user.username"
              :value="user.userId || user.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.artistName" />
        </el-form-item>
        <el-form-item label="关联非遗ID">
          <el-input v-model="form.heritageId" />
        </el-form-item>
        <el-form-item label="证书编号">
          <el-input v-model="form.certificateNo" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input type="textarea" v-model="form.introduction" />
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
import { ref, reactive, onMounted } from 'vue'
import { getArtists, createArtist, updateArtist, deleteArtist } from '@/api/artist'
import { getAllUsers } from '@/api/user'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const userList = ref([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const dialogType = ref('add')

const query = reactive({
  page: 1,
  limit: 10
})

const form = reactive({
  artistId: null,
  userId: '',
  artistName: '',
  heritageId: '',
  certificateNo: '',
  introduction: ''
})

const fetchUsers = async () => {
  try {
    const res = await getAllUsers({ size: 1000 }) // Fetch all users for selection
    const data = res.data || res
    if (Array.isArray(data)) {
      userList.value = data
    } else {
      userList.value = data.records || data.list || []
    }
  } catch (error) {
    console.error('Fetch users failed', error)
  }
}

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getArtists(query)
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
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page) => {
  query.page = page
  fetchList()
}

const handleAdd = () => {
  dialogType.value = 'add'
  Object.keys(form).forEach(key => form[key] = '')
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogType.value = 'edit'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确认删除该传承人?', '提示', {
    type: 'warning'
  }).then(async () => {
    await deleteArtist(row.artistId)
    ElMessage.success('删除成功')
    fetchList()
  })
}

const handleSubmit = async () => {
  try {
    if (dialogType.value === 'add') {
      const { artistId, ...data } = form
      await createArtist(data)
    } else {
      await updateArtist(form.artistId, form)
    }
    ElMessage.success(dialogType.value === 'add' ? '添加成功' : '修改成功')
    dialogVisible.value = false
    fetchList()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  fetchList()
  fetchUsers()
})
</script>

<style scoped>
.manage-container {
  padding: 20px;
}
.table-actions {
  margin-bottom: 20px;
}
.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
