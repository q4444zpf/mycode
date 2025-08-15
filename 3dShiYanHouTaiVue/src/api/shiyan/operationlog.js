import request from '@/utils/request'
import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'

// 查询接口日志分页列表
export function getPage(query) {
  return getRequest('/operationlog/getPage', query)
}
