// import { asyncRoutes, constantRoutes } from '@/router'
import router, { asyncRoutes, constantRoutes, stateRoutes } from '@/router'
import { getMenuList } from '@/api/sys/permission'
import Layout from '@/layout'
import { loadView } from '@/utils/lazyLoading.js'
/**
 * Use meta.role to determine if the current user has permission
 * @param roles
 * @param route
 */
function hasPermission(roles, route) {
  if (route.meta && route.meta.roles) {
    return roles.some(role => route.meta.roles.includes(role))
  } else {
    return true
  }
}

/**
 * Filter asynchronous routing tables by recursion
 * 根据角色，获取角色拥有菜单权限（路由访问权限）
 * @param routes asyncRoutes
 * @param roles
 */
export function filterAsyncRoutes(routes, roles) {
  const res = []
  //   console.log('菜单：' + JSON.stringify(routes))
  // ------------------------------本地菜单----------------------------------
  routes.forEach(route => {
    const tmp = { ...route }
    if (hasPermission(roles, tmp)) {
      if (tmp.children) {
        tmp.children = filterAsyncRoutes(tmp.children, roles)
      }
      res.push(tmp)
    //   resolve(res)
    }
  })
  // ------------------------------系统菜单----------------------------------
//   return new Promise(resolve => {
//     getMenuList().then(res => {
//       resolve(res)
//     })
//   })
}
function buildRoutes(routes) {
  var newRoutes = []
  if (routes) {
    routes.forEach(route => {
      var newRoute = {}
      newRoute.path = route.path
      newRoute.redirect = route.redirect
      newRoute.name = route.name
      newRoute.icon = route.icon
      if (route.component === 'Layout') {
        newRoute.component = Layout
      } else {
        newRoute.component = loadView(route.component)
      }
      if (route.children && route.children.length > 0) {
        newRoute.children = buildRoutes(route.children)
      }
      const meta = {}
      meta.permTypes = route.permTypes ? route.permTypes : null
      meta.title = route.title
      meta.url = route.url ? route.url : null
      meta.hidden = route.hidden
      newRoute.meta = meta
      newRoutes.push(newRoute)
    })
  }
  return newRoutes
}
const state = {
  routes: [],
  addRoutes: []
}

const mutations = {
  SET_ROUTES: (state, routes) => {
    state.addRoutes = routes
    state.routes = constantRoutes.concat(routes)
  }
}

const actions = {
  // console.log('菜单：' + JSON.stringify(routes))
  generateRoutes({ commit }, roles) {
    return new Promise(resolve => {
      // 如果是管理员，则返回所有
    //   console.log('我的角色：' + JSON.stringify(roles))
      if (JSON.stringify(roles).indexOf('超级管理员') !== -1) {
        // console.log('我是管理员')
        commit('SET_ROUTES', stateRoutes)
        resolve(stateRoutes)
      } else {
        // console.log('我是普通人')
        var routes = []
        getMenuList().then(reg => {
        //   console.log('当前用户菜单:', JSON.stringify(reg))
          // 根据用户权限，获取用户菜单
          if (reg.code === 20000 && reg.data.length > 0) {
            routes = buildRoutes(reg.data)
          }
          commit('SET_ROUTES', routes)
          resolve(routes)
        })
      }
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
