import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询列表
export function getList(query) {
  return getRequest('/st/study-term/getPage', query)
}

export function getStudyterm(id) {
  return getRequest('/st/study-term/getById/'+id,id)
}