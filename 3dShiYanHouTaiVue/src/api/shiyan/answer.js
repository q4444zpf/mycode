import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/answer/getPage', query)
}

// 添加班级信息 
export function addanswer(query) {
  return post('/st/answer/add', query)
}
// --根据ID查询班级信息
export function getanswer(id) {
  return getRequest('/st/answer/getById/' + id, id)
}
// 编辑班级信息
export function editanswer(query) {
  return post('/st/answer/edit', query)
}
// --根据id删除班级信息
export function delanswer(id) {
  return deleteRequest('/st/answer/delAllByIds/' + id, id)
}

