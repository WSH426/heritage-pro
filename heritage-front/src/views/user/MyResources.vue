<template>
  <div class="my-resources">
    <div class="page-header">
      <h2>我的资源</h2>
      <el-button type="primary" @click="handleUpload">上传资源</el-button>
    </div>

    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="resource_type" label="类型" />
      <el-table-column prop="audit_status" label="状态">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.audit_status)">
            {{ getStatusText(scope.row.audit_status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="view_count" label="浏览量" />
      <el-table-column prop="download_count" label="下载量" />
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getResources } from '@/api/resource'
import { useStore } from 'vuex'

const store = useStore()
const list = ref([])
const loading = ref(false)

const getStatusText = (status) => {
  const map = { 0: '审核中', 1: '已发布', 2: '已退回' }
  return map[status]
}

const getStatusType = (status) => {
  const map = { 0: 'info', 1: 'success', 2: 'danger' }
  return map[status]
}

const fetchList = async () => {
  loading.value = true
  try {
    // 假设后端支持传 userId 过滤我的资源
    const res = await getResources({ userId: store.state.user.userId })
    const data = res.data || res
    list.value = Array.isArray(data) ? data : (data.records || [])
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleUpload = () => {
  // TODO: 实现上传逻辑
  alert('上传功能开发中')
}

onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.my-resources {
  padding: 20px;
}
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>
