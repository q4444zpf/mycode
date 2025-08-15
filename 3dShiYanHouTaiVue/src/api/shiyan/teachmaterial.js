import { post, getRequest, deleteRequest } from '@/utils/axios'
// 查询列表
export function getList(query) {
  return getRequest('/st/teach-material/getPage', query)
}
export function HuiZongPage(query) {
  return getRequest('/st/teach-material/HuiZongPage', query)
}
export function zyHuiZongs(query) {
  return getRequest('/st/teach-material/HuiZongs', query)
}

// 查看
export function getChaKan(id) {
  return getRequest('/st/teach-material/getById/' + id, id)
}
// 修改
export function ediXiuGai(query) {
  return post('/st/teach-material/edit', query)
}
// 删除
export function delShanChu(id) {
  return deleteRequest('/st/teach-material/delAllByIds/' + id, id)
}
// 添加保存
export function addBaoCun(query) {
  return post('/st/teach-material/add', query)
}

// 教材
export function getTeachMatherials(query) {
  return post('/st/teach-material/getTeachMatherials', query)
}
