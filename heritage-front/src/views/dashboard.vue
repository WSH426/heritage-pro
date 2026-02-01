<template>
  <div class="dashboard-container">
    <h1>欢迎使用充电桩管理系统</h1>
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card>
          <div class="card-header">
            <span>充电站总数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ statistics.stationCount }}</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div class="card-header">
            <span>充电桩总数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ statistics.chargerCount }}</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div class="card-header">
            <span>今日订单数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ statistics.orderCount }}</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div class="card-header">
            <span>用户总数</span>
          </div>
          <div class="card-body">
            <span class="number">{{ statistics.userCount }}</span>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.dashboard-container {
  padding: 20px;
}
.card-header {
  font-size: 16px;
  color: #666;
}
.card-body {
  margin-top: 20px;
}
.number {
  font-size: 24px;
  font-weight: bold;
  color: #409EFF;
}
</style>

<script>
import axios from 'axios'

export default {
  name: 'DashboardPage',
  data() {
    return {
      statistics: {
        stationCount: 0,
        chargerCount: 0,
        orderCount: 0,
        userCount: 0
      }
    }
  },
  created() {
    this.fetchStatistics()
  },
  methods: {
    async fetchStatistics() {
      try {
        const [
          orderCountResponse,
          { data: chargerData },
          { data: stationData },
          { data: userData }
        ] = await Promise.all([
          axios.get('/api/orders/count'),
          axios.get('/api/chargers/count'),
          axios.get('/api/stations/count'),
          axios.get('/api/users/count')
        ])

        this.statistics = {
          orderCount: orderCountResponse.data || 0,
          chargerCount: chargerData.chargerCount || 0,
          stationCount: stationData.stationCount || 0,
          userCount: userData.userCount || 0
        }

        console.log('Order count response:', orderCountResponse)
      } catch (error) {
        this.$message.error('获取统计数据失败')
        console.error('API Error:', error)
      }
    }
  }
}
</script>

