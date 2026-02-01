<template>
  <el-container class="app-wrapper">
    <el-aside width="220px" style="background-color: #304156;">
      <div class="sidebar-logo">
        <h3 style="color: #fff; text-align: center; padding: 20px 0;">非遗数字平台</h3>
      </div>
      <el-menu
        :default-active="$route.path"
        router
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#C3272B"
        class="el-menu-vertical"
      >
        <!-- 普通用户菜单 -->
        <template v-if="userRoles.includes('user')">
          <el-menu-item index="/user/dashboard">
            <el-icon><HomeFilled /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/heritage/list">
            <el-icon><Collection /></el-icon>
            <span>非遗项目</span>
          </el-menu-item>
          <el-menu-item index="/user/my-resources">
            <el-icon><Files /></el-icon>
            <span>我的资源</span>
          </el-menu-item>
          <el-menu-item index="/user/profile">
            <el-icon><User /></el-icon>
            <span>个人中心</span>
          </el-menu-item>
        </template>

        <!-- 管理员菜单 -->
        <template v-if="userRoles.includes('admin')">
          <el-menu-item index="/admin/heritages">
            <el-icon><CollectionTag /></el-icon>
            <span>非遗项目管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/artists">
            <el-icon><Avatar /></el-icon>
            <span>传承人管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/resources">
            <el-icon><FolderOpened /></el-icon>
            <span>资源审核</span>
          </el-menu-item>
          <el-menu-item index="/admin/users">
            <el-icon><UserFilled /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </template>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header style="background-color: #fff; border-bottom: 1px solid #dcdfe6; display: flex; align-items: center; justify-content: space-between;">
        <div class="breadcrumb">
          <!-- 面包屑占位 -->
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info" style="cursor: pointer; color: #333;">
              {{ userName }} <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="$router.push('/user/profile')">
                  个人信息
                </el-dropdown-item>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main style="background-color: #f9f6f0;">
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import { computed } from 'vue'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'
import {
  HomeFilled,
  Collection,
  Files,
  User,
  CollectionTag,
  Avatar,
  FolderOpened,
  UserFilled,
  ArrowDown
} from '@element-plus/icons-vue'

export default {
  name: 'Layout',
  components: {
    HomeFilled,
    Collection,
    Files,
    User,
    CollectionTag,
    Avatar,
    FolderOpened,
    UserFilled,
    ArrowDown
  },
  setup() {
    const store = useStore()
    const router = useRouter()

    const userRoles = computed(() => store.state.user.roles)
    const userName = computed(() => store.state.user.name)

    const handleLogout = async () => {
      await store.dispatch('user/logout')
      router.push('/login')
    }

    return {
      userRoles,
      userName,
      handleLogout
    }
  }
}
</script>

<style scoped>
.app-wrapper {
  height: 100vh;
}
.el-menu-vertical {
  border-right: none;
}
</style>
