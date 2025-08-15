import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询组考列表
export function getList(query) {
  return getRequest('/st/groupexam/getPage', query)
}

// 添加组考信息
export function addgroupexam(query) {
  return post('/st/groupexam/add', query)
}
// --根据ID查询组考信息
export function getById(id) {
  return getRequest('/st/groupexam/getById/' + id, id)
}
// 编辑组考信息
export function editgroupexam(query) {
  return post('/st/groupexam/edit', query)
}
// --根据id删除组考信息
export function delAllByIds(id) {
  return deleteRequest('/st/groupexam/delAllByIds/' + id, id)
}

