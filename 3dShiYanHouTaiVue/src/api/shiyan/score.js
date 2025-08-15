import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getscoreList(query) {
  return getRequest('/st/score/getPage', query)
}

// 添加互动信息
export function addscore(query) {
  // console.log(JSON.stringify, query)
  return post('/st/score/add', query)
}
// --根据ID查询互动信息
export function getscore(id) {
  return getRequest('/st/score/getById/' + id, id)
}
// 编辑互动信息
export function editscore(query) {
  return post('/st/score/edit', query)
}
// --根据id删除互动信息
export function delscore(id) {
  return deleteRequest('/st/score/delAllByIds/' + id, id)
}

// 查询互动
export function getScores(query) {
  return post('/st/score/getScores', query)
}
