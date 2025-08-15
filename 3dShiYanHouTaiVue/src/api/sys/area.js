import { getRequest, postRequest, deleteRequest } from '@/utils/axios'

// --获取用户页面菜单数据
export function getProvince(query) {
  return getRequest('/sys/area/getProvince', query)
}

export function getChildren(query) {
  return getRequest('/sys/area/getChildren/' + query, query)
}
