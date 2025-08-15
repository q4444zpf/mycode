import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/examininfo/getPage', query)
}

// 添加班级信息
export function addexamininfo(query) {
  return post('/st/examininfo/add', query)
}
// --根据ID查询班级信息
export function getexamininfo(id) {
  return getRequest('/st/examininfo/getById/' + id, id)
}
// 编辑班级信息
export function editexamininfo(query) {
  return post('/st/examininfo/edit', query)
}
// --根据id删除班级信息
export function delexamininfo(id) {
  return deleteRequest('/st/examininfo/delAllByIds/' + id, id)
}
// --根据id删除班级信息
export function getAnalysis() {
  return getRequest('/st/examininfo/getAnalysis')
}

// --根据id删除班级信息
export function manCount() {
  return getRequest('/st/examininfo/manCount')
}

// --根据id删除班级信息
export function AchievementAnx() {
  return getRequest('/st/examininfo/AchievementAnx')
}

export function avgYear() {
  return getRequest('/st/examininfo/avgYear')
}

export function FenXin(query) {
  return getRequest('/st/examininfo/FenXin', query)
}

export function getPage(query) {
  return getRequest('/st/errorSubject/getPage', query)
}

