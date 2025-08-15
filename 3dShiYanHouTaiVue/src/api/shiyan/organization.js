import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getList(query) {
  return getRequest('/st/organization/getPage', query)
}

// 添加信息
export function addOrganization(query) {
  return post('/st/organization/add', query)
}
// --根据ID查询信息
export function getOrganization(id) {
  return getRequest('/st/organization/getById/' + id, id)
}
// 编辑信息
export function editOrganization(query) {
  return post('/st/organization/edit', query)
}
// --根据id删除信息
export function delOrganization(id) {
  return deleteRequest('/st/organization/delAllByIds/' + id, id)
}

// 院
export function GetYuanById() {
  return getRequest('/st/organization/getYuanById')
}
// 系
export function Getxis(id) {
  return getRequest('/st/organization/getxis/' + id, id)
}
// 专业
export function Getzhuanyes(id) {
  return getRequest('/st/organization/getzhuanyes/' + id, id)
}
