// import Cookies from 'js-cookie'

const TokenKey = 'AdminWuJingToken'
const userInfo = 'wj_user'
export function getToken() {
  // return Cookies.get(TokenKey)
  return localStorage.getItem(TokenKey)
}

export function setToken(token) {
  // return Cookies.set(TokenKey, token)
  return localStorage.setItem(TokenKey, token)
}

export function removeToken() {
  // return Cookies.remove(TokenKey)
  return new Promise((resolve, reject) => {
    localStorage.removeItem(userInfo)
    localStorage.removeItem(TokenKey)
    resolve()
  })
}

// 保存用户信息{username,role}
export function getuser() {
  return JSON.parse(localStorage.getItem(userInfo))
}
export function setuser(obj) {
  // return Cookies.set(TokenKey, token)
  return localStorage.setItem(userInfo, JSON.stringify(obj))
}
// 保存用户信息{username,role}
export function getinfo() {
  return JSON.parse(localStorage.getItem('wj_info'))
}
export function setinfo(obj) {
  // return Cookies.set(TokenKey, token)
  return localStorage.setItem('wj_info', JSON.stringify(obj))
}
