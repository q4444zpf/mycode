import { post, getRequest, deleteRequest } from '@/utils/axios'
// 查询列表
export function getGoodList(query) {
  return getRequest('/jfsc/good/getList', query)
}

// 查询翻页
export function getGoodPageList(query) {
  return getRequest('/jfsc/good/getPage', query)
}

// 添加
export function addGood(query) {
  return post('/jfsc/good/add', query)
}
// --根据ID查询
export function getGood(id) {
  return getRequest('/jfsc/good/get/' + id, id)
}
// 编辑
export function editGood(query) {
  return post('/jfsc/good/edit', query)
}
// --根据id删除
export function delGood(ids) {
  return deleteRequest('/jfsc/good/delAllByIds/' + ids, ids)
}
// 上架、下架
export function upAndDown(query) {
  return post('/jfsc/good/upAndDown', query)
}

