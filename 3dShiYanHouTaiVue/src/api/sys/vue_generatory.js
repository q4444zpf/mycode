// 统一请求路径前缀在libs/axios.js中修改
import { getRequest, postBodyRequest } from '@/utils/axios'

// 表格生成
export const generateTable = (module, name, rowNum, params) => {
  return postBodyRequest(`/${module}/generate/table/${name}/${rowNum}`, params)
}
// 树生成
export const generateTree = (module, name, rowNum, enableTable, params) => {
  return postBodyRequest(`/${module}/generate/tree/${name}/${rowNum}/${enableTable}`, params)
}
// 通过实体类生成Vue代码Json数据
export const getEntityData = (module, params) => {
  return getRequest(`/${module}/generate/getEntityData`, params)
}
