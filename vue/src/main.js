import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import './assets/css/global.css'

import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
Vue.use(ElementUI)

import request from "./util/request"
Vue.prototype.$request = request

Vue.config.productionTip = false

// 路由守卫
router.beforeEach((to, from, next) => {
  // 获取token
  store.commit('getToken')
  const token = store.state.user.token
  
  // 如果是登录页面或注册页面，直接放行
  if (to.name === 'login' || to.name === 'register') {
    if (token && to.name === 'login') {
      next({ name: 'emp' })
    } else {
      next()
    }
    return
  }
  
  // 非登录和注册页面，检查token
  if (!token) {
    // 避免重复提示
    if (!from.name) {
      ElementUI.Message.warning('请先登录')
    }
    next({ name: 'login' })
    return
  }
  
  next()
})

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
