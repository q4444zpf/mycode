import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询
export function getList(query) {
  return getRequest('/st/chapter/getPage', query)
}

// 添加信息
export function addChapter(query) {
  return post('/st/chapter/add', query)
}
// 删除
export function delShanChu(id) {
  return deleteRequest('/st/chapter/delAllByIds/' + id, id)
}
// 查看
export function getChaKan(id) {
  return getRequest('/st/chapter/getById/' + id, id)
}
// 修改数据
export function editXiuGai(query) {
  return post('/st/chapter/edit', query)
}
//章节
export function getChapters(query) {
  return post('/st/chapter/getChapters', query)
}
