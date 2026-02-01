<template>
  <div class="order-management">
    <!-- 工具栏 -->
    <div class="toolbar">
      <el-button type="primary" @click="showCreateDialog">新建订单</el-button>
      <el-input
        v-model="searchKey"
        placeholder="订单号/用户ID"
        clearable
        style="width: 300px; margin-left: 20px"
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button :icon="Search" @click="handleSearch" />
        </template>
      </el-input>
      <div class="stats">
        总订单数：{{ pagination.total || 0 }}
      </div>
    </div>

    <!-- 订单表格 -->
    <el-table
      :data="orders"
      v-loading="loading"
      style="width: 100%"
      stripe
    >
      <el-table-column prop="orderNo" label="订单号" width="200" />
      <el-table-column prop="userId" label="用户ID" width="120" />
      <el-table-column label="状态" width="120">
        <template #default="{ row }">
          <el-tag :type="statusMap[row.status]?.type">
            {{ statusMap[row.status]?.text || '未知' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="金额" width="120">
        <template #default="{ row }">
          ¥{{ row.totalFee?.toFixed(2) || '0.00' }}
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="180">
        <template #default="{ row }">
          {{ formatTime(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240">
        <template #default="{ row }">
          <el-button size="small" @click="showDetail(row)">详情</el-button>
          <el-button
            type="success"
            size="small"
            :disabled="row.status !== 0"
            @click="handleChargingAction(row.orderNo, 'start')"
          >
            开始充电
          </el-button>
          <el-button
            type="warning"
            size="small"
            :disabled="row.status !== 1"
            @click="handleChargingAction(row.orderNo, 'stop')"
          >
            结束充电
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      background
      layout="total, prev, pager, next, sizes"
      :page-sizes="[10, 20, 50]"
      v-model:current-page="pagination.page"
      v-model:page-size="pagination.size"
      :total="pagination.total"
      @current-change="loadOrders"
      @size-change="handleSizeChange"
    />

    <!-- 创建订单弹窗 -->
    <el-dialog
      v-model="createVisible"
      title="新建充电订单"
      width="600px"
      @closed="resetForm"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
        label-position="top"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户ID" prop="userId">
              <el-input-number
                v-model="form.userId"
                :min="1"
                controls-position="right"
              />
            </el-form-item>
            <el-form-item label="充电桩ID" prop="chargerId">
              <el-input-number
                v-model="form.chargerId"
                :min="1"
                controls-position="right"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="充电站ID" prop="stationId">
              <el-input-number
                v-model="form.stationId"
                :min="1"
                controls-position="right"
              />
            </el-form-item>
            <el-form-item label="初始电量（kWh）" prop="startMeter">
              <el-input-number
                v-model="form.startMeter"
                :min="0"
                :precision="2"
                :step="0.1"
              />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="createVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">创建</el-button>
      </template>
    </el-dialog>

    <!-- 订单详情弹窗 -->
    <el-dialog
      v-model="detailVisible"
      :title="`订单详情 - ${currentOrder.orderNo}`"
      width="800px"
    >
      <el-descriptions border :column="2">
        <el-descriptions-item label="订单状态">
          <el-tag :type="statusMap[currentOrder.status]?.type">
            {{ statusMap[currentOrder.status]?.text }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="支付方式">
          {{ paymentMethods[currentOrder.payMethod] }}
        </el-descriptions-item>
        <el-descriptions-item label="充电电量">
          {{ currentOrder.power?.toFixed(2) }} kWh
        </el-descriptions-item>
        <el-descriptions-item label="总费用">
          ¥{{ currentOrder.totalFee?.toFixed(2) }}
        </el-descriptions-item>
        <el-descriptions-item label="充电时间" :span="2">
          <span v-if="currentOrder.startTime && currentOrder.endTime">
            {{ formatTime(currentOrder.startTime) }} 至 
            {{ formatTime(currentOrder.endTime) }}
            ({{ calculateDuration(currentOrder.startTime, currentOrder.endTime) }})
          </span>
          <span v-else>-</span>
        </el-descriptions-item>
        <el-descriptions-item label="充电桩信息" :span="2">
          <span v-if="currentOrder.chargerId">
            桩号：{{ currentOrder.chargerId }} / 
            站点：{{ currentOrder.stationId }}
          </span>
          <span v-else>-</span>
        </el-descriptions-item>
        <el-descriptions-item label="最后更新时间">
          {{ formatTime(currentOrder.updateTime) }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ currentOrder.remark || '-' }}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import axios from '@/utils/request'
import { ElMessage } from 'element-plus'
import dayjs from 'dayjs'
import { formatTime } from '@/utils/format'

export default {
  name: 'OrderManagement',
  setup() {
    const orders = ref([])
    const loading = ref(false)
    const searchKey = ref('')
    const createVisible = ref(false)
    const detailVisible = ref(false)
    const currentOrder = ref({})
    const formRef = ref(null)

    const pagination = ref({
      page: 1,
      size: 10,
      total: 0
    })

    const form = reactive({
      userId: null,
      chargerId: null,
      stationId: null,
      startMeter: 0,
      remark: ''
    })

    const rules = {
      userId: [{ required: true, message: '请输入用户ID', trigger: 'blur' }],
      chargerId: [{ required: true, message: '请选择充电桩', trigger: 'blur' }],
      stationId: [{ required: true, message: '请选择充电站', trigger: 'blur' }],
      startMeter: [
        { required: true, message: '请输入初始电量', trigger: 'blur' },
        { validator: (_, v) => v >= 0, message: '电量不能为负数' }
      ]
    }

    const statusMap = {
      0: { text: '待充电', type: 'info' },
      1: { text: '充电中', type: 'success' },
      2: { text: '待支付', type: 'warning' },
      3: { text: '已完成', type: 'success' },
      4: { text: '已取消', type: 'danger' }
    }

    const paymentMethods = {
      1: '余额支付',
      2: '微信支付',
      3: '支付宝支付'
    }

    const loadOrders = async () => {
      try {
        loading.value = true
        const response = await axios.get('/api/orders', {
          params: {
            page: pagination.value.page,
            size: pagination.value.size,
            search: searchKey.value
          }
        })

        if (Array.isArray(response)) {
          orders.value = response
          pagination.value.total = response.length
        } else if (response && Array.isArray(response.data)) {
          orders.value = response.data
          pagination.value.total = response.total || response.data.length
        } else {
          orders.value = []
          pagination.value.total = 0
        }
      } catch (error) {
        console.error('获取订单列表失败:', error)
        ElMessage.error('获取订单列表失败')
        orders.value = []
      } finally {
        loading.value = false
      }
    }

    const handleChargingAction = async (orderNo, action) => {
      try {
        const url = action === 'start' ? 
          `/api/orders/${orderNo}/start` : 
          `/api/orders/${orderNo}/stop`
        
        await axios.put(url)
        
        ElMessage.success(action === 'start' ? '开始充电成功' : '结束充电成功')
        loadOrders()
      } catch (error) {
        console.error('充电操作失败:', error)
        ElMessage.error('操作失败，请重试')
      }
    }

    const submitForm = async () => {
      try {
        await formRef.value.validate()
        const payload = {
          ...form,
          startTime: dayjs().toISOString(),
          status: 0
        }
        
        await axios.post('/api/orders', payload)
        ElMessage.success('订单创建成功')
        createVisible.value = false
        await loadOrders()
      } catch (error) {
        if (!error.message) {
          ElMessage.error('创建订单失败')
        }
      }
    }

    const formatTime = (time) => {
      return time ? dayjs(time).format('YYYY-MM-DD HH:mm') : '-'
    }

    const calculateDuration = (start, end) => {
      if (!start || !end) return '-'
      const minutes = dayjs(end).diff(dayjs(start), 'minute')
      return `${Math.floor(minutes/60)}h ${minutes%60}m`
    }

    const resetForm = () => {
      formRef.value?.resetFields()
      Object.keys(form).forEach(k => {
        if (k !== 'startMeter') form[k] = null
      })
      form.startMeter = 0
    }

    const handleSearch = () => {
      pagination.value.page = 1
      loadOrders()
    }

    const handleSizeChange = (size) => {
      pagination.value.size = size
      pagination.value.page = 1
      loadOrders()
    }

    const showDetail = (order) => {
      currentOrder.value = order
      detailVisible.value = true
    }

    const showCreateDialog = () => {
      createVisible.value = true
    }

    onMounted(() => {
      loadOrders()
    })

    return {
      orders,
      loading,
      searchKey,
      createVisible,
      detailVisible,
      currentOrder,
      formRef,
      pagination,
      form,
      rules,
      statusMap,
      paymentMethods,
      formatTime,
      calculateDuration,
      resetForm,
      handleSearch,
      handleSizeChange,
      showDetail,
      showCreateDialog,
      loadOrders,
      handleChargingAction,
      submitForm
    }
  }
}
</script>

<style scoped>
.order-management {
  padding: 20px;
  background: #f8f9fa;
}

.toolbar {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
  padding: 15px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.05);
}

.stats {
  margin-left: auto;
  font-size: 14px;
  color: #606266;
}

.el-pagination {
  margin-top: 20px;
  justify-content: flex-end;
}

:deep(.el-table) {
  border-radius: 8px;
  overflow: hidden;
  
  th {
    background-color: #f8f9fa !important;
  }
  
  .el-tag {
    margin: 2px 0;
  }
}
</style>
