<template>
  <div class="station-management">
    <!-- 统计和操作区域 -->
    <div class="header-section">
      <div class="stats">
        <el-statistic title="充电站总数" :value="stations.length" />
      </div>
      <el-button type="primary" @click="showAddDialog">新增充电站</el-button>
    </div>

    <!-- 充电站表格 -->
    <el-table :data="stations" style="width: 100%" v-loading="loading">
      <el-table-column prop="stationName" label="站点名称" width="180" />
      <el-table-column prop="address" label="详细地址" />
      <el-table-column prop="telephone" label="联系电话" width="120" />
      <el-table-column prop="parkingCount" label="停车位" width="100" />
      <el-table-column label="充电桩数量" width="200">
        <template #default="{ row }">
          <span>快充: {{ row.fastCount }}</span> /
          <span>慢充: {{ row.slowCount }}</span>
        </template>
      </el-table-column>
      <el-table-column label="运营状态" width="120">
        <template #default="{ row }">
          <el-switch v-model="row.status" :active-value="1" :inactive-value="0"
            @change="handleStatusChange(row.id, $event)" />
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加/编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="isEditMode ? '编辑充电站' : '新增充电站'">
      <el-form :model="currentStation" label-width="120px">
        <el-form-item label="站点名称" required>
          <el-input v-model="currentStation.stationName" />
        </el-form-item>
        <el-form-item label="详细地址" required>
          <el-input v-model="currentStation.address" />
        </el-form-item>
        <el-form-item label="联系电话" required>
          <el-input v-model="currentStation.telephone" />
        </el-form-item>
        <el-form-item label="停车位数量" required>
          <el-input-number v-model="currentStation.parkingCount" :min="0" />
        </el-form-item>
        <el-form-item label="快充数量" required>
          <el-input-number v-model="currentStation.fastCount" :min="0" />
        </el-form-item>
        <el-form-item label="慢充数量" required>
          <el-input-number v-model="currentStation.slowCount" :min="0" />
        </el-form-item>
        <!-- <el-form-item label="纬度" required>
          <el-input-number v-model="currentStation.latitude" :precision="6" />
        </el-form-item>
        <el-form-item label="经度" required>
          <el-input-number v-model="currentStation.longitude" :precision="6" />
        </el-form-item> -->

        <el-form-item label="营业时间">
          <el-input v-model="currentStation.businessHours" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input type="textarea" v-model="currentStation.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

// 数据状态
const stations = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const isEditMode = ref(false)
const currentStation = ref({
  // id: null,
  stationName: '',
  address: '',
  telephone: '',
  parkingCount: 0,
  fastCount: 0,
  slowCount: 0,
  businessHours: '24小时',
  remark: ''
})

// 初始化加载数据
onMounted(() => {
  loadData()
})

// 加载充电站列表
const loadData = async () => {
  try {
    loading.value = true
    const response = await axios.get('/api/stations')
    stations.value = response.data
  } catch (error) {
    ElMessage.error('获取充电站列表失败')
    console.error('API Error:', error)
  } finally {
    loading.value = false
  }
}

// 显示添加对话框
const showAddDialog = () => {
  isEditMode.value = false
  currentStation.value = {
    // id: null,
    stationName: '',
    address: '',
    telephone: '',
    parkingCount: 0,
    fastCount: 0,
    slowCount: 0,
    businessHours: '24小时',
    remark: '',
    latitude: null,
    longitude: null,
    status: 1
  }
  dialogVisible.value = true
}

// 处理编辑操作
const handleEdit = (station) => {
  isEditMode.value = true
  currentStation.value = { ...station }
  dialogVisible.value = true
}

// 提交表单
const submitForm = async () => {
  try {
    // 修改submitForm中的url逻辑
    const url = isEditMode.value ? `/api/stations/${currentStation.value.id}` : '/api/stations'

    const method = isEditMode.value ? 'put' : 'post'

    await axios[method](url, currentStation.value)
    ElMessage.success(`${isEditMode.value ? '编辑' : '新增'}成功`)
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error('操作失败')
    console.error('API Error:', error)
  }
}

// 处理状态变更
const handleStatusChange = async (id, status) => {
  try {
    await axios.put(`/api/stations/${id}/status`, null, {
      params: { status }
    })
    ElMessage.success('状态更新成功')
    loadData()
  } catch (error) {
    ElMessage.error('状态更新失败')
    console.error('API Error:', error)
  }
}

// 处理删除操作
const handleDelete = (id) => {
  ElMessageBox.confirm('确认删除该充电站吗？', '警告', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await axios.delete(`/api/stations/${id}`)
      ElMessage.success('删除成功')
      loadData()
    } catch (error) {
      ElMessage.error('删除失败')
      console.error('API Error:', error)
    }
  }).catch(() => { })
}
</script>

<style scoped>
.header-section {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.stats {
  display: flex;
  gap: 20px;
}
</style>
