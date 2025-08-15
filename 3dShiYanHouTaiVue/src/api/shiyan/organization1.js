import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getOrganizationList(query) {
  return getRequest('/server/organization/getPage', query)
}

// 添加信息
export function addOrganization(query) {
  return post('/server/organization/add', query)
}
// --根据ID查询信息
export function getOrganizationById(id) {
  return getRequest('/server/organization/getById/' + id, id)
}
// 编辑信息
export function editOrganization(query) {
  return post('/server/organization/edit', query)
}
// --根据id删除信息
export function delOrganization(id) {
  return deleteRequest('/server/organization/delAllByIds/' + id, id)
}

// 院
export function GetYuanById() {
  return getRequest('/server/organization/getYuanById')
}
// 系
export function Getxis(id) {
  return getRequest('/server/organization/getxis/' + id, id)
}
// 专业
export function Getzhuanyes(id) {
  return getRequest('/server/organization/getzhuanyes/' + id, id)
}
