import request from '@/utils/request'
import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'

export function login(data) {
  var params = {
    username: data.username,
    password: data.password,
    saveLogin: data.saveLogin
  }
  console.log('params:' + JSON.stringify(params))
  //   return post('/sys/user/login', params)

  return request({
    url: '/sys/user/login',
    method: 'post',
    params: params
  })
}

export function getUserInfo() {
  return request({
    url: '/sys/user/getCurrentUserInfo',
    method: 'get'
  })
}

export function logout() {
  console.log('开始退出')

  return request({
    url: '/sys/user/logout',
    method: 'post'
  })
}
