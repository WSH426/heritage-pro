<template>
  <div class="order-management">
    <div class="toolbar">
      <el-button type="primary" @click="loadOrders">刷新</el-button>
      <span class="stats">共 {{ orders.length }} 条记录</span>
    </div>

    <el-table 
      :data="orders" 
      v-loading="loading"
      style="width: 100%"
    >
      <el-table-column prop="orderNo" label="订单号" width="180" />
      <el-table-column prop="chargerNo" label="充电桩编号" width="120" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type">
            {{ statusMap[row.status]?.text }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="费用信息" width="200">
        <template #default="{ row }">
          <div>充电费：{{ row.chargingFee || 0 }}元</div>
          <div>服务费：{{ row.serviceFee || 0 }}元</div>
          <div>总费用：{{ row.totalFee || 0 }}元</div>
        </template>
      </el-table-column>
      <el-table-column label="时间信息">
        <template #default="{ row }">
          <div>创建：{{ formatTime(row.createTime) }}</div>
          <div>开始：{{ formatTime(row.startTime) }}</div>
          <div>结束：{{ formatTime(row.endTime) }}</div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button 
            v-if="row.status === 0"
            type="primary" 
            size="small" 
            @click="handleStart(row)"
          >
            开始充电
          </el-button>
          <el-button 
            v-if="row.status === 0"
            type="danger" 
            size="small" 
            @click="handleCancel(row)"
          >
            取消订单
          </el-button>
          <el-button 
            v-if="row.status === 1"
            type="danger" 
            size="small" 
            @click="handleStop(row)"
          >
            停止充电
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 支付对话框 -->
    <el-dialog v-model="payDialogVisible" title="订单支付" width="400px">
      <div class="pay-info">
        <p>订单金额：{{ currentOrder?.amount }}元</p>
        <p>账户余额：{{ accountBalance }}元</p>
      </div>
      <template #footer>
        <el-button @click="payDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmPay">确认支付</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'
import { formatTime } from '@/utils/format'
import request from '@/utils/request'
import { getAccountBalance, stopCharging } from '@/api/charging'

export default {
  name: 'ChargingOrders',
  setup() {
    const store = useStore()
    const router = useRouter()
    const loading = ref(false)
    const orders = ref([])
    const payDialogVisible = ref(false)
    const currentOrder = ref(null)
    const accountBalance = ref(0)

    const statusMap = {
      0: { text: '待充电', type: 'info' },
      1: { text: '充电中', type: 'primary' },
      2: { text: '待支付', type: 'warning' },
      3: { text: '已完成', type: 'success' },
      4: { text: '已取消', type: 'danger' }
    }

    const loadOrders = async () => {
      try {
        loading.value = true
        const userId = store.state.user.userId
        
        if (!userId) {
          ElMessage.error('用户未登录')
          router.push('/login')
          return
        }

        const response = await request({
          url: `/api/orders/id/${userId}`,
          method: 'get',
          params: { 
            isDelete: 0 
          }
        })
        
        // 确保返回数据是数组格式
        if (Array.isArray(response)) {
          orders.value = response
        } else if (response && Array.isArray(response.data)) {
          orders.value = response.data
        } else {
          orders.value = []
        }
        
      } catch (error) {
        console.error('加载订单失败:', error)
        ElMessage.error('加载订单失败')
        orders.value = []
      } finally {
        loading.value = false
      }
    }

    const loadBalance = async () => {
      try {
        const response = await request({
          url: `/api/accounts/${store.state.user.userId}`,
          method: 'get'
        })
        
        console.log('加载余额响应:', response)
        
        if (response.data) {
          // 确保余额是数值类型
          accountBalance.value = typeof response.data.balance === 'number'
            ? response.data.balance
            : parseFloat(response.data.balance) || 0
          console.log('更新后的账户余额(数字):', accountBalance.value, '类型:', typeof accountBalance.value)
        } else {
          throw new Error('获取账户余额失败')
        }
      } catch (error) {
        console.error('获取账户余额失败:', error)
        ElMessage.error('获取账户余额失败')
        accountBalance.value = 0
      }
    }

    const handleStart = async (order) => {
      try {
        const response = await request({
          url: `/api/orders/${order.orderNo}/start`,
          method: 'put'
        })
        
        // 检查响应是否包含成功消息
        if (typeof response === 'string' && response.includes('成功')) {
          ElMessage.success('开始充电成功')
          await loadOrders() // 重新加载订单列表
          return
        }
        
        if (response?.message?.includes('成功')) {
          ElMessage.success('开始充电成功')
          await loadOrders() // 重新加载订单列表
          return
        }
        
        throw new Error('开始充电失败')
      } catch (error) {
        // 如果错误消息中包含"成功"，说明实际上是成功的
        if (error.message?.includes('成功')) {
          ElMessage.success('开始充电成功')
          await loadOrders()
          return
        }
        
        console.error('开始充电失败:', error)
        ElMessage.error(error.message || '开始充电失败')
      }
    }

    const handleStop = async (order) => {
      try {
        const response = await request({
          url: `/api/orders/${order.orderNo}/stop`,
          method: 'put'
        })
        
        // 检查响应数据
        if (response.data) {
          ElMessage.success('结束充电成功')
          // 显示充电详情
          if (response.data.totalFee !== undefined && response.data.chargingTime !== undefined) {
            ElMessage.info(
              `充电时长: ${response.data.chargingTime}分钟，费用: ${response.data.totalFee}元`
            )
          }
          await loadOrders()
          return
        }
        
        throw new Error('停止充电失败')
      } catch (error) {
        console.error('停止充电失败:', error)
        ElMessage.error(error.message || '停止充电失败')
      }
    }

    const handleCancel = async (order) => {
      try {
        const response = await request({
          url: `/api/orders/${order.orderNo}/cancel`,
          method: 'put'
        })
        
        if (response?.message?.includes('成功')) {
          ElMessage.success('取消订单成功')
          await loadOrders()
        }
      } catch (error) {
        console.error('取消订单失败:', error)
        ElMessage.error(error.message || '取消订单失败')
      }
    }

    const handlePay = (order) => {
      currentOrder.value = order
      loadBalance()
      payDialogVisible.value = true
    }

    const confirmPay = async () => {
      if (accountBalance.value < currentOrder.value.amount) {
        ElMessage.warning('账户余额不足')
        return
      }

      try {
        await payOrder(currentOrder.value.id)
        ElMessage.success('支付成功')
        payDialogVisible.value = false
        loadOrders()
        loadBalance()
      } catch (error) {
        ElMessage.error('支付失败')
      }
    }

    const handleConfirmOrder = async (order) => {
      try {
        // 获取最新的账户信息
        const accountResponse = await request({
          url: `/api/accounts/${store.state.user.userId}`,
          method: 'get'
        })
        
        console.log('确认订单时获取的账户信息:', accountResponse)
        
        // 从响应中获取余额
        let currentBalance = 0
        if (accountResponse.data && accountResponse.data.data) {
          // 从嵌套的 data 对象中获取 balance
          currentBalance = accountResponse.data.data.balance
          console.log('获取到的原始余额:', currentBalance, '类型:', typeof currentBalance)
          
          // 如果需要确保是数字类型
          if (typeof currentBalance !== 'number') {
            currentBalance = parseFloat(currentBalance)
          }
          console.log('处理后的余额:', currentBalance, '类型:', typeof currentBalance)
        }

        // 检查余额是否足够（最低50元）
        if (currentBalance < 50) {
          console.log('余额检查: 当前余额', currentBalance, '小于', 50)
          ElMessageBox.confirm(
            `账户余额不足，当前余额: ${currentBalance.toFixed(2)}元，最低需要50元，是否去充值？`,
            '余额不足',
            {
              confirmButtonText: '去充值',
              cancelButtonText: '取消',
              type: 'warning'
            }
          ).then(() => {
            router.push('/user/profile')
          }).catch(() => {})
          return
        }

        console.log('余额充足，继续处理订单')
        // 确认订单
        const response = await request({
          url: `/api/orders/${order.orderNo}/confirm`,
          method: 'post'
        })

        if (response.code === 200) {
          ElMessage.success('确认订单成功')
          await loadOrders()
          await loadBalance()
        } else {
          throw new Error(response.message || '确认订单失败')
        }
      } catch (error) {
        console.error('确认订单失败:', error)
        ElMessage.error(error.message || '确认订单失败，请重试')
      }
    }

    onMounted(async () => {
      await loadBalance()
      await loadOrders()
    })

    return {
      loading,
      orders,
      payDialogVisible,
      currentOrder,
      accountBalance,
      handleStart,
      handleStop,
      handleCancel,
      handlePay,
      confirmPay,
      statusMap,
      formatTime,
      loadOrders,
      handleConfirmOrder
    }
  }
}
</script>

<style scoped>
.order-management {
  padding: 20px;
}

.toolbar {
  margin-bottom: 20px;
}

.stats {
  margin-left: 20px;
  color: #666;
}

.pay-info {
  line-height: 2;
  text-align: center;
  font-size: 16px;
}

.el-table {
  margin-top: 20px;
  border-radius: 8px;
  overflow: hidden;
}
</style>
