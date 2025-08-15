import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/article/getPage', query)
}

// 添加班级信息 
export function addArticle(query) {
  return post('/st/article/add', query)
}
// --根据ID查询班级信息
export function getArticle(id) {
  return getRequest('/st/article/getById/' + id, id)
}
// 编辑班级信息
export function editArticle(query) {
  return post('/st/article/edit', query)
}
// --根据id删除班级信息
export function delArticle(id) {
  return deleteRequest('/st/article/delAllByIds/' + id, id)
}