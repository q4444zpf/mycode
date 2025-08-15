import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询学员列表
export function getList(query) {
  return getRequest('/server/student/getPage', query)
}
export function getstudents(query) {
  return post('/server/student/getStudents', query)
}

// 添加学员信息
export function addStudent(query) {
  // console.log(JSON.stringify, query)
  return post('/server/student/add', query)
}
// --根据ID查看学员信息
export function getStudent(id) {
  return getRequest('/server/student/getById/' + id, id)
}
// 编辑学员信息
export function editStudent(query) {
  return post('/server/student/edit', query)
}
// --根据id删除学员信息
export function delStudent(ids) {
  return getRequest('/server/student/removeMore', ids)
}
// --重置学员密码
export function SetPass(query) {
  return post('/server/student/SetPass/', query)
}
export function setStateForOPen(query) {
  return post('/server/student/setStateForOPen/', query)
}
export function setStateForDisable(query) {
  return post('/server/student/setStateForDisable/', query)
}

export function getLoginList(query) {
  return post('/server/student/getLoginList', query)
}

export function createVideo(query) {
  return post('/server/student/createVideo', query)
}

export function delVideo(query) {
  return post('/server/student/delVideo', query)
}
export function setVodieState(query) {
  return post('/server/student/setVodieState', query)
}

