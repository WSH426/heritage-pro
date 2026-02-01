import { createRouter, createWebHistory } from 'vue-router'
import store from '@/store'
import { getToken } from '@/utils/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/user/dashboard',
    children: []
  },
  // 普通用户路由
  {
    path: '/user',
    component: () => import('@/layout/index.vue'),
    meta: { roles: ['user'] },
    children: [
      {
        path: 'dashboard',
        name: 'UserDashboard',
        component: () => import('@/views/user/Dashboard.vue'),
        meta: { title: '首页', icon: 'home' }
      },
      {
        path: 'profile',
        name: 'UserProfile',
        component: () => import('@/views/user/Profile.vue'),
        meta: { title: '个人信息', icon: 'user' }
      },
      {
        path: 'my-resources',
        name: 'MyResources',
        component: () => import('@/views/user/MyResources.vue'),
        meta: { title: '我的资源', icon: 'files' }
      }
    ]
  },
  // 非遗业务路由 (User 可访问)
  {
    path: '/heritage',
    component: () => import('@/layout/index.vue'),
    meta: { roles: ['user'] },
    children: [
      {
        path: 'list',
        name: 'HeritageList',
        component: () => import('@/views/heritage/HeritageList.vue'),
        meta: { title: '非遗项目', icon: 'list' }
      },
      {
        path: 'detail/:id',
        name: 'HeritageDetail',
        component: () => import('@/views/heritage/HeritageDetail.vue'),
        meta: { title: '非遗详情', activeMenu: '/heritage/list' },
        hidden: true
      }
    ]
  },
  // 管理员路由
  {
    path: '/admin',
    component: () => import('@/layout/index.vue'),
    meta: { roles: ['admin', 'user'] },
    children: [
      {
        path: 'heritages',
        name: 'HeritageManage',
        component: () => import('@/views/admin/HeritageManage.vue'),
        meta: { title: '非遗管理', icon: 'management' }
      },
      {
        path: 'artists',
        name: 'ArtistManage',
        component: () => import('@/views/admin/ArtistManage.vue'),
        meta: { title: '传承人管理', icon: 'peoples' }
      },
      {
        path: 'resources',
        name: 'ResourceManage',
        component: () => import('@/views/admin/ResourceManage.vue'),
        meta: { title: '资源管理', icon: 'folder' }
      },
      {
        path: 'users',
        name: 'UserManage',
        component: () => import('@/views/admin/UserManage.vue'),
        meta: { title: '用户管理', icon: 'user-solid' }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/user/dashboard'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

const whiteList = ['/login', '/register']

router.beforeEach(async (to, from, next) => {
  const hasToken = getToken()

  if (hasToken) {
    if (to.path === '/login') {
      next({ path: '/' })
    } else {
      const hasRoles = store.state.user.roles && store.state.user.roles.length > 0
      if (hasRoles) {
        next()
      } else {
        try {
          const { roles } = await store.dispatch('user/getInfo')
          
          // 简单的权限判断
          if (to.meta.roles && !to.meta.roles.some(role => roles.includes(role))) {
             // 如果是 admin 去 user 页面，或者 user 去 admin 页面，做个简单重定向
             if (roles.includes('admin')) {
               next('/admin/heritages')
             } else {
               next('/user/dashboard')
             }
          } else {
            next()
          }
        } catch (error) {
          await store.dispatch('user/resetToken')
          next(`/login?redirect=${to.path}`)
        }
      }
    }
  } else {
    if (whiteList.indexOf(to.path) !== -1) {
      next()
    } else {
      next(`/login?redirect=${to.path}`)
    }
  }
})

export default router
