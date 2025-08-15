import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getList(query) {
  return getRequest('/st/resources/getPage', query)
}

// 添加信息 
export function addResources(query) {
  return post('/st/resources/add', query)
}

// --根据ID查询信息
export function getResources(id) {
  return getRequest('/st/resources/getById/' + id, id)
}
// 编辑信息
export function editResources(query) {
  return post('/st/resources/edit', query)
}
 // --根据id删除信息
export function delResources(id) {
  return deleteRequest('/st/resources/delAllByIds/' + id, id)
}