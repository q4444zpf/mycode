import { post, getRequest, deleteRequest } from '@/utils/axios'


const base = process.env.VUE_APP_BASE_API
export const ImportExcel = base + '/server/subject/importExcel'

export function getList(query) {
  return getRequest('/server/subject/getPage', query)
}

// 添加班级信息
export function addSubject(query) {
  return post('/server/subject/add', query)
}
// --根据ID查询班级信息
export function getSubject(id) {
  return getRequest('/server/subject/getById/' + id, id)
}
// 编辑班级信息
export function editSubject(query) {
  return post('/server/subject/edit', query)
}
// --根据id删除班级信息
export function delSubject(id) {
  return deleteRequest('/server/subject/delAllByIds/' + id, id)
}
// --根据id删除题目信息
export function removeMore(ids) {
  return getRequest('/server/subject/removeMore', ids)
}
// 课程列表
export function getSubjects(query) {
  return post('/server/subject/getSubjects', query)
}

export function getSubjectList(query) {
  return getRequest('/server/subject/getPage', query)
}