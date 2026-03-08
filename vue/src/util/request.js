import axios from 'axios'
import store from "../store"
import router from "../router"
import { Message } from 'element-ui'

// 创建axios实例
const request = axios.create({
    // `baseURL` 将自动加在 `url` 前面，除非 `url` 是一个绝对 URL。
    // 它可以通过设置一个 `baseURL` 便于为 axios 实例的方法传递相对 URL
    baseURL: 'http://localhost:8089',  // 注意！！ 这里是全局统一加上了 '/api' 前缀，也就是说所有接口都会加上'/api'前缀在，页面里面写接口的时候就不要加 '/api'了，否则会出现2个'/api'，类似 '/api/api/user'这样的报错，切记！！！
    // `timeout` 指定请求超时的毫秒数(0 表示无超时时间)
    // 如果请求花费了超过 `timeout` 的时间，请求将被中断
    timeout: 5000
})

// 请求拦截器
// 可以自请求发送前对请求做一些处理
// 比如统一加token，对请求参数统一加密
request.interceptors.request.use(
    config => {
        config.headers['Content-Type'] = 'application/json;charset=utf-8'
    store.commit('getToken')
        const token = store.state.user.token
        if (token) {
            config.headers['token'] = token
        }
    return config
    },
    error => {
        console.error('请求错误:', error)
    return Promise.reject(error)
    }
)

// 响应拦截器
// 可以在接口响应后统一处理结果
request.interceptors.response.use(
    response => {
        const res = response.data

        // 如果是返回的文件
        //Blob(Binary long Object)是二进制长对象的意思,Blob通常用于存储大文件,典型的Blob内容是一张图片或者一个声音文件
        if (response.config.responseType === 'blob') {
            return res
        }

        // 兼容服务端返回的字符串数据
        if (typeof res === 'string') {
            return res ? JSON.parse(res) : res
        }

        // 处理token过期
        if (res.status === 401) {
            Message.error('登录已过期，请重新登录')
            store.commit('clearToken')
            store.commit('clearUserInfo')
            router.push({ name: 'login' })
            return Promise.reject(new Error('登录已过期'))
        }

        return res
    },
    error => {
        console.error('响应错误:', error)
        // 处理网络错误
        if (!error.response) {
            Message.error('网络连接失败，请检查网络设置')
            return Promise.reject(error)
        }
        
        // 处理HTTP错误
        const status = error.response.status
        switch (status) {
            case 400:
                Message.error('请求参数错误')
                break
            case 403:
                Message.error('没有权限访问')
                break
            case 404:
                Message.error('请求的资源不存在')
                break
            case 500:
                Message.error('服务器内部错误')
                break
            default:
                Message.error(`请求失败: ${status}`)
        }
        
        return Promise.reject(error)
    }
)

export default request
