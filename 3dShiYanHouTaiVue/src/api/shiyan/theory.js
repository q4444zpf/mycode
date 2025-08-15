import { post, getRequest, deleteRequest } from '@/utils/axios'

 //查询班级列表
export function getList(query) {
  return getRequest('/st/theory/getPage', query)
}

//添加班级信息
export function addTheory(query) {
  return post('/st/theory/add', query)
}
// --根据ID查询班级信息
export function getTheory(id) {
  return getRequest('/st/theory/getById/' + id, id)
}
// 编辑班级信息
export function editTheory(query) {
  return post('/st/theory/edit', query)
}
// --根据id删除班级信息
export function delTheory(id) {
  return deleteRequest('/st/theory/delAllByIds/' + id, id)
}

//通过id查询接口数据
export function getChaXun(query){
  return getRequest('/st/theory-study/getPage',query)
}
