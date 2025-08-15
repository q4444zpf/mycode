import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/class/getPage', query)
}

// 添加班级信息
export function addClass(query) {
  return post('/st/class/add', query)
}
// --根据ID查询班级信息
export function getClass(id) {
  return getRequest('/st/class/getById/' + id, id)
}
// 编辑班级信息
export function editClass(query) {
  return post('/st/class/edit', query)
}
// --根据id删除班级信息
export function delClass(id) {
  return deleteRequest('/st/class/delAllByIds/' + id, id)
}

//查询年级
export function getClasses() {
  return getRequest('/st/class/getClasses')
}