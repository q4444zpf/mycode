import { post, getRequest, deleteRequest } from '@/utils/axios'
// 查询列表
export function getGoodCategoryList(query) {
  return getRequest('/jfsc/good-category/getList', query)
}

// 查询翻页
export function getGoodCategoryPageList(query) {
  return getRequest('/jfsc/good-category/getPage', query)
}

// 添加文章
export function addGoodCategory(query) {
  return post('/jfsc/good-category/add', query)
}
// --根据ID查询文章信息
export function getGoodCategory(id) {
  return getRequest('/jfsc/good-category/get/' + id, id)
}
// 编辑文章
export function editGoodCategory(query) {
  return post('/jfsc/good-category/edit', query)
}
// --根据id删除
export function delGoodCategory(ids) {
  return deleteRequest('/jfsc/good-category/delAllByIds/' + ids, ids)
}
