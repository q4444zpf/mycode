import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/experiment/getPage', query)
}
export function HuiZongPage(query) {
  return getRequest('/st/experiment/HuiZongPage', query)
}
export function lbHuiZongs(query) {
  return getRequest('/st/experiment/HuiZongs', query)
}
export function yHuiZongs(query) {
  return getRequest('/st/experiment/yHuiZongs', query)
}
// 添加班级信息
export function addExperiment(query) {
  return post('/st/experiment/add', query)
}
// --根据ID查询班级信息
export function getExperiment(id) {
  return getRequest('/st/experiment/getById/' + id, id)
}
// 编辑班级信息
export function editExperiment(query) {
  return post('/st/experiment/edit', query)
}
// --根据id删除班级信息
export function delExperiment(id) {
  return deleteRequest('/st/experiment/delAllByIds/' + id, id)
}
export function getExperiments(query) {
  return post('/st/experiment/getExperiments', query)
}

