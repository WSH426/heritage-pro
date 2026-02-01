<template>
  <div class="dashboard">
    <el-card class="welcome-card">
      <template #header>
        <div class="card-header">
          <span>欢迎回来，{{ userName }}</span>
        </div>
      </template>
      <div class="account-info">
        <h3>账户信息</h3>
        <p>账户余额：{{ balance }} 元</p>
        <el-button type="primary" @click="showRechargeDialog">充值</el-button>
      </div>
    </el-card>

    <!-- 当前充电状态卡片 -->
    <el-card v-if="currentCharger" class="charging-card">
      <template #header>
        <div class="card-header">
          <span>当前充电状态</span>
        </div>
      </template>
      <div class="charging-info">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="充电桩编号">{{ currentCharger.chargerNo }}</el-descriptions-item>
          <el-descriptions-item label="充电功率">{{ currentCharger.power }}kW</el-descriptions-item>
          <el-descriptions-item label="电压">{{ currentCharger.voltage }}V</el-descriptions-item>
          <el-descriptions-item label="电流">{{ currentCharger.current }}A</el-descriptions-item>
          <el-descriptions-item label="温度">{{ currentCharger.temperature }}℃</el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag type="warning">充电中</el-tag>
          </el-descriptions-item>
        </el-descriptions>
        <div class="charging-actions">
          <el-button type="danger" @click="handleStopCharging">停止充电</el-button>
        </div>
      </div>
    </el-card>
    <el-empty v-else description="暂无使用中的充电桩" />

    <!-- 充值对话框 -->
    <el-dialog
      v-model="rechargeDialogVisible"
      title="账户充值"
      width="30%"
    >
      <el-form :model="rechargeForm" label-width="100px">
        <el-form-item label="充值金额">
          <el-input-number 
            v-model="rechargeForm.amount" 
            :min="1"
            :precision="2"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="rechargeDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleRecharge" :loading="loading">
            确认充值
          </el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 支付对话框 -->
    <el-dialog
      v-model="payDialogVisible"
      title="支付确认"
      width="30%"
    >
      <div class="pay-info">
        <p>订单金额：{{ currentOrder?.amount || 0 }}元</p>
        <p>账户余额：{{ balance }}元</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="payDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handlePay" :loading="loading">
            确认支付
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, computed, onMounted } from 'vue'
import { useStore } from 'vuex'
import { getAccountBalance, rechargeBalance } from '@/api/account'
import { getCurrentCharger, stopCharging } from '@/api/charging'
import { ElMessage } from 'element-plus'

export default {
  name: 'Dashboard',
  setup() {
    const store = useStore()
    const balance = ref(0)
    const loading = ref(false)
    const rechargeDialogVisible = ref(false)
    const payDialogVisible = ref(false)
    const currentCharger = ref(null)
    const currentOrder = ref(null)
    const rechargeForm = ref({
      amount: 100
    })

    const userName = computed(() => store.state.user.name)
    const userId = computed(() => store.state.user.userId)

    const fetchBalance = async () => {
      try {
        const response = await getAccountBalance(userId.value)
        balance.value = response.data
      } catch (error) {
        ElMessage.error('获取余额失败')
      }
    }

    const showRechargeDialog = () => {
      rechargeDialogVisible.value = true
    }

    const handleRecharge = async () => {
      try {
        loading.value = true
        await rechargeBalance(userId.value, rechargeForm.value.amount)
        ElMessage.success('充值成功')
        rechargeDialogVisible.value = false
        await fetchBalance()
      } catch (error) {
        ElMessage.error('充值失败')
      } finally {
        loading.value = false
      }
    }

    // 获取当前充电状态
    const fetchCurrentCharger = async () => {
      try {
        const response = await getCurrentCharger(userId.value)
        currentCharger.value = response.data
      } catch (error) {
        console.error('获取充电状态失败:', error)
      }
    }

    // 停止充电
    const handleStopCharging = async () => {
      try {
        loading.value = true
        await stopCharging(currentCharger.value.id)
        ElMessage.success('停止充电成功')
        currentOrder.value = response.data
        payDialogVisible.value = true
        await fetchCurrentCharger()
      } catch (error) {
        ElMessage.error('停止充电失败')
      } finally {
        loading.value = false
      }
    }

    // 支付订单
    const handlePay = async () => {
      if (balance.value < currentOrder.value.amount) {
        ElMessage.warning('账户余额不足')
        return
      }

      try {
        loading.value = true
        await payOrder(currentOrder.value.id)
        ElMessage.success('支付成功')
        payDialogVisible.value = false
        await fetchBalance()
      } catch (error) {
        ElMessage.error('支付失败')
      } finally {
        loading.value = false
      }
    }

    onMounted(() => {
      fetchBalance()
      fetchCurrentCharger()
    })

    return {
      balance,
      userName,
      loading,
      rechargeDialogVisible,
      payDialogVisible,
      rechargeForm,
      currentCharger,
      currentOrder,
      showRechargeDialog,
      handleRecharge,
      handleStopCharging,
      handlePay
    }
  }
}
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.welcome-card,
.charging-card {
  margin-bottom: 20px;
}

.charging-info {
  margin-top: 20px;
}

.charging-actions {
  margin-top: 20px;
  text-align: center;
}

.pay-info {
  text-align: center;
  font-size: 16px;
  line-height: 2;
}
</style> 