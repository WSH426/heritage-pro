<template>
  <div class="monitor-container">
    <div class="toolbar">
      <el-button type="primary" @click="openDialog(false)">新增充电桩</el-button>
      <el-button @click="getChargers">刷新</el-button>
    </div>

    <!-- 充电桩列表 -->
    <el-table :data="chargerList" v-loading="loading">
      <el-table-column prop="chargerNo" label="充电桩编号" width="120" />
      <el-table-column prop="type" label="类型" width="100">
        <template #default="{ row }">
          {{ row.type === 1 ? '快充' : '慢充' }}
        </template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.status)">
            {{ getStatusText(row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="功率/电压/电流">
        <template #default="{ row }">
          <div>功率: {{ row.power }}kW</div>
          <div>电压: {{ row.voltage }}V</div>
          <div>电流: {{ row.current }}A</div>
        </template>
      </el-table-column>
      <el-table-column label="费用信息">
        <template #default="{ row }">
          <div>充电费: ¥{{ row.chargingFee }}/度</div>
          <div>服务费: ¥{{ row.serviceFee }}/度</div>
        </template>
      </el-table-column>
      <el-table-column prop="temperature" label="温度" width="100">
        <template #default="{ row }">
          {{ row.temperature }}°C
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="openDialog(true, row)">
            编辑
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增/编辑对话框 -->
    <el-dialog 
      :title="isEditMode ? '编辑充电桩' : '新增充电桩'" 
      v-model="dialogVisible"
      width="500px"
    >
      <el-form 
        ref="formRef"
        :model="chargerForm"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="充电站ID" prop="stationId">
          <el-input-number 
            v-model="chargerForm.stationId" 
            :min="1"
            placeholder="请输入充电站ID"
            :disabled="isEditMode"
          />
        </el-form-item>
        <el-form-item label="充电桩编号" prop="chargerNo">
          <el-input 
            v-model="chargerForm.chargerNo" 
            :disabled="isEditMode"
            placeholder="请输入充电桩编号(CH+3位数字)"
          />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="chargerForm.type" placeholder="请选择类型">
            <el-option label="快充" :value="1" />
            <el-option label="慢充" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="功率(kW)" prop="power">
          <el-input-number v-model="chargerForm.power" :min="0" :precision="1" />
        </el-form-item>
        <el-form-item label="电压(V)" prop="voltage">
          <el-input-number v-model="chargerForm.voltage" :min="0" />
        </el-form-item>
        <el-form-item label="电流(A)" prop="current">
          <el-input-number v-model="chargerForm.current" :min="0" />
        </el-form-item>
        <el-form-item label="充电费(元/度)" prop="chargingFee">
          <el-input-number v-model="chargerForm.chargingFee" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="服务费(元/度)" prop="serviceFee">
          <el-input-number v-model="chargerForm.serviceFee" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="chargerForm.status" placeholder="请选择状态">
            <el-option 
              v-for="option in statusOptions" 
              :key="option.value"
              :label="option.label"
              :value="option.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="温度(°C)" prop="temperature">
          <el-input-number v-model="chargerForm.temperature" :min="0" :precision="1" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input 
            v-model="chargerForm.remark"
            type="textarea"
            placeholder="请输入备注信息"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, onMounted, onBeforeUnmount } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { addCharger, updateCharger } from '@/api/charging'

export default {
  name: 'MonitorPage',
  setup() {
    const formRef = ref(null)
    const chargerList = ref([])
    const stationList = ref([])
    const loading = ref(false)
    const dialogVisible = ref(false)
    const isEditMode = ref(false)

    const statusOptions = [
      { label: '离线', value: 0 },
      { label: '空闲', value: 1 },
      { label: '充电中', value: 2 },
      { label: '故障', value: 3 }
    ]

    const chargerForm = ref({
      chargerNo: '',
      type: 1,
      status: 1,
      stationId: 1,
      power: 60,
      voltage: 1000,
      current: 60,
      temperature: 40,
      chargingFee: 1.5,
      serviceFee: 0.5,
      remark: ''
    })

    const formRules = {
      stationId: [
        { required: true, message: '请输入充电站ID', trigger: 'blur' },
        { type: 'number', message: '充电站ID必须为数字', trigger: 'blur' }
      ],
      chargerNo: [
        { required: true, message: '请输入充电桩编号', trigger: 'blur' },
        { 
          pattern: /^CH\d{3}$/, 
          message: '充电桩编号必须为CH开头加3位数字(如:CH001)', 
          trigger: 'blur' 
        }
      ],
      type: [
        { required: true, message: '请选择类型', trigger: 'change' }
      ],
      power: [
        { required: true, message: '请输入功率', trigger: 'blur' },
        { type: 'number', min: 0, message: '功率必须大于0', trigger: 'blur' }
      ],
      voltage: [
        { required: true, message: '请输入电压', trigger: 'blur' },
        { type: 'number', min: 0, message: '电压必须大于0', trigger: 'blur' }
      ],
      current: [
        { required: true, message: '请输入电流', trigger: 'blur' },
        { type: 'number', min: 0, message: '电流必须大于0', trigger: 'blur' }
      ],
      chargingFee: [
        { required: true, message: '请输入充电费', trigger: 'blur' },
        { type: 'number', min: 0, message: '充电费必须大于0', trigger: 'blur' }
      ],
      serviceFee: [
        { required: true, message: '请输入服务费', trigger: 'blur' },
        { type: 'number', min: 0, message: '服务费必须大于0', trigger: 'blur' }
      ],
      temperature: [
        { required: true, message: '请输入温度', trigger: 'blur' }
      ]
    }

    const getChargers = async () => {
      try {
        loading.value = true
        const response = await request({
          url: '/api/chargers/list',
          method: 'get'
        })
        
        // 检查响应数据的格式并正确赋值
        if (response && Array.isArray(response)) {
          chargerList.value = response
        } else if (response && Array.isArray(response.data)) {
          chargerList.value = response.data
        } else if (!response) {
          // 处理空响应的情况
          console.warn('获取充电桩列表响应为空，将重试...')
          await new Promise(resolve => setTimeout(resolve, 1000)) // 等待1秒
          await getChargers() // 重试
          return
        } else {
          console.error('响应数据格式不正确:', response)
          chargerList.value = []
        }

        console.log('充电桩列表获取成功:', chargerList.value)
      } catch (error) {
        console.error('获取充电桩列表失败:', error)
        ElMessage.error('获取充电桩列表失败')
        chargerList.value = []
      } finally {
        loading.value = false
      }
    }

    const handleSubmit = async () => {
      if (!formRef.value) return
      
      try {
        await formRef.value.validate()
        
        if (!chargerForm.value.chargerNo.match(/^CH\d{3}$/)) {
          ElMessage.error('充电桩编号格式错误，必须为CH开头加3位数字')
          return
        }
        
        if (isEditMode.value) {
          try {
            await updateCharger(chargerForm.value.chargerNo, chargerForm.value)
            ElMessage.success('更新充电桩成功')
            dialogVisible.value = false
            await getChargers()
          } catch (error) {
            console.error('更新充电桩详细错误:', error)
            // 刷新列表检查是否实际更新成功
            await getChargers()
            const updatedCharger = chargerList.value.find(c => c.chargerNo === chargerForm.value.chargerNo)
            
            if (updatedCharger && 
                updatedCharger.power === chargerForm.value.power && 
                updatedCharger.type === chargerForm.value.type) {
              // 如果能找到充电桩且关键数据已更新，说明更新成功了
              ElMessage.success('更新充电桩成功')
              dialogVisible.value = false
            } else {
              ElMessage.error('更新失败，请重试')
            }
          }
        } else {
          const requestData = {
            stationId: chargerForm.value.stationId,
            chargerNo: chargerForm.value.chargerNo,
            type: chargerForm.value.type,
            power: chargerForm.value.power,
            voltage: chargerForm.value.voltage,
            current: chargerForm.value.current,
            chargingFee: chargerForm.value.chargingFee,
            serviceFee: chargerForm.value.serviceFee,
            status: chargerForm.value.status,
            remark: chargerForm.value.remark,
            temperature: chargerForm.value.temperature
          }

          try {
            await addCharger(requestData)
            // 不管返回什么，只要没抛出异常就认为成功了
            ElMessage.success('添加充电桩成功')
            dialogVisible.value = false
            await getChargers()
          } catch (error) {
            // 即使请求返回错误，我们也刷新列表检查是否真的失败了
            await getChargers()
            // 如果能在列表中找到新添加的充电桩编号，说明添加成功了
            const isAdded = chargerList.value.some(c => c.chargerNo === requestData.chargerNo)
            
            if (isAdded) {
              ElMessage.success('添加充电桩成功')
              dialogVisible.value = false
            } else {
              console.error('添加充电桩失败:', error)
              ElMessage.error('添加失败，请检查数据是否正确')
            }
          }
        }
      } catch (error) {
        console.error('表单验证失败:', error)
        ElMessage.error('表单验证失败，请检查输入')
      }
    }

    const openDialog = (isEdit, data = null) => {
      isEditMode.value = isEdit
      if (data) {
        chargerForm.value = { ...data }
      } else {
        chargerForm.value = {
          chargerNo: '',
          type: 1,
          status: 1,
          stationId: 1,
          power: 60,
          voltage: 1000,
          current: 60,
          temperature: 40,
          chargingFee: 1.5,
          serviceFee: 0.5,
          remark: ''
        }
      }
      dialogVisible.value = true
    }

    const getStatusType = (status) => {
      const types = ['info', 'success', 'warning', 'danger']
      return types[status] || 'info'
    }

    const getStatusText = (status) => {
      return statusOptions.find(o => o.value === status)?.label || '未知'
    }

    onMounted(() => {
      getChargers()
    })

    return {
      formRef,
      chargerList,
      stationList,
      loading,
      dialogVisible,
      isEditMode,
      chargerForm,
      formRules,
      statusOptions,
      getChargers,
      handleSubmit,
      openDialog,
      getStatusType,
      getStatusText
    }
  }
}
</script>

<style scoped>
.monitor-container {
  padding: 20px;
  background-color: #f5f7fa;
}

.toolbar {
  margin-bottom: 20px;
}

.el-form-item {
  margin-bottom: 20px;
}
</style>
