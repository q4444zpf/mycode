/**
 * Created by PanJiaChen on 16/11/18.
 */

/**
 * @param {string} selectCode
 * @param {string} myCode
 * @returns {boolean}
 */
export function isSimpile(selectCode, myCode, departmentType) {
  if (selectCode >= myCode) {
    var newCode = selectCode.substring(0, myCode.length)
    if (newCode === myCode) {
      return true
    } else {
      return false
    }
  } else {
    return false
  }
}

/**
 * Parse the time to string
 * @param {(Object|string|number)} time
 * @param {string} cFormat
 * @returns {string}
 */
export function parseTime(time, cFormat) {
  if (time !== null && time !== undefined) {
    if (arguments.length === 0) {
      return null
    }

    if (time.indexOf('T') !== -1) {
      time = time.replace('T', ' ')
    }

    var jia = time.indexOf('+')
    if (jia !== -1) {
      time = time.substring(0, jia)
    }

    console.log('shijian:' + time)

    const format = cFormat || '{y}-{m}-{d} {h}:{i}:{s}'
    let date
    if (typeof time === 'object') {
      date = time
    } else {
      if (typeof time === 'string' && /^[0-9]+$/.test(time)) {
        time = parseInt(time)
      }
      if (typeof time === 'number' && time.toString().length === 10) {
        time = time * 1000
      }
      date = new Date(time)
    }
    const formatObj = {
      y: date.getFullYear(),
      m: date.getMonth() + 1,
      d: date.getDate(),
      h: date.getHours(),
      i: date.getMinutes(),
      s: date.getSeconds(),
      a: date.getDay()
    }
    const time_str = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result, key) => {
      let value = formatObj[key]
      // Note: getDay() returns 0 on Sunday
      if (key === 'a') {
        return ['日', '一', '二', '三', '四', '五', '六'][value]
      }
      if (result.length > 0 && value < 10) {
        value = '0' + value
      }
      return value || 0
    })
    return time_str
  } else {
    return ''
  }
}

/**
 * Parse the time to string
 * @param {(Object|string|number)} time
 * @param {string} cFormat
 * @returns {string}
 */
export function parseDate(time, cFormat) {
  if (arguments.length === 0) {
    return null
  }
  const format = cFormat || '{y}-{m}-{d}'
  let date
  if (typeof time === 'object') {
    date = time
  } else {
    if (typeof time === 'string' && /^[0-9]+$/.test(time)) {
      time = parseInt(time)
    }
    if (typeof time === 'number' && time.toString().length === 10) {
      time = time * 1000
    }
    date = new Date(time)
  }
  const formatObj = {
    y: date.getFullYear(),
    m: date.getMonth() + 1,
    d: date.getDate(),
    h: date.getHours(),
    i: date.getMinutes(),
    s: date.getSeconds(),
    a: date.getDay()
  }
  const time_str = format.replace(/{(y|m|d|h|i|s|a)+}/g, (result, key) => {
    let value = formatObj[key]
    // Note: getDay() returns 0 on Sunday
    if (key === 'a') {
      return ['日', '一', '二', '三', '四', '五', '六'][value]
    }
    if (result.length > 0 && value < 10) {
      value = '0' + value
    }
    return value || 0
  })
  return time_str
}
export function formatDate(date, fmt) {
  console.log(date)
  let date1
  if (typeof date === 'string') {
    date1 = new Date(date)
  } else {
    date1 = date
  }

  if (!fmt) fmt = 'yyyy-MM-dd hh:mm:ss'

  if (!date1 || date1 == null) return null
  var o = {
    'M+': date1.getMonth() + 1, // 月份
    'd+': date1.getDate(), // 日
    'h+': date1.getHours(), // 小时
    'm+': date1.getMinutes(), // 分
    's+': date.getSeconds(), // 秒
    'q+': Math.floor((date1.getMonth() + 3) / 3), // 季度
    S: date1.getMilliseconds() // 毫秒
  }
  if (/(y+)/.test(fmt)) {
    fmt = fmt.replace(
      RegExp.$1,
      (date1.getFullYear() + '').substr(4 - RegExp.$1.length)
    )
  }
  for (var k in o) {
    if (new RegExp('(' + k + ')').test(fmt)) {
      fmt = fmt.replace(
        RegExp.$1,
        RegExp.$1.length === 1 ? o[k] : ('00' + o[k]).substr(('' + o[k]).length)
      )
    }
  }
  return fmt
}
/**
 * @param {number} time
 * @param {string} option
 * @returns {string}
 */
export function formatTime(time, option) {
  if (('' + time).length === 10) {
    time = parseInt(time) * 1000
  } else {
    time = +time
  }
  const d = new Date(time)
  const now = Date.now()

  const diff = (now - d) / 1000

  if (diff < 30) {
    return '刚刚'
  } else if (diff < 3600) {
    // less 1 hour
    return Math.ceil(diff / 60) + '分钟前'
  } else if (diff < 3600 * 24) {
    return Math.ceil(diff / 3600) + '小时前'
  } else if (diff < 3600 * 24 * 2) {
    return '1天前'
  }
  if (option) {
    return parseTime(time, option)
  } else {
    return (
      d.getMonth() +
      1 +
      '月' +
      d.getDate() +
      '日' +
      d.getHours() +
      '时' +
      d.getMinutes() +
      '分'
    )
  }
}
/**
 * @param {string} url
 * @returns {Object}
 */
export function getQueryObject(url) {
  url = url == null ? window.location.href : url
  const search = url.substring(url.lastIndexOf('?') + 1)
  const obj = {}
  const reg = /([^?&=]+)=([^?&=]*)/g
  search.replace(reg, (rs, $1, $2) => {
    const name = decodeURIComponent($1)
    let val = decodeURIComponent($2)
    val = String(val)
    obj[name] = val
    return rs
  })
  return obj
}

/**
 * @param {string} input value
 * @returns {number} output value
 */
export function byteLength(str) {
  // returns the byte length of an utf8 string
  let s = str.length
  for (var i = str.length - 1; i >= 0; i--) {
    const code = str.charCodeAt(i)
    if (code > 0x7f && code <= 0x7ff) s++
    else if (code > 0x7ff && code <= 0xffff) s += 2
    if (code >= 0xdc00 && code <= 0xdfff) i--
  }
  return s
}

/**
 * @param {Array} actual
 * @returns {Array}
 */
export function cleanArray(actual) {
  const newArray = []
  for (let i = 0; i < actual.length; i++) {
    if (actual[i]) {
      newArray.push(actual[i])
    }
  }
  return newArray
}

/**
 * @param {Object} json
 * @returns {Array}
 */
export function param(json) {
  if (!json) return ''
  return cleanArray(
    Object.keys(json).map(key => {
      if (json[key] === undefined) return ''
      return encodeURIComponent(key) + '=' + encodeURIComponent(json[key])
    })
  ).join('&')
}

/**
 * @param {string} url
 * @returns {Object}
 */
export function param2Obj(url) {
  const search = url.split('?')[1]
  if (!search) {
    return {}
  }
  return JSON.parse(
    '{"' +
      decodeURIComponent(search)
        .replace(/"/g, '\\"')
        .replace(/&/g, '","')
        .replace(/=/g, '":"')
        .replace(/\+/g, ' ') +
      '"}'
  )
}

/**
 * @param {string} val
 * @returns {string}
 */
export function html2Text(val) {
  const div = document.createElement('div')
  div.innerHTML = val
  return div.textContent || div.innerText
}

/**
 * Merges two objects, giving the last one precedence
 * @param {Object} target
 * @param {(Object|Array)} source
 * @returns {Object}
 */
export function objectMerge(target, source) {
  if (typeof target !== 'object') {
    target = {}
  }
  if (Array.isArray(source)) {
    return source.slice()
  }
  Object.keys(source).forEach(property => {
    const sourceProperty = source[property]
    if (typeof sourceProperty === 'object') {
      target[property] = objectMerge(target[property], sourceProperty)
    } else {
      target[property] = sourceProperty
    }
  })
  return target
}

/**
 * @param {HTMLElement} element
 * @param {string} className
 */
export function toggleClass(element, className) {
  if (!element || !className) {
    return
  }
  let classString = element.className
  const nameIndex = classString.indexOf(className)
  if (nameIndex === -1) {
    classString += '' + className
  } else {
    classString =
      classString.substr(0, nameIndex) +
      classString.substr(nameIndex + className.length)
  }
  element.className = classString
}

/**
 * @param {string} type
 * @returns {Date}
 */
export function getTime(type) {
  if (type === 'start') {
    return new Date().getTime() - 3600 * 1000 * 24 * 90
  } else {
    return new Date(new Date().toDateString())
  }
}

/**
 * @param {Function} func
 * @param {number} wait
 * @param {boolean} immediate
 * @return {*}
 */
export function debounce(func, wait, immediate) {
  let timeout, args, context, timestamp, result

  const later = function() {
    // 据上一次触发时间间隔
    const last = +new Date() - timestamp

    // 上次被包装函数被调用时间间隔 last 小于设定时间间隔 wait
    if (last < wait && last > 0) {
      timeout = setTimeout(later, wait - last)
    } else {
      timeout = null
      // 如果设定为immediate===true，因为开始边界已经调用过了此处无需调用
      if (!immediate) {
        result = func.apply(context, args)
        if (!timeout) context = args = null
      }
    }
  }

  return function(...args) {
    context = this
    timestamp = +new Date()
    const callNow = immediate && !timeout
    // 如果延时不存在，重新设定延时
    if (!timeout) timeout = setTimeout(later, wait)
    if (callNow) {
      result = func.apply(context, args)
      context = args = null
    }

    return result
  }
}

/**
 * This is just a simple version of deep copy
 * Has a lot of edge cases bug
 * If you want to use a perfect deep copy, use lodash's _.cloneDeep
 * @param {Object} source
 * @returns {Object}
 */
export function deepClone(source) {
  if (!source && typeof source !== 'object') {
    throw new Error('error arguments', 'deepClone')
  }
  const targetObj = source.constructor === Array ? [] : {}
  Object.keys(source).forEach(keys => {
    if (source[keys] && typeof source[keys] === 'object') {
      targetObj[keys] = deepClone(source[keys])
    } else {
      targetObj[keys] = source[keys]
    }
  })
  return targetObj
}

/**
 * @param {Array} arr
 * @returns {Array}
 */
export function uniqueArr(arr) {
  return Array.from(new Set(arr))
}

/**
 * @returns {string}
 */
export function createUniqueString() {
  const timestamp = +new Date() + ''
  const randomNum = parseInt((1 + Math.random()) * 65536) + ''
  return (+(randomNum + timestamp)).toString(32)
}

/**
 * Check if an element has a class
 * @param {HTMLElement} elm
 * @param {string} cls
 * @returns {boolean}
 */
export function hasClass(ele, cls) {
  return !!ele.className.match(new RegExp('(\\s|^)' + cls + '(\\s|$)'))
}

/**
 * Add class to element
 * @param {HTMLElement} elm
 * @param {string} cls
 */
export function addClass(ele, cls) {
  if (!hasClass(ele, cls)) ele.className += ' ' + cls
}

/**
 * Remove class from element
 * @param {HTMLElement} elm
 * @param {string} cls
 */
export function removeClass(ele, cls) {
  if (hasClass(ele, cls)) {
    const reg = new RegExp('(\\s|^)' + cls + '(\\s|$)')
    ele.className = ele.className.replace(reg, ' ')
  }
}

export function getFileType(type) {
  var type_str = ''
  if (type.length === 0) {
    return ''
  }
  var types = type.split('.')
  var file_type = types[types.length - 1]
  switch (file_type.toString().toLowerCase()) {
    // --文档-------------------------
    case 'doc':
      type_str = 'green_wendang_doc'
      break
    case 'docx':
      type_str = 'green_wendang_doc'
      break
    case 'xls':
      type_str = 'green_wendang_xls'
      break
    case 'xlsx':
      type_str = 'green_wendang_xls'
      break
    case 'ppt':
      type_str = 'green_wendang_ppt'
      break
    case 'pptx':
      type_str = 'green_wendang_ppt'
      break
    // --图片------------------------
    case 'jpg':
      type_str = 'green_wendang_jpg'
      break
    case 'jpeg':
      type_str = 'green_wendang_jpg'
      break
    case 'png':
      type_str = 'green_wendang_jpg'
      break
    case 'bmp':
      type_str = 'green_wendang_jpg'
      break
    case 'tif':
      type_str = 'green_wendang_jpg'
      break
    case 'ico':
      type_str = 'green_wendang_jpg'
      break
    // --视频------------------------
    case 'avi':
      type_str = 'green_wendang_shipin'
      break
    case 'mp4':
      type_str = 'green_wendang_shipin'
      break
    case 'wmv':
      type_str = 'green_wendang_shipin'
      break
    case 'rm':
      type_str = 'green_wendang_shipin'
      break
    case 'rmvb':
      type_str = 'green_wendang_shipin'
      break
    case 'mov':
      type_str = 'green_wendang_shipin'
      break
    case 'm4v':
      type_str = 'green_wendang_shipin'
      break
    case 'flv':
      type_str = 'green_wendang_shipin'
      break
    case 'asf':
      type_str = 'green_wendang_shipin'
      break
    case 'asx':
      type_str = 'green_wendang_shipin'
      break
    case '3gp':
      type_str = 'green_wendang_shipin'
      break
    case 'dat':
      type_str = 'green_wendang_shipin'
      break
    case 'mkv':
      type_str = 'green_wendang_shipin'
      break
    case 'vob':
      type_str = 'green_wendang_shipin'
      break
    default:
      type_str = 'greenwendang'
      break
  }

  return type_str
}

export function ConvertMenuState(parths) {
  var menuState = {
    add: false, // 添加
    edit: false, // 编辑
    delete: false, // 删除
    view: false, // 查看
    clear: false, // 清空
    enable: false, // 设置/启用
    disable: false, // 取消/禁用
    search: true, // 搜索
    upload: false, // 上传
    output: false, // 导出操作
    input: false, // 导入操作
    editPerm: false, // 分配权限
    setDefault: false, // 设置默认
    audit: false, // 审核
    cancelAudit: false, // 撤审
    release: false, // 文件下发
    other: true // 其他/下发
  }
  if (parths.length > 0) {
    parths.forEach(element => {
      switch (element.buttonType) {
        case 'add':
          menuState.add = true
          break
        case 'edit':
          menuState.edit = true
          break
        case 'view':
          menuState.view = true
          break
        case 'delete':
          menuState.delete = true
          break
        case 'audit':
          menuState.audit = true
          break
        case 'enable':
          menuState.enable = true
          break
        case 'disable':
          menuState.disable = true
          break
        case 'uplod':
          menuState.uplod = true
          break
        case 'input':
          menuState.input = true
          break
        case 'cancelAudit':
          menuState.cancelAudit = true
          break
        case 'release':
          menuState.release = true
          break
        case 'clear':
          menuState.clear = true
          break
      }
    })
  }
  return menuState
}
