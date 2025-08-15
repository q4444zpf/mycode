import { login, getUserInfo, logout } from '@/api/user'
import { getToken, setToken, removeToken, getuser, setuser } from '@/utils/auth'
import router, { resetRouter } from '@/router'

const state = {
  token: getToken(),
  id: '',
  name: '',
  department: '',
  departmentFullTitle: '',
  departmentCode: '',
  departmentId: '',
  avatar: '',
  introduction: '',
  roles: [], // 角色
  departmentLevel: '',
  departmentType: '',
  organizationId: '', // 服务机构ID
  communitys: [], // 社区
  roleName: '' // 默认角色
}

const mutations = {
  SET_TOKEN: (state, token) => {
    state.token = token
  },
  SET_ID: (state, id) => {
    state.id = id
  },
  SET_INTRODUCTION: (state, introduction) => {
    state.introduction = introduction
  },
  SET_NAME: (state, name) => {
    state.name = name
  },
  SET_DEPARTMENT: (state, department) => {
    state.department = department
  },
  SET_AVATAR: (state, avatar) => {
    state.avatar = avatar
  },
  SET_ROLES: (state, roles) => {
    state.roles = roles
  },
  SET_roleName: (state, roleName) => {
    state.roleName = roleName
  },

  SET_DEPARTMENTCODE: (state, departmentCode) => {
    state.departmentCode = departmentCode
  },
  SET_DEPARTMENTID: (state, departmentId) => {
    state.departmentId = departmentId
  },
  SET_DEPARTMENLEVEL: (state, departmentLevel) => {
    state.departmentLevel = departmentLevel
  },
  SET_DEPARTMENTYPE: (state, departmentType) => {
    state.departmentType = departmentType
  },
  SET_DEPARTMENT_FULL_TITLE: (state, departmentFullTitle) => {
    state.departmentFullTitle = departmentFullTitle
  },

  SET_organization_Id: (state, organizationId) => {
    state.organizationId = organizationId
  },

  SET_communitys: (state, communitys) => {
    state.communitys = communitys
  }
}

const actions = {
  // user login
  login({ dispatch, commit }, userInfo) {
    const { username, password, saveLogin } = userInfo
    return new Promise((resolve, reject) => {
      // ---------------------假登录------------------------------------
    //   var user_Info = {
    //     id: '1', // 用户id
    //     roles: [{ name: '超级管理员' }], //
    //     name: '管理员', // 用户名
    //     avatar: '',
    //     introduction: '',
    //     departmentTitle: '阳光物业', // 部门名称
    //     departmentFullTitle: '阳光物业',
    //     departmentCode: '001', // 部门编号
    //     departmentId: '1', // 部门id
    //     departmentLevel: '1', // 部门节点leve
    //     departmentType: '1' // 部门类型
    //   }
    //   commit('SET_TOKEN', 'gly')
    //   setToken('gly')
    //   setuser(user_Info)
    //   return dispatch('getInfo').then(() => {
    //     resolve(user_Info)
    //   })

      // ------------------------------------------------------
      // 1. 调用api接口
      login({ username: username.trim(), password: password, saveLogin: saveLogin })
        .then(response => {
        //   console.log('登录成功，获取accessToken:' + JSON.stringify(response))
          if (response.code === 20000 && response.result) {
            // console.log('保存用户信息1')
            commit('SET_TOKEN', response.result)
            // console.log('保存用户信息2')
            // 2. 保存token
            setToken(response.result)
            // console.log('保存用户信息3')
            // 3. 保存用户信息
            getUserInfo().then(response2 => {
              if (response2.success) {
                setuser(response2.data)
                return dispatch('getInfo').then(() => {
                  resolve(response2.data)
                })

                // 4. 返回信息
              } else {
                reject(response.msg)
              }
            })
          } else {
            reject(response.msg)
          }
        })
        .catch(error => {
          reject(error)
        })
      // ---------------------------------------------------------
    })
  },

  // get user info
  getInfo({ commit, state }) {
    // console.log('调用！！')
    return new Promise((resolve, reject) => {
      // 1. 获取用户信息
      const data = getuser()
      // console.log('用户信息' + JSON.stringify(data))
      if (!data) {
        reject('用户信息未保存')
      }
      const {
        id, // 用户id
        roles, //
        name, // 用户名
        avatar,
        introduction,
        departmentTitle, // 部门名称
        departmentFullTitle, // 部门全名称
        departmentCode, // 部门编号
        departmentId, // 部门id
        departmentLevel, // 部门节点leve
        departmentType, // 部门类型
        organizationId, // 服务机构ID
        communitys // 社区
      } = data

      const my_roles = []
      roles.forEach(e => {
        my_roles.push(e.name)
      })
      // roles must be a non-empty array
      if (!my_roles || my_roles.length <= 0) {
        reject('您当前的用户没有登录权限，请联系管理员!')
      }
      commit('SET_ID', id)
      commit('SET_ROLES', roles)
      commit('SET_roleName', my_roles)
      commit('SET_NAME', name)
      commit('SET_AVATAR', avatar)
      commit('SET_INTRODUCTION', introduction)
      commit('SET_DEPARTMENT', departmentTitle)
      commit('SET_DEPARTMENT_FULL_TITLE', departmentFullTitle)
      commit('SET_DEPARTMENTCODE', departmentCode)
      commit('SET_DEPARTMENTID', departmentId)
      commit('SET_DEPARTMENLEVEL', departmentLevel)
      commit('SET_DEPARTMENTYPE', departmentType)
      commit('SET_organization_Id', organizationId)
      commit('SET_communitys', communitys)

      data.roles = my_roles
      //   console.log('data', data)

      resolve(data)
    })
  },
  // user logout
  logout({ commit, state }) {
    return new Promise((resolve, reject) => {
      logout(state.token)
        .then(() => {
          commit('SET_TOKEN', '')
          commit('SET_ROLES', [])
          removeToken()
          resetRouter()
          resolve()
        })
        .catch(error => {
          reject(error)
        })
    })
  },

  // remove token
  resetToken({ commit }) {
    return new Promise(resolve => {
      commit('SET_TOKEN', '')
      commit('SET_ROLES', [])
      removeToken()
      resolve()
    })
  },

  // dynamically modify permissions
  changeRoles({ commit, dispatch }, role) {
    return new Promise(async resolve => {
      const token = role + '-token'
      commit('SET_TOKEN', token)
      setToken(token)
      const { roles } = await dispatch('getInfo')
      resetRouter()
      // generate accessible routes map based on roles
      const accessRoutes = await dispatch('permission/generateRoutes', roles, { root: true })
      // dynamically add accessible routes
      router.addRoutes(accessRoutes)
      // reset visited views and cached views
      dispatch('tagsView/delAllViews', null, { root: true })
      resolve()
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
