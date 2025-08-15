import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getList(query) {
  return getRequest('/st/expercategory/getPage', query)
}

// 添加信息
export function addExpercategory(query) {
  return post('/st/expercategory/add', query)
}
// --根据ID查询信息
export function getExpercategory(id) {
  return getRequest('/st/expercategory/getById/' + id, id)
}
// 编辑信息
export function editExpercategory(query) {
  return post('/st/expercategory/edit', query)
}
// --根据id删除信息
export function delExpercategory(id) {
  return deleteRequest('/st/expercategory/delAllByIds/' + id, id)
}

// 实训类别
export function Expercategory() {
  return getRequest('/st/expercategory/getgorys')
}
