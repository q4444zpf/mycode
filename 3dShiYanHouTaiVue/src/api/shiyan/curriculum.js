import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/curriculum/getPage', query)
}

// 添加班级信息 
export function addCurriculum(query) {
  return post('/st/curriculum/add', query)
}
// --根据ID查询班级信息
export function getCurriculum(id) {
  return getRequest('/st/curriculum/getById/' + id, id)
}
// 编辑班级信息
export function editCurriculum(query) {
  return post('/st/curriculum/edit', query)
}
// --根据id删除班级信息
export function delCurriculum(id) {
  return deleteRequest('/st/curriculum/delAllByIds/' + id, id)
}

//查询课程
export function getCurriculums() {
  return getRequest('/st/curriculum/getCurriculums')
}