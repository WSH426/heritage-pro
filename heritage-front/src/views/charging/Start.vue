<template>
  <div class="charging-start">
    <el-steps :active="currentStep" finish-status="success">
      <el-step title="选择充电站"></el-step>
      <el-step title="选择充电桩"></el-step>
      <el-step title="确认信息"></el-step>
    </el-steps>

    <!-- 步骤1：选择充电站 -->
    <div v-if="currentStep === 0" class="step-content">
      <el-table 
        :data="stations" 
        v-loading="loading"
        @current-change="handleStationSelect"
        highlight-current-row
      >
        <el-table-column type="radio" width="55">
          <template #default="scope">
            <el-radio 
              v-model="selectedStationId" 
              :label="scope.row.id"
              @change="() => handleStationSelect(scope.row)"
            >
              <!-- 空标签用于显示单选框 -->
              <span></span>
            </el-radio>
          </template>
        </el-table-column>
        <el-table-column prop="stationName" label="充电站名称" />
        <el-table-column prop="address" label="地址" />
        <el-table-column prop="telephone" label="联系电话" />
        <el-table-column label="充电桩数量">
          <template #default="{ row }">
            快充: {{ row.fastCount }} / 慢充: {{ row.slowCount }}
          </template>
        </el-table-column>
        <el-table-column prop="businessHours" label="营业时间" />
      </el-table>

      <div class="step-buttons">
        <el-button 
          type="primary" 
          @click="handleStationNext" 
          :disabled="!selectedStation"
        >
          下一步
        </el-button>
      </div>
    </div>

    <!-- 步骤2：选择充电桩 -->
    <div v-if="currentStep === 1" class="step-content">
      <el-table 
        :data="availableChargers" 
        v-loading="loading"
        @current-change="handleChargerSelect"
        highlight-current-row
      >
        <el-table-column type="radio" width="55">
          <template #default="scope">
            <el-radio 
              v-model="selectedChargerId" 
              :label="scope.row.id"
              :disabled="scope.row.status === 2"
              @change="() => handleChargerSelect(scope.row)"
            >
              <span></span>
            </el-radio>
          </template>
        </el-table-column>
        <el-table-column prop="chargerNo" label="充电桩编号" />
        <el-table-column label="类型">
          <template #default="{ row }">
            {{ row.type === 1 ? '快充' : '慢充' }}
          </template>
        </el-table-column>
        <el-table-column prop="power" label="功率(kW)" />
        <el-table-column label="状态">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="费率">
          <template #default="{ row }">
            <div>充电费: {{ row.chargingFee }}元/度</div>
            <div>服务费: {{ row.serviceFee }}元/度</div>
          </template>
        </el-table-column>
      </el-table>

      <div class="step-buttons">
        <el-button @click="previousStep">上一步</el-button>
        <el-button 
          type="primary" 
          @click="handleChargerNext"
          :disabled="!selectedCharger"
        >
          下一步
        </el-button>
      </div>
    </div>

    <!-- 步骤3：确认信息 -->
    <div v-if="currentStep === 2" class="step-content">
      <el-descriptions title="订单信息确认" :column="1" border>
        <el-descriptions-item label="充电站">
          {{ selectedStation?.stationName }}
        </el-descriptions-item>
        <el-descriptions-item label="充电桩编号">
          {{ selectedCharger?.chargerNo }}
        </el-descriptions-item>
        <el-descriptions-item label="充电类型">
          {{ selectedCharger?.type === 1 ? '快充' : '慢充' }}
        </el-descriptions-item>
        <el-descriptions-item label="充电费率">
          {{ selectedCharger?.chargingFee }} 元/度
        </el-descriptions-item>
        <el-descriptions-item label="服务费率">
          {{ selectedCharger?.serviceFee }} 元/度
        </el-descriptions-item>
      </el-descriptions>

      <div class="step-buttons">
        <el-button @click="previousStep">上一步</el-button>
        <el-button 
          type="primary" 
          @click="handleConfirmOrder"
          :loading="loading"
        >
          确认订单
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getStations, getStationChargers, createChargingOrder, updateChargerStatus } from '@/api/charging'
import { getAccountBalance } from '@/api/account'
import { useStore } from 'vuex'
import request from '@/utils/request'

export default {
  name: 'ChargingStart',
  setup() {
    const store = useStore()
    const currentStep = ref(0)
    const stations = ref([])
    const availableChargers = ref([])
    const selectedStation = ref(null)
    const selectedCharger = ref(null)
    const accountBalance = ref(null)
    const router = useRouter()
    const loading = ref(false)
    const selectedStationId = ref(null)
    const selectedChargerId = ref(null)

    // 获取充电桩状态对应的文字和样式
    const getStatusText = (status) => {
      const statusMap = {
        0: '离线',
        1: '空闲',
        2: '充电中',
        3: '故障'
      }
      return statusMap[status] || '未知'
    }

    const getStatusType = (status) => {
      const typeMap = {
        0: 'info',
        1: 'success',
        2: 'warning',
        3: 'danger'
      }
      return typeMap[status] || 'info'
    }

    const loadBalance = async () => {
      try {
        const { data } = await getAccountBalance(store.state.user.userId)
        accountBalance.value = data.balance
      } catch (error) {
        ElMessage.error('获取账户余额失败')
      }
    }

    const loadStations = async () => {
      try {
        loading.value = true
        const res = await getStations()
        if (res.code === 200) {
          stations.value = res.data
        } else {
          throw new Error(res.message || '加载充电站失败')
        }
      } catch (error) {
        console.error('加载充电站失败:', error)
        ElMessage.error(error.message || '加载充电站失败')
      } finally {
        loading.value = false
      }
    }

    const handleStationSelect = (row) => {
      if (!row) return
      selectedStation.value = row
      selectedStationId.value = row.id
    }

    const loadChargers = async (stationId) => {
      try {
        loading.value = true
        const response = await getStationChargers(stationId)
        if (response.code === 200) {
          availableChargers.value = response.data
          if (availableChargers.value.length === 0) {
            ElMessage.warning('该充电站暂无可用充电桩')
          }
        } else {
          throw new Error(response.message || '获取充电桩列表失败')
        }
      } catch (error) {
        ElMessage.error('获取充电桩列表失败')
        console.error('API Error:', error)
      } finally {
        loading.value = false
      }
    }

    const handleChargerSelect = (row) => {
      if (!row) return
      
      // 检查充电桩状态，如果是充电中(status === 2)则不允许选择
      if (row.status === 2) {
        ElMessage.warning('该充电桩正在使用中，请选择其他充电桩')
        return
      }
      
      selectedCharger.value = row
      selectedChargerId.value = row.id
    }

    const handleStationNext = () => {
      if (!selectedStation.value) {
        ElMessage.warning('请选择充电站')
        return
      }
      loadChargers(selectedStation.value.id)
      nextStep()
    }

    const handleChargerNext = () => {
      if (!selectedCharger.value) {
        ElMessage.warning('请选择充电桩')
        return
      }
      nextStep()
    }

    const handleConfirmOrder = async () => {
      try {
        loading.value = true
        
        // 获取最新的账户信息
        const accountResponse = await request({
          url: `/api/accounts/${store.state.user.userId}`,
          method: 'get'
        })
        
        console.log('确认订单前获取的账户信息:', accountResponse)
        
        // 获取最新余额
        let currentBalance = 0
        if (accountResponse.data) {
          currentBalance = accountResponse.data.balance || 0  // 直接从 data 中获取 balance
          console.log('当前最新余额:', currentBalance, '类型:', typeof currentBalance)
          
          // 确保是数字类型
          if (typeof currentBalance !== 'number') {
            currentBalance = parseFloat(currentBalance)
          }
        }

        // 检查账户余额
        if (currentBalance < 50) {
          ElMessageBox.confirm(
            `当前账户余额不足，余额: ${currentBalance.toFixed(2)}元，最低需要50元，是否去充值？`,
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

        // 继续原有的确认订单逻辑
        const orderData = {
          userId: store.state.user.userId,
          accountId: accountResponse.data.accountId,
          stationId: selectedStation.value.id,
          chargerId: selectedCharger.value.id,
          chargerNo: selectedCharger.value.chargerNo,
          chargingFee: selectedCharger.value.chargingFee,
          serviceFee: selectedCharger.value.serviceFee
        }
        
        const response = await createChargingOrder(orderData)
        
        if (response.code === 200) {
          ElMessage.success('订单创建成功')
          router.push('/charging/orders')
        } else {
          throw new Error(response.message || '创建订单失败')
        }
        
      } catch (error) {
        console.error('创建订单失败:', error)
        ElMessage.error(error.message || '创建订单失败')
      } finally {
        loading.value = false
      }
    }

    const nextStep = () => {
      if (currentStep.value < 2) {
        currentStep.value++
      }
    }

    const previousStep = () => {
      if (currentStep.value > 0) {
        currentStep.value--
        if (currentStep.value === 0) {
          selectedCharger.value = null
        }
      }
    }

    onMounted(() => {
      loadStations()
    })

    return {
      currentStep,
      stations,
      availableChargers,
      selectedStation,
      selectedCharger,
      accountBalance,
      loading,
      getStatusText,
      getStatusType,
      loadStations,
      loadChargers,
      selectedStationId,
      selectedChargerId,
      handleStationSelect,
      handleChargerSelect,
      handleStationNext,
      handleChargerNext,
      handleConfirmOrder,
      previousStep,
      nextStep
    }
  }
}
</script>

<style scoped>
.charging-start {
  padding: 20px;
}

.step-content {
  margin: 20px 0;
  padding: 20px;
  background: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0,0,0,0.1);
}

.charging-info {
  line-height: 2;
}

.step-buttons {
  margin-top: 20px;
  text-align: right;
  padding-right: 20px;
}

.empty-tip {
  text-align: center;
  padding: 20px;
  color: #909399;
}

.el-table {
  margin-top: 20px;
}

.el-table__row.selected {
  background-color: #f5f7fa;
}

/* 添加单选框样式 */
.el-radio {
  margin-right: 0;
  margin-left: 0;
}

.el-radio__label {
  display: none;
}

/* 添加禁用状态的样式 */
.el-radio.is-disabled {
  cursor: not-allowed;
}

.el-radio.is-disabled .el-radio__inner {
  background-color: #f5f7fa;
  border-color: #e4e7ed;
}
</style> 