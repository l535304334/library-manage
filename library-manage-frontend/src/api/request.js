import axios from 'axios'

const request = axios.create({
    baseURL: '/',
    timeout: 10000
})

// 响应拦截器：统一处理返回结果
request.interceptors.response.use(
    response => {
        const res = response.data
        if (res.code === 200) {
            return res
        } else {
            console.error('请求失败：', res.msg)
            return Promise.reject(new Error(res.msg || '请求失败'))
        }
    },
    error => {
        console.error('网络错误：', error.message)
        return Promise.reject(error)
    }
)

export default request
