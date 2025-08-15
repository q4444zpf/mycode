import { post, getRequest, deleteRequest } from '@/utils/axios'

// 查询班级列表
export function getList(query) {
  return getRequest('/st/experexerc/getPage', query)
}

export function getExerexercs(query) {
  return post('/st/experexerc/getExerexercs', query)
}

export function HuiZongPage(query) {
  return getRequest('/st/experexerc/HuiZongPage', query)
}
export function HuiZongs(query) {
  return getRequest('/st/experexerc/HuiZongs', query)
}

// 添加班级信息
export function addexperexerc(query) {
  return post('/st/experexerc/add', query)
}
// --根据ID查询班级信息
export function getexperexerc(id) {
  return getRequest('/st/experexerc/getById/' + id, id)
}
// 编辑班级信息
export function setTest(query) {
  return post('/st/experexerc/setTest', query)
}

// 编辑班级信息
export function editexperexerc(query) {
  return post('/st/experexerc/edit', query)
}
// --根据id删除班级信息
export function delexperexerc(id) {
  return deleteRequest('/st/experexerc/delAllByIds/' + id, id)
}
export function getexperexercs(query) {
  return post('/st/experexerc/getExperiments', query)
}
export function FenXin(query) {
  return getRequest('/st/experexerc/FenXin', query)
}
// --根据id删除班级信息
export function manCount1() {
  return getRequest('/st/experexerc/manCount')
}

// --根据id删除班级信息
export function ScoreAnx() {
  return getRequest('/st/experexerc/ScoreAnx')
}

export function avgTitle() {
  return getRequest('/st/experexerc/avgYear')
}

export function getPage(query) {
  return getRequest('/st/experexerc-child-answer/getPage', query)
}

