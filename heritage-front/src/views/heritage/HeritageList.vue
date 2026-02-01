<template>
  <div class="heritage-list-container">
    <div class="search-bar">
      <el-input v-model="query.name" placeholder="搜索非遗项目..." style="width: 300px; margin-right: 10px;" />
      <el-button type="primary" @click="handleSearch">搜索</el-button>
    </div>

    <div class="heritage-grid" v-loading="loading">
      <el-card 
        v-for="item in list" 
        :key="item.heritage_id" 
        class="heritage-card" 
        shadow="hover"
        @click="goToDetail(item.heritage_id)"
      >
        <div class="card-content">
          <h3>{{ item.heritage_name }}</h3>
          <el-tag size="small" type="danger" effect="plain">{{ item.heritage_type }}</el-tag>
          <p class="location"><el-icon><Location /></el-icon> {{ item.province }} {{ item.city }}</p>
          <p class="desc">{{ item.description }}</p>
        </div>
      </el-card>
    </div>

    <el-pagination
      background
      layout="prev, pager, next"
      :total="total"
      :page-size="query.limit"
      @current-change="handlePageChange"
      class="pagination"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getHeritages } from '@/api/heritage'
import { Location } from '@element-plus/icons-vue'

const router = useRouter()
const list = ref([])
const total = ref(0)
const loading = ref(false)

const query = reactive({
  page: 1,
  limit: 12,
  name: ''
})

const fetchList = async () => {
  loading.value = true
  try {
    const res = await getHeritages(query)
    const data = res.data || res
    if (Array.isArray(data)) {
        list.value = data
        total.value = data.length
    } else {
        list.value = data.records || data.list || []
        total.value = data.total || 0
    }
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  query.page = 1
  fetchList()
}

const handlePageChange = (page) => {
  query.page = page
  fetchList()
}

const goToDetail = (id) => {
  router.push(`/heritage/detail/${id}`)
}

onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.heritage-list-container {
  padding: 20px;
}
.search-bar {
  margin-bottom: 30px;
  text-align: center;
}
.heritage-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  min-height: 200px;
}
.heritage-card {
  cursor: pointer;
  transition: all 0.3s;
  height: 100%;
}
.heritage-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}
.card-content h3 {
  margin: 0 0 10px 0;
  color: #333;
}
.location {
  color: #999;
  font-size: 13px;
  margin: 10px 0;
}
.desc {
  color: #666;
  font-size: 14px;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
  line-height: 1.5;
}
.pagination {
  margin-top: 30px;
  text-align: center;
}
</style>
