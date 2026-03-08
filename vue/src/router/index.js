import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'login',
    component: () => import('../views/Login.vue'),
    meta:{
      title:"登录"
    }
  },
  {
    path: '/register',
    name: 'register',
    component: () => import('../views/Register.vue'),
    meta:{
      title:"注册"
    }
  },
  {
    path: '/',
    name: 'main',
    component: () => import('../views/Home'),
    redirect: '/emp',
    children:[
      {
        path:'/emp',
        name:'emp',
        component: () => import('../views/Emp')
      },
      {
        path:'/dept',
        name:'dept',
        component: () => import('../views/Dept')
      },
      {
        path:'/device',
        name:'device',
        component: () => import('../views/Device')
      },
      // 新增可视化路由
      {
        path:'/visualization',
        name:'visualization',
        component: () => import('../views/Visualization.vue')
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
