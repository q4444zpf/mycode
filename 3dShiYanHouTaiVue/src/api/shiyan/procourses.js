import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/procourses/getPage', query)
}
export function HuiZongPage(query) {
  return getRequest('/st/procourses/HuiZongPage', query)
}
export function xkHuiZongs(query) {
  return getRequest('/st/procourses/HuiZongs', query)
}

// 添加班级信息
export function addProcourses(query) {
  return post('/st/procourses/add', query)
}
// --根据ID查询班级信息
export function getProcourses(id) {
  return getRequest('/st/procourses/getById/' + id, id)
}
// 编辑班级信息
export function editProcourses(query) {
  return post('/st/procourses/edit', query)
}
// --根据id删除班级信息
export function delProcourses(id) {
  return deleteRequest('/st/procourses/delAllByIds/' + id, id)
}

// --根据id删除班级信息
export function getCurrforPro(query) {
  return post('/st/procourses/getCurrforPro', query)
}
