<template>
  <div class="payments-container">
    <div class="toolbar">
      <el-button type="primary" @click="loadPayments">刷新</el-button>
      <span class="stats">共 {{ payments.length }} 条记录</span>
    </div>

    <el-table :data="payments" v-loading="loading" style="width: 100%">
      <el-table-column prop="orderNo" label="订单号" width="200" />
      <el-table-column label="支付方式" width="100">
        <template #default="{ row }">
          {{ payMethodMap[row.payMethod] }}
        </template>
      </el-table-column>
      <el-table-column prop="amount" label="金额" width="120">
        <template #default="{ row }">
          <span class="amount">{{ row.amount }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column prop="tradeNo" label="交易号" width="200" /> -->
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type">
            {{ statusMap[row.status]?.text }}
          </el-tag>
        </template>
      </el-table-column>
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
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { formatTime } from '@/utils/format'

export default {
  setup() {
    const payments = ref([])
    const loading = ref(false)

    const payMethodMap = {
      0: '余额支付',
      1: '微信支付',
      2: '支付宝'
    }

    const statusMap = {
      0: { text: '待支付', type: 'info' },
      1: { text: '支付中', type: 'warning' },
      2: { text: '已支付', type: 'success' },
      3: { text: '已退款', type: 'danger' }
    }

    const loadPayments = async () => {
      try {
        loading.value = true
        const response = await request({
          url: '/api/payments/all',
          method: 'get',
          headers: {
            'Content-Type': 'application/json'
          }
        })
        
        console.log('原始响应数据:', response)
        
        if (response && response.data) {
          payments.value = Array.isArray(response.data) ? response.data : [response.data]
        } else {
          payments.value = []
        }
        console.log('处理后的支付记录数据:', payments.value)
      } catch (error) {
        console.error('加载支付记录失败:', error)
        ElMessage.error('加载支付记录失败')
      } finally {
        loading.value = false
      }
    }

    onMounted(loadPayments)

    return {
      payments,
      loading,
      loadPayments,
      payMethodMap,
      statusMap,
      formatTime
    }
  }
}
</script>

<style scoped>
.payments-container {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
}

.stats {
  margin-left: 20px;
  color: #666;
}

.amount {
  font-weight: bold;
  color: #409eff;
}
</style> 