import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getcommentList(query) {
  return getRequest('/st/comment/getPage', query)
}

// 添加互动信息
export function addcomment(query) {
  // console.log(JSON.stringify, query)
  return post('/st/comment/add', query)
}
// --根据ID查询互动信息
export function getcomment(id) {
  return getRequest('/st/comment/getById/' + id, id)
}
// 编辑互动信息
export function editcomment(query) {
  return post('/st/comment/edit', query)
}
// --根据id删除互动信息
export function delcomment(id) {
  return deleteRequest('/st/comment/delAllByIds/' + id, id)
}

// 查询互动
export function getcomments(query) {
  return post('/st/comment/getComments', query)
}
