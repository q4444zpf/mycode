import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询翻页
export function getLingqujiJiLuPageList(query) {
  return getRequest('/jfsc/lingqujilu/getPage', query)
}

// 添加文章
export function addLingqujiJiLu(query) {
  return post('/jfsc/lingqujilu/add', query)
}

// --根据ID查询文章信息
export function getLingqujiJiLu(id) {
  return getRequest('/jfsc/lingqujilu/get/' + id, id)
}

// 编辑文章
export function editLingqujiJiLu(query) {
  return post('/jfsc/lingqujilu/edit', query)
}

// --根据id删除
export function delLingqujiJiLu(ids) {
  return deleteRequest('/jfsc/lingqujilu/delAllByIds/' + ids, ids)
}
