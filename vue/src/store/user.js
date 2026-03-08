import Cookie from 'js-cookie'
import request from '../util/request'

export default {
    state: {
        token: '',
        userInfo: {
            id: null,
            username: null,
            phone: null,
            accesslevel: null,
            job: null,
            deptno: null
        }
    },
    getters: {
        isAdmin: state => state.userInfo.accesslevel === 1 || state.userInfo.username === 'admin'
    },
    mutations: {
        setToken(state, val) {
            if (!val) return
            state.token = val
            Cookie.set('token', val, { expires: 7 }) // token有效期7天
        },
        clearToken(state) {
            state.token = ''
            Cookie.remove('token')
        },
        getToken(state) {
            if (!state.token) {
                state.token = Cookie.get('token')
            }
        },
        setUserInfo(state, info) {
            if (!info) return
            const { id, username, phone, accesslevel, job, deptno } = info
            state.userInfo = {
                id: id || null,
                username: username || null,
                phone: phone || null,
                accesslevel: accesslevel || null,
                job: job || null,
                deptno: deptno || null
            }
            // 保存用户信息到localStorage
            localStorage.setItem('userInfo', JSON.stringify(state.userInfo))
        },
        clearUserInfo(state) {
            state.userInfo = {
                id: null,
                username: null,
                phone: null,
                accesslevel: null,
                job: null,
                deptno: null
            }
            localStorage.removeItem('userInfo')
        },
        // 从localStorage恢复用户信息
        restoreUserInfo(state) {
            const userInfo = localStorage.getItem('userInfo')
            if (userInfo) {
                state.userInfo = JSON.parse(userInfo)
            }
        }
    },
    actions: {
        // 获取用户信息
        async getUserInfo({ commit }) {
            try {
                const response = await request.post('/emp/userinfo')
                if (response.status === 0 && response.data) {
                    commit('setUserInfo', response.data)
                    return response.data
                }
                return null
            } catch (error) {
                console.error('获取用户信息失败:', error)
                return null
            }
        },
        // 登出操作
        logout({ commit }) {
            commit('clearToken')
            commit('clearUserInfo')
        },
        // 初始化用户状态
        async initUserState({ commit, dispatch }) {
            commit('getToken')
            if (Cookie.get('token')) {
                await dispatch('getUserInfo')
            }
        }
    }
}
