import axios from 'axios'
import { getDictData } from '@/api/sys/index'

const dictUtil = {}
// 获取常用的数据字典保存至vuex
dictUtil.initDictData = function(vm) {
  axios.get(getDictData + 'sex').then(res => {
    if (res.success) {
      vm.$store.commit('setSex', res.data)
    }
  })
  axios.get(getDictData + 'message_type').then(res => {
    if (res.success) {
      vm.$store.commit('setMessageType', res.data)
    }
  })
  axios.get(getDictData + 'priority').then(res => {
    if (res.success) {
      vm.$store.commit('setPriority', res.data)
    }
  })
  axios.get(getDictData + 'leave_type').then(res => {
    if (res.success) {
      vm.$store.commit('setLeaveType', res.data)
    }
  })
  axios.get(getDictData + 'duty').then(res => {
    if (res.success) {
      vm.$store.commit('setDuty', res.data)
    }
  })
  axios.get(getDictData + 'departmentType').then(res => {
    if (res.success) {
      vm.$store.commit('setDepartmentType', res.data)
    }
  })
}

export default dictUtil
