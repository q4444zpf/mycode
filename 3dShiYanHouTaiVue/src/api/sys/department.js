// 统一请求路径前缀在libs/axios.js中修改
import { post, getRequest, postRequest, deleteRequest } from '@/utils/axios'
// 用户搜索

// --查询列表（机构）
export function getDepartmentPageList(query) {
  return getRequest('/sys/department/getPage', query)
}

// -- 查询部门（非机构）
export function findDepartmentPage(query) {
  return getRequest('/sys/department/findDepartmentPage', query)
}

// --根据id查询实体
export function getDepartment(id) {
  return getRequest('/sys/department/get/' + id, id)
}

// --根据id查询实体
export function showDepartment(query) {
  return getRequest('/sys/department/show', query)
}

// --添加
export function addDepartment(query) {
  return post('/sys/department/add', query)
}

// --修改
export function editDepartment(query) {
  return post('/sys/department/edit', query)
}

// --根据id删除
export function delDepartmentByIds(ids) {
  return deleteRequest('/sys/department/delByIds/' + ids, ids)
}

// --查询是否存在
export function Departmentexist(query) {
  return post('/sys/department/exist', query)
}

// 查询所有部门
export function DepartmentGetlist(query) {
  return postRequest('/sys/department/getlist', query)
}

// 根据当前权限，查询当前用户所属部门
export function DepartmentGetlistByCurrentDepart() {
  return postRequest('/sys/department/getListDepartmentSys', null)
}

// 获取部门路径数组，到当前用户所属部门编号
export function getParentlist(department_code) {
  return postRequest('/sys/department/getParentlist', { department_code: department_code })
}

// 查询所有行政规划
export function getAllArea(query) {
  return postRequest('/sys/department/getAllArea', query)
}

export function getByParentId(parentId) {
  return getRequest('/sys/department/getByParentId/' + parentId, parentId)
}

