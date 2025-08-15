import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/notice/getPage', query)
}

// 添加班级信息
export function addNotice(query) {
  return post('/st/notice/add', query)
}
// --根据ID查询班级信息
export function getNotice(id) {
  return getRequest('/st/notice/getById/' + id, id)
}
// 编辑班级信息
export function editNotice(query) {
  return post('/st/notice/edit', query)
}
// --根据id删除班级信息
export function delNotice(id) {
  return deleteRequest('/st/notice/delAllByIds/' + id, id)
}