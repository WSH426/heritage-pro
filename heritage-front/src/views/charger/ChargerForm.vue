<template>
  <el-form :model="form" :rules="rules" ref="formRef">
    <el-form-item label="充电桩编号" prop="chargerNo">
      <el-input v-model="form.chargerNo" placeholder="请输入充电桩编号" />
    </el-form-item>
    <!-- 其他表单项... -->
  </el-form>
</template>

<script>
export default {
  setup() {
    const form = ref({
      chargerNo: '',
      stationId: '',
      type: '',
      power: '',
      voltage: '',
      current: '',
      chargingFee: '',
      serviceFee: '',
      status: '',
      remark: '',
      temperature: ''
    })

    const rules = {
      chargerNo: [
        { required: true, message: '请输入充电桩编号', trigger: 'blur' }
      ]
      // 其他验证规则...
    }

    // ...其他代码
  }
}
</script> 