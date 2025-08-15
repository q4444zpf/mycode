import Vue from 'vue'

import Cookies from 'js-cookie'

import 'normalize.css/normalize.css' // a modern alternative to CSS resets

import Element from 'element-ui'
import './styles/element-variables.scss'
import './fontb/iconfont.css'
// import './icons/fonticon/iconfont.css' // 引入阿里巴巴矢量图标库
import '@/styles/index.scss' // global css

import App from './App'
import store from './store'
import router from './router'

import './icons' // icon
import './permission' // permission control
import './utils/error-log' // error log
import hasPermission from '@/utils/hasPermission'
import hasRole from '@/utils/hasRole'
import * as filters from './filters' // global filters
// import dictUtil from '@/utils/dictUtil'  // --------------------------------------------------------------->加载字典表
import { setStore, getStore, removeStore } from '@/utils/storage'
import { getRequest, postRequest, putRequest, deleteRequest, importRequest, uploadFileRequest } from '@/utils/axios'
import VueStomp from 'vue-stomp'
import iView from 'iview'
import VueCropper from 'vue-cropper'
import VideoPlayer from 'vue-video-player'
require('video.js/dist/video-js.css')
require('vue-video-player/src/custom-theme.css')
import BaiduMap from 'vue-baidu-map'
Vue.use(BaiduMap, { ak: '7j8tz55rXK1YoOd40nnKQBFzAPkzCl2h' })

import Tinymce from '@/components/Tinymce'
Vue.component('Tinymce', Tinymce)

/**
 * If you don't want to use mock-server
 * you want to use MockJs for mock api
 * you can execute: mockXHR()
 *
 * Currently MockJs will be used in the production environment,
 * please remove it before going online! ! !
 */
// import { mockXHR } from '../mock'
// if (process.env.NODE_ENV === 'production') {
//   // if (process.env.NODE_ENV === 'development') {
//   mockXHR()
// }
Vue.use(VideoPlayer)
Vue.use(VueCropper)
Vue.use(hasPermission)
Vue.use(hasRole)
Vue.use(Element, {
  size: Cookies.get('size') || 'medium' // set element-ui default size
})
Vue.use(VueStomp)
Vue.use(iView)
// register global utility filters
Object.keys(filters).forEach(key => {
//   console.log(key)
  Vue.filter(key, filters[key])
})
// 挂载全局使用的方法
Vue.baseURL = process.env.VUE_APP_BASE_API
Vue.prototype.getRequest = getRequest
Vue.prototype.postRequest = postRequest
Vue.prototype.putRequest = putRequest
Vue.prototype.deleteRequest = deleteRequest
Vue.prototype.importRequest = importRequest
Vue.prototype.uploadFileRequest = uploadFileRequest
Vue.config.productionTip = false
Vue.prototype.setStore = setStore
Vue.prototype.getStore = getStore
Vue.prototype.removeStore = removeStore
new Vue({
  el: '#app',
  router,
  store,
  mounted() {
    // dictUtil.initDictData(this) // --------------------------------------------------------------->加载字典表
  },
  render: h => h(App)
})
