<template>
  <div class="flows-container">
    <div class="toolbar">
      <el-button type="primary" @click="loadFlows">刷新</el-button>
      <span class="stats">共 {{ flows.length }} 条记录</span>
    </div>

    <el-table :data="flows" v-loading="loading" style="width: 100%">
      <el-table-column prop="flowNo" label="流水号" width="220" />
      <el-table-column label="类型" width="100">
        <template #default="{ row }">
          <el-tag :type="row.type === 1 ? 'success' : 'warning'">
            {{ row.type === 1 ? '充值' : '消费' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="amount" label="金额" width="120">
        <template #default="{ row }">
          <span :class="row.type === 1 ? 'income' : 'expense'">
            {{ row.type === 1 ? '+' : '-' }}{{ row.amount }}
          </span>
        </template>
      </el-table-column>
      <el-table-column prop="beforeBalance" label="变动前余额" width="120" />
      <el-table-column prop="afterBalance" label="变动后余额" width="120" />
      <el-table-column prop="remark" label="备注" />
      <el-table-column prop="createTime" label="创建时间" width="180">
        <template #default="{ row }">
          {{ formatTime(row.createTime) }}
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { formatTime } from '@/utils/format'

export default {
  setup() {
    const store = useStore()
    const flows = ref([])
    const loading = ref(false)

    const loadFlows = async () => {
      try {
        loading.value = true
        const accountInfo = store.state.user.accountInfo
        
        if (!accountInfo || !accountInfo.accountId) {
          console.error('当前账户信息:', accountInfo)
          ElMessage.error('未找到账户信息，请重新登录')
          return
        }
        
        console.log('正在获取账户流水，accountId:', accountInfo.accountId)
        
        const response = await request({
          url: `/api/accounts/${accountInfo.accountId}/flows`,
          method: 'get'
        })
        
        // 确保正确处理响应数据
        if (response && response.data) {
          flows.value = Array.isArray(response.data) ? response.data : [response.data]
        } else {
          flows.value = []
        }
        console.log('账户流水数据:', flows.value)
      } catch (error) {
        console.error('加载账户流水失败:', error)
        ElMessage.error('加载账户流水失败')
      } finally {
        loading.value = false
      }
    }

    onMounted(loadFlows)

    return {
      flows,
      loading,
      loadFlows,
      formatTime
    }
  }
}
</script>

<style scoped>
.flows-container {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
}

.stats {
  margin-left: 20px;
  color: #666;
}

.income {
  color: #67c23a;
  font-weight: bold;
}

.expense {
  color: #f56c6c;
  font-weight: bold;
}
</style> 