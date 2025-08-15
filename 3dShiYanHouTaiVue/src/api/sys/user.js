// 统一请求路径前缀在libs/axios.js中修改
import { getRequest, post } from '@/utils/axios'
// 用户搜索
export const loadUserListWithSelect = (key, params) => {
  return getRequest(`/sys/user/search/${key}`, params)
}

// 用户搜索
export const loadUserSearchAll = (key, params) => {
  return getRequest(`/sys/user/searchAll/${key}`, params)
}

// 用户搜索
export const searchByKenAndDepartment = (params) => {
  return getRequest(`/sys/user/searchByKenAndDepartment`, params)
}

// 根据指定机构出所有社区管理员
export const getCommunityManagerByOrganizationId = (organizationId) => {
  return getRequest(`/sys/user/getCommunityManagerByOrganizationId/${organizationId}`, {})
}
// 编辑
export function getteachers(user) {
  return post('/sys/user/getteachers', user)
}
export function HuiZongPage(query) {
  return getRequest('/sys/user/HuiZongPage', query)
}
export function szHuiZongs(query) {
  return getRequest('/sys/user/HuiZongs', query)
}

