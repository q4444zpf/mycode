import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'

// --获取用户页面菜单数据
export function getMenuList(query) {
  return getRequest('/sys/permission/getMenuList', query)
}

// --获取权限菜单树
export function getMenuAllList(query) {
  return getRequest('/sys/permission/getAllList', query)
}

// --搜索菜单
export function searchPermissionList(query) {
  return getRequest('/sys/permission/search', query)
}

// --根据路径获取当前页面按钮访问权限
export function findButtonByUserId(id) {
  return postRequest('/sys/permission/findButtonByUserId', query)
}

// --添加
export function addMeun(query) {
  return postRequest('/sys/permission/add', query)
}

// --修改
export function editMeun(query) {
  return postRequest('/sys/permission/edit', query)
}

// --根据id删除
export function delMeunByIds(ids) {
  return deleteRequest('/sys/permission/delByIds/' + ids, ids)
}

// 获取全部权限数据
export const getAllPermissionList = params => {
  return getRequest('/sys/permission/getAllList', params)
}
// 添加权限
export const addPermission = params => {
  return post('/sys/permission/add', params)
}
// 编辑权限
export const editPermission = params => {
  return post('/sys/permission/edit', params)
}
// 删除权限
export const deletePermission = (ids, params) => {
  return deleteRequest(`/sys/permission/delByIds/${ids}`, params)
}
// 搜索权限
export const searchPermission = params => {
  return getRequest('/sys/permission/search', params)
}

