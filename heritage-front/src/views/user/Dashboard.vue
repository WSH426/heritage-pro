<template>
  <div class="user-dashboard">
    <div class="welcome-banner">
      <h2>欢迎来到非遗数字平台</h2>
      <p>探索中华文化的瑰宝</p>
    </div>

    <div class="section-title">最新非遗项目</div>
    <div class="heritage-grid">
      <el-card 
        v-for="item in list" 
        :key="item.heritage_id" 
        class="heritage-card" 
        shadow="hover"
        @click="$router.push(`/heritage/detail/${item.heritage_id}`)"
      >
        <template #header>
          <div class="card-header">
            <span>{{ item.heritage_name }}</span>
            <el-tag size="small">{{ item.heritage_type }}</el-tag>
          </div>
        </template>
        <div class="card-desc">{{ item.description }}</div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getHeritages } from '@/api/heritage'

const list = ref([])

const fetchList = async () => {
  try {
    const res = await getHeritages({ page: 1, limit: 6 })
    const data = res.data || res
    list.value = Array.isArray(data) ? data : (data.records || [])
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.user-dashboard {
  padding: 20px;
}
.welcome-banner {
  background-color: #C3272B;
  color: white;
  padding: 40px;
  border-radius: 8px;
  margin-bottom: 30px;
  text-align: center;
}
.section-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #333;
  border-left: 4px solid #C3272B;
  padding-left: 10px;
}
.heritage-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}
.heritage-card {
  cursor: pointer;
  transition: transform 0.2s;
}
.heritage-card:hover {
  transform: translateY(-5px);
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.card-desc {
  color: #666;
  font-size: 14px;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>
