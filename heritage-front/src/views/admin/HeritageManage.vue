<template>
  <div class="manage-container">
    <div class="table-actions">
      <el-button type="primary" @click="handleAdd">新增非遗项目</el-button>
    </div>

    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column prop="heritageId" label="ID" width="80" />
      <el-table-column prop="heritageName" label="名称" />
      <el-table-column prop="heritageType" label="类型" />
      <el-table-column prop="province" label="省份" />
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

    <el-dialog v-model="dialogVisible" :title="dialogType === 'add' ? '新增非遗' : '编辑非遗'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="名称">
          <el-input v-model="form.heritageName" />
        </el-form-item>
        <el-form-item label="类型">
          <el-input v-model="form.heritageType" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input type="textarea" v-model="form.description" />
        </el-form-item>
        <el-form-item label="省份">
          <el-input v-model="form.province" />
        </el-form-item>
        <el-form-item label="城市">
          <el-input v-model="form.city" />
        </el-form-item>
        <el-form-item label="区县">
          <el-input v-model="form.district" />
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
import { getHeritages, createHeritage, updateHeritage, deleteHeritage } from '@/api/heritage'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const dialogType = ref('add')

const query = reactive({
  page: 1,
  limit: 10
})

const form = reactive({
  heritageId: null,
  heritageName: '',
  heritageType: '',
  description: '',
  province: '',
  city: '',
  district: ''
})

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getHeritages(query)
    // 假设返回结构 { data: [...], total: 100 } 或根据实际接口调整
    // 适配通用结构
    const data = res.data || res
    if (Array.isArray(data)) {
        list.value = data
        total.value = data.length // 如果后端没分页，暂时这样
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
  ElMessageBox.confirm('确认删除该非遗项目?', '提示', {
    type: 'warning'
  }).then(async () => {
    await deleteHeritage(row.heritageId)
    ElMessage.success('删除成功')
    fetchList()
  })
}

const handleSubmit = async () => {
  try {
    if (dialogType.value === 'add') {
      // 提交前过滤掉 heritageId
      const { heritageId, ...data } = form
      await createHeritage(data)
    } else {
      await updateHeritage(form.heritageId, form)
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
