import request from '@/utils/request'
import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'

export function getMenuList(query) {
  return request({
    url: '/sys/permission/getMenuList',
    method: 'get'
  })
}

export function findButtonByUserId(path) {
  var data = { path: path }
  return post('/sys/permission/findButtonByUserId', data)
}

