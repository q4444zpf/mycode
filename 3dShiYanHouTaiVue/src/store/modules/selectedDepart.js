const state = {
  selectedDepartmentCode: '',
  selectedDepartmentTitle: '',
  selectedDepartment: {}
}

const mutations = {
  SET_SELECTED_DEPARTMENT_CODE: (state, view) => {
    if (state.selectedDepartmentCode !== view) {
      state.selectedDepartmentCode = view
    }
  },
  SET_SELECTED_DEPARTMENT_TITLE: (state, view) => {
    if (state.selectedDepartmentTitle !== view) {
      state.selectedDepartmentTitle = view
    }
  },
  SET_SELECTED_DEPARTMENT_BODY: (state, view) => {
    if (state.selectedDepartment !== view) {
      state.selectedDepartment = view
    }
  }
}

const actions = {
  setSelectedDepartment({ commit }, { departmentCode, departmentTitle, department }) {
    return new Promise(resolve => {
      commit('SET_SELECTED_DEPARTMENT_CODE', departmentCode)
      commit('SET_SELECTED_DEPARTMENT_TITLE', departmentTitle)
      commit('SET_SELECTED_DEPARTMENT_BODY', department)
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
