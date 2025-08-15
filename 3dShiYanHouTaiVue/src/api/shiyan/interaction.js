import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getInteractionList(query) {
  return getRequest('/st/interaction/getPage', query)
}

// 添加互动信息
export function addInteraction(query) {
  // console.log(JSON.stringify, query)
  return post('/st/interaction/add', query)
}
// --根据ID查询互动信息
export function getInteraction(id) {
  return getRequest('/st/interaction/getById/' + id, id)
}
// 编辑互动信息
export function editInteraction(query) {
  return post('/st/interaction/edit', query)
}
// --根据id删除互动信息
export function delInteraction(id) {
  return deleteRequest('/st/interaction/delAllByIds/' + id, id)
}

// 查询互动
export function getInteractions() {
  return getRequest('/st/interaction/getInteractions')
}
