<template>
  <div class="manage-container">
    <el-table :data="list" v-loading="loading" style="width: 100%">
      <el-table-column prop="resourceId" label="ID" width="80" />
      <el-table-column prop="resourceName" label="标题" />
      <el-table-column prop="resourceType" label="类型">
        <template #default="scope">
          {{ getTypeName(scope.row.resourceType) }}
        </template>
      </el-table-column>
      <el-table-column prop="shareStatus" label="共享状态">
        <template #default="scope">
          <el-tag :type="getShareStatusType(scope.row.shareStatus)">
            {{ getShareStatusText(scope.row.shareStatus) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="deleteStatus" label="删除状态">
        <template #default="scope">
          <el-tag :type="scope.row.deleteStatus === 1 ? 'danger' : 'success'">
            {{ scope.row.deleteStatus === 1 ? '已删除' : '正常' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="300">
        <template #default="scope">
          <div>
            <el-button 
              v-if="scope.row.auditStatus === 0" 
              key="audit-pass"
              size="small" 
              type="success" 
              @click="handleAudit(scope.row, 1)"
            >通过</el-button>
            <el-button 
              v-if="scope.row.auditStatus === 0" 
              key="audit-reject"
              size="small" 
              type="warning" 
              @click="handleAudit(scope.row, 2)"
            >拒绝</el-button>
            <el-button 
              key="share-btn"
              size="small" 
              :type="scope.row.shareStatus === 1 ? 'danger' : 'primary'"
              @click="handleShare(scope.row)"
            >
              {{ scope.row.shareStatus === 1 ? '取消共享' : '共享' }}
            </el-button>
            <el-button 
              key="delete-toggle-btn"
              size="small" 
              :type="scope.row.deleteStatus === 1 ? 'info' : 'danger'" 
              @click="handleDeleteToggle(scope.row)"
            >
              {{ scope.row.deleteStatus === 1 ? '取消删除' : '删除' }}
            </el-button>
          </div>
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
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getResources, auditResource, shareResource, deleteResource } from '@/api/resource'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const total = ref(0)
const loading = ref(false)

const query = reactive({
  page: 1,
  limit: 10
})

const getTypeName = (type) => {
  const map = { 1: '视频', 2: '图片', 3: '音频', 4: '文档' }
  return map[type] || '未知'
}

const getShareStatusText = (status) => {
  const map = { 0: '未共享', 1: '已共享' }
  return map[status]
}

const getShareStatusType = (status) => {
  const map = { 0: 'info', 1: 'success' }
  return map[status]
}

// Fallback functions to prevent template errors during HMR or caching issues
const getAuditStatusType = (status) => getShareStatusType(status)
const getAuditStatusText = (status) => getShareStatusText(status)

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getResources(query)
    const data = res.data || res
    if (Array.isArray(data)) {
        list.value = data.map(item => ({ ...item, deleteStatus: item.deleteStatus || 0 }))
        total.value = data.length
    } else {
        list.value = (data.records || data.list || []).map(item => ({ ...item, deleteStatus: item.deleteStatus || 0 }))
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

const handleAudit = async (row, status) => {
  try {
    await auditResource(row.resourceId, status)
    ElMessage.success('审核操作成功')
    fetchList()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const handleShare = async (row) => {
  const newStatus = row.shareStatus === 1 ? 0 : 1
  try {
    await shareResource(row.resourceId, newStatus)
    ElMessage.success('共享状态更新成功')
    fetchList()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const handleDeleteToggle = (row) => {
  const newStatus = row.deleteStatus === 1 ? 0 : 1
  const actionText = newStatus === 1 ? '删除' : '取消删除'
  const confirmText = newStatus === 1 ? '确认删除该资源吗？(可恢复)' : '确认恢复该资源吗？'

  ElMessageBox.confirm(confirmText, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      // Imitate share status: use toggleDeleteStatus (PUT update) instead of deleteResource (DELETE)
      await toggleDeleteStatus(row.resourceId, newStatus)
      ElMessage.success(`${actionText}成功`)
      // Update local status or fetch list
      row.deleteStatus = newStatus
      // fetchList() // Optional: fetch from server if backend supports persistence
    } catch (error) {
      ElMessage.error(`${actionText}失败`)
    }
  }).catch(() => {})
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
