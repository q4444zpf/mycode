import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getList(query) {
  return getRequest('/st/term/getPage', query)
}

// 添加学期信息
export function addTerm(query) {
  // console.log(JSON.stringify, query)
  return post('/st/term/add', query)
}
// --根据ID查询学期信息
export function getTerm(id) {
  return getRequest('/st/term/getById/' + id, id)
}
// 编辑学期信息
export function editTerm(query) {
  return post('/st/term/edit', query)
}
// --根据id删除学期信息
export function delTerm(id) {
  return deleteRequest('/st/term/delAllByIds/' + id, id)
}

//查询学期
export function getTerms() {
  return getRequest('/st/term/getTerms')
}