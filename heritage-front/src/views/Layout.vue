<template>
  <el-container class="layout-container">
    <el-aside width="200px">
      <el-menu
        router
        :default-active="activeMenu"
        background-color="#304156"
        text-color="#fff"
        active-text-color="#409EFF">
        <!-- 只有管理员可以看到首页 -->
        <el-menu-item v-if="isAdmin" index="/dashboard">
          <i class="el-icon-menu"></i>
          <span>首页</span>
        </el-menu-item>
        
        <!-- 管理员菜单项 -->
        <template v-if="isAdmin">
          <el-menu-item index="/stations">
            <i class="el-icon-location"></i>
            <span>充电站管理</span>
          </el-menu-item>
          <el-menu-item index="/monitor">
            <i class="el-icon-s-platform"></i>
            <span>充电桩监控</span>
          </el-menu-item>
          <el-menu-item index="/orders">
            <i class="el-icon-s-order"></i>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/users">
            <i class="el-icon-user"></i>
            <span>用户管理</span>
          </el-menu-item>
        </template>

        <!-- 普通用户菜单项 -->
        <template v-else>
          <el-menu-item index="/charging/start">
            <i class="el-icon-s-promotion"></i>
            <span>开始充电</span>
          </el-menu-item>
          <el-menu-item index="/charging/orders">
            <i class="el-icon-s-order"></i>
            <span>我的订单</span>
          </el-menu-item>
        </template>
      </el-menu>
    </el-aside>
    
    <el-container>
      <el-header>
        <div class="header-left">
          <i class="el-icon-s-fold"></i>
          <span>充电桩管理系统</span>
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info">
              {{ username }} <i class="el-icon-arrow-down"></i>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item>个人信息</el-dropdown-item>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      
      <el-main>
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import { computed } from 'vue'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'

export default {
  name: 'LayoutPage',
  setup() {
    const store = useStore()
    const router = useRouter()

    const isAdmin = computed(() => store.state.user.type === 2)
    const username = computed(() => store.state.user.name)
    const activeMenu = computed(() => router.currentRoute.value.path)

    const handleLogout = () => {
      store.dispatch('user/logout')
      router.push('/login')
      ElMessage.success('已退出登录')
    }

    return {
      isAdmin,
      username,
      activeMenu,
      handleLogout
    }
  }
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}
.el-header {
  background: #fff;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 1px 4px rgba(0,21,41,.08);
}
.header-left {
  display: flex;
  align-items: center;
}
.header-left i {
  font-size: 20px;
  margin-right: 10px;
}
.user-info {
  cursor: pointer;
}
</style>