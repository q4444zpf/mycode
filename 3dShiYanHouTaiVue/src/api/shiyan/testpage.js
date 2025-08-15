import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/server/testPage/getPage', query)
}

// 添加班级信息
export function addTestpage(query) {
  return post('/server/testPage/add', query)
}
// --根据ID查询班级信息
export function getTestpage(id) {
  return getRequest('/server/testPage/getById/' + id, id)
}
// 编辑班级信息
export function editTestpage(query) {
  return post('/server/testPage/edit', query)
}
// --根据id删除班级信息
export function delTestpage(id) {
  return deleteRequest('/server/testPage/delAllByIds/' + id, id)
}
export function getTests(query) {
  return post('/server/testPage/getTests/', query)
}

export function getQuestions(id) {
  return getRequest('/server/testPage/getQuestions/' + id, id)
}

export function delTestpageAll(ids) {
  return getRequest('/server/testPage/delTestpageAll', ids)
}
