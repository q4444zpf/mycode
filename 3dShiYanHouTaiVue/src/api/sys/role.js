import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'

// --查询列表
export function getRolePageList(query) {
  return getRequest('/sys/role/getPage', query)
}

// --根据id查询实体
export function getRole(id) {
  return getRequest('/sys/role/get/' + id, id)
}

// --添加
export function addRole(query) {
  return post('/sys/role/save', query)
}

// --修改
export function editRole(query) {
  return post('/sys/role/edit', query)
}

// --根据id删除
export function delRoleByIds(ids) {
  return deleteRequest('/sys/role/delByIds/' + ids, ids)
}

// --查询是否存在
export function Roleexist(query) {
  return post('/sys/role/exist', query)
}

export const getAllRoleList = params => {
  return getRequest('/sys/role/getAllList', params)
}

export const getListByType = params => {
  return getRequest('/sys/role/getListByType', params)
}
