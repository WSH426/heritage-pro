<template>
  <div class="detail-container" v-if="heritage">
    <el-page-header @back="$router.back()" :content="heritage.heritage_name" class="page-header" />
    
    <div class="content-wrapper">
      <el-card class="info-card">
        <template #header>
          <div class="card-header">
            <span>基本信息</span>
            <el-tag type="danger">{{ heritage.heritage_type }}</el-tag>
          </div>
        </template>
        <div class="info-item">
          <label>所在地区：</label>
          <span>{{ heritage.province }} {{ heritage.city }} {{ heritage.district }}</span>
        </div>
        <div class="info-item desc">
          <label>项目介绍：</label>
          <p>{{ heritage.description }}</p>
        </div>
      </el-card>

      <el-card class="info-card" style="margin-top: 20px;">
        <template #header>
          <div class="card-header">
            <span>相关传承人</span>
          </div>
        </template>
        <el-table :data="artists" stripe>
          <el-table-column prop="artist_name" label="姓名" width="120" />
          <el-table-column prop="introduction" label="简介" />
        </el-table>
      </el-card>

      <el-card class="info-card" style="margin-top: 20px;">
        <template #header>
          <div class="card-header">
            <span>数字化资源</span>
          </div>
        </template>
        <el-table :data="resources" stripe>
          <el-table-column prop="title" label="资源名称" />
          <el-table-column prop="resource_type" label="类型" width="100" />
          <el-table-column label="操作" width="200">
            <template #default="scope">
              <el-button size="small" @click="handleView(scope.row)">浏览</el-button>
              <el-button size="small" type="primary" @click="handleDownload(scope.row)">下载</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getHeritageById } from '@/api/heritage'
import { getArtistByHeritage } from '@/api/artist'
import { getResources, viewResource, downloadResource } from '@/api/resource'
import { ElMessage } from 'element-plus'

const route = useRoute()
const heritage = ref(null)
const artists = ref([])
const resources = ref([])

const id = route.params.id

const fetchData = async () => {
  try {
    // 获取详情
    const hRes = await getHeritageById(id)
    heritage.value = hRes.data || hRes

    // 获取传承人
    const aRes = await getArtistByHeritage(id)
    const aData = aRes.data || aRes
    artists.value = Array.isArray(aData) ? aData : (aData.records || [])

    // 获取资源 (假设接口支持 heritageId 过滤)
    const rRes = await getResources({ heritageId: id, shareStatus: 1 })
    const rData = rRes.data || rRes
    resources.value = Array.isArray(rData) ? rData : (rData.records || [])
  } catch (error) {
    console.error(error)
    ElMessage.error('获取数据失败')
  }
}

const handleView = async (row) => {
  await viewResource(row.resource_id)
  window.open(row.file_url, '_blank')
}

const handleDownload = async (row) => {
  await downloadResource(row.resource_id)
  window.open(row.file_url, '_blank')
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.detail-container {
  padding: 20px;
}
.page-header {
  margin-bottom: 20px;
}
.content-wrapper {
  max-width: 1000px;
  margin: 0 auto;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
.info-item {
  margin-bottom: 15px;
}
.info-item label {
  font-weight: bold;
  margin-right: 10px;
  color: #666;
}
.info-item.desc p {
  margin-top: 10px;
  line-height: 1.6;
  color: #333;
}
</style>
