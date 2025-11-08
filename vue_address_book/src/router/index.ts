import { createRouter, createWebHistory, RouteRecordRaw } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import Layout from '../layout/Layout.vue'

const routes: Array<RouteRecordRaw> = [
  {
    path: '/',
    name: '首页',
    redirect: '/login' // 直接重定向到登录页面
  },
  {
    path: '/back',
    name: '后台首页',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: '/user',
        name: '用户管理',
        component: () => import('@/views/sys/user/SysUserView.vue')
      },
      {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('@/views/DashboardView.vue')
      },
      {
        path: '/userInfo',
        name: '个人信息',
        component: () => import('@/views/sys/user/SysUserInfoView.vue')
      },
      {
        path: '/sys/menu',
        name: '菜单管理',
        component: () => import('@/views/sys/munu/SysMenuView.vue')
      },
      {
        path: '/sys/role',
        name: '角色管理',
        component: () => import('@/views/sys/role/SysRoleView.vue')
      },
      {
        path: '/sys/log',
        name: '日志管理',
        component: () => import('@/views/sys/log/SysLogView.vue')
      },
      {
        path: '/sys/file',
        name: '文件管理',
        component: () => import('@/views/sys/file/SysFileView.vue')
      },
      {
        path: '/sys/user/admin',
        name: '管理员管理',
        component: () => import('@/views/sys/user/SysUserAdminView.vue')
      },
      {
        path: '/sys/user/staff',
        name: '员工管理',
        component: () => import('@/views/sys/user/SysUserStaffView.vue')
      },
      {
        path: '/h/user',
        name: '前台用户管理',
        component: () => import('@/views/h/user/HUserView.vue')
      },

    ]
  },
  {
    path: '/about',
    name: 'about',
    component: () => import(/* webpackChunkName: "about" */ '../views/AboutView.vue')
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/sys/user/Login.vue')
  },
  {
    // 404页面配置
    path: "/:pathMatch(.*)",
    name: "NotFound",
    component: () => import("@/views/error/NotFound.vue"),
  }

]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
