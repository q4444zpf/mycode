export function currentWeekStr() {
  var currentDate = new Date()
  const year = currentDate.getFullYear()
  const month = currentDate.getMonth() + 1
  const w = currentDate.getDay()
  const d = currentDate.getDate()
  const monthStr =
		month === 1
		  ? '一'
		  : month === 2
		    ? '二'
		    : month === 3
		      ? '三'
		      : month === 4
		        ? '四'
		        : month === 5
		          ? '五'
		          : month === 6
		            ? '六'
		            : month === 7
		              ? '七'
		              : month === 8
		                ? '八'
		                : month === 9
		                  ? '九'
		                  : month === 10
		                    ? '十'
		                    : month === 11
		                      ? '十一'
		                      : '十二'
  const week = Math.ceil((d + 6 - w) / 7)
  return year + '年' + monthStr + '月第' + week + '周'
}

export function currentWeekDays() {
  const presentDate = new Date()
  const today = presentDate.getDay() !== 0 ? presentDate.getDay() : 7
  return Array.from(new Array(7), function(val, index) {
    return new Date(presentDate.getTime() - (today - index - 1) * 24 * 60 * 60 * 1000).getDate()
  })
}
export function currentDate() {
  var currentDate = new Date()
  const year = currentDate.getFullYear()
  const month = currentDate.getMonth() + 1
  const w = currentDate.getDay()
  const d = currentDate.getDate()
  const monthStr =
		month === 1
		  ? '一'
		  : month === 2
		    ? '二'
		    : month === 3
		      ? '三'
		      : month === 4
		        ? '四'
		        : month === 5
		          ? '五'
		          : month === 6
		            ? '六'
		            : month === 7
		              ? '七'
		              : month === 8
		                ? '八'
		                : month === 9
		                  ? '九'
		                  : month === 10
		                    ? '十'
		                    : month === 11
		                      ? '十一'
		                      : '十二'
  const week = Math.ceil((d + 6 - w) / 7)
  return { year: year, month: month, week: week, monthStr: monthStr, day: d }
}

export function nextWeek() {
  // 获取下周--年月周
  var currentDate = new Date()
  currentDate.setDate(currentDate.getDate() + 7)
  const w = currentDate.getDay()
  var c = 0

  var weekOfDay1 = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate())
  // 找下周一
  if (w === 0) {
    // 此处为下周日
    weekOfDay1 = new Date(weekOfDay1.setDate(weekOfDay1.getDate() - 6))
  } else {
    weekOfDay1 = new Date(weekOfDay1.setDate(weekOfDay1.getDate() - w + 1))
  }
  const year = weekOfDay1.getFullYear()
  const month = weekOfDay1.getMonth() + 1
  const w1 = weekOfDay1.getDay()
  const d = weekOfDay1.getDate()
  const monthStr =
		month === 1
		  ? '一'
		  : month === 2
		    ? '二'
		    : month === 3
		      ? '三'
		      : month === 4
		        ? '四'
		        : month === 5
		          ? '五'
		          : month === 6
		            ? '六'
		            : month === 7
		              ? '七'
		              : month === 8
		                ? '八'
		                : month === 9
		                  ? '九'
		                  : month === 10
		                    ? '十'
		                    : month === 11
		                      ? '十一'
		                      : '十二'

  // 算当前是第几周
  var week = 1

  // 获取年月1日
  const dateOfDay11 = new Date(year, month - 1, 1)
  // 1日当天为星期几
  const weekOfDay11 = dateOfDay11.getDay()
  // 获取星期1为第几天
  var week11day = weekOfDay11

  var week1day1 = null
  // 找当前的星期一是几号
  if (week11day == 0) {
    // 周日
    week1day1 = new Date(year, month - 1, 2)
  } else {
    week1day1 = new Date(dateOfDay11.setDate(dateOfDay11.getDate() - week11day + 1))
  }
  while (true) {
    if (
      week1day1.getFullYear() === weekOfDay1.getFullYear() &&
			week1day1.getMonth() === weekOfDay1.getMonth() &&
			week1day1.getDate() === weekOfDay1.getDate()
    ) {
      break
    }

    week1day1 = new Date(week1day1.setDate(week1day1.getDate() + 7))
    week++
  }
  return { year: year, month: month, week: week, monthStr: monthStr }
}

export function nextWeekDays() {
  // 获取下周--日期数组
  const presentDate = new Date()
  presentDate.setDate(presentDate.getDate() + 7)
  const today = presentDate.getDay() !== 0 ? presentDate.getDay() : 7
  return Array.from(new Array(7), function(val, index) {
    return new Date(presentDate.getTime() - (today - index - 1) * 24 * 60 * 60 * 1000).getDate()
  })
}

export function getWeekDays(year, month, week) {
  // 获取年月1日
  const dateOfDay1 = new Date(year, month - 1, 1)
  // 1日当天为星期几
  const weekOfDay1 = dateOfDay1.getDay()
  // 获取星期1为第几天
  var week1day = weekOfDay1
  // 找当前的星期一是几号
  if (weekOfDay1 == 0) {
    // 周日
    week1day = new Date(year, month - 1, 2)
  } else {
    week1day = new Date(dateOfDay1.setDate(dateOfDay1.getDate() - weekOfDay1 + 1))
  }
  var currentWeek = 1
  while (true) {
    if (week === currentWeek) {
      break
    }
    currentWeek++
    week1day = new Date(week1day.setDate(week1day.getDate() + 7))
  }
  // week1day为当前日期星期一的日期
  return Array.from(new Array(7), function(val, index) {
    var tempDate = new Date(week1day.getFullYear(), week1day.getMonth(), week1day.getDate())
    return new Date(tempDate.setDate(tempDate.getDate() + index))
  })
}

export function numberToChinese(number) {
  const monthStr =
		number === 1
		  ? '一'
		  : number === 2
		    ? '二'
		    : number === 3
		      ? '三'
		      : number === 4
		        ? '四'
		        : number === 5
		          ? '五'
		          : number === 6
		            ? '六'
		            : number === 7
		              ? '七'
		              : number === 8
		                ? '八'
		                : number === 9
		                  ? '九'
		                  : number === 10
		                    ? '十'
		                    : number === 11
		                      ? '十一'
		                      : '十二'
  return monthStr
}

export const monthOptions = [
  { label: '一月份', value: 1 },
  { label: '二月份', value: 2 },
  { label: '三月份', value: 3 },
  { label: '四月份', value: 4 },
  { label: '五月份', value: 5 },
  { label: '六月份', value: 6 },
  { label: '七月份', value: 7 },
  { label: '八月份', value: 8 },
  { label: '九月份', value: 9 },
  { label: '十月份', value: 10 },
  { label: '十一月份', value: 11 },
  { label: '十二月份', value: 12 }
]
export const monthOptions2 = [
  { label: '一', value: 1 },
  { label: '二', value: 2 },
  { label: '三', value: 3 },
  { label: '四', value: 4 },
  { label: '五', value: 5 },
  { label: '六', value: 6 },
  { label: '七', value: 7 },
  { label: '八', value: 8 },
  { label: '九', value: 9 },
  { label: '十', value: 10 },
  { label: '十一', value: 11 },
  { label: '十二', value: 12 }
]

export const yearOptions = () => {
  var options = []
  for (var i = 2019; i <= 2030; i++) {
    options.push({ label: i, value: i })
  }
  return options
}
export const weekOptions = () => {
  var options = [
    { label: '1', value: 1 },
    { label: '2', value: 2 },
    { label: '3', value: 3 },
    { label: '4', value: 4 },
    { label: '5', value: 5 },
    { label: '6', value: 6 }
  ]

  return options
}
export function formatDate(date, fmt) {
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
    's+': date1.getSeconds(), // 秒
    'q+': Math.floor((date1.getMonth() + 3) / 3), // 季度
    S: date1.getMilliseconds() // 毫秒
  }
  if (/(y+)/.test(fmt)) fmt = fmt.replace(RegExp.$1, (date1.getFullYear() + '').substr(4 - RegExp.$1.length))
  for (var k in o) {
    if (new RegExp('(' + k + ')').test(fmt)) {
      fmt = fmt.replace(RegExp.$1, RegExp.$1.length === 1 ? o[k] : ('00' + o[k]).substr(('' + o[k]).length))
    }
  }
  return fmt
}
/**
 * 当前月默认时间段
 */
export function currentMonthDefaultQuantum() {
  const date1 = new Date()
  var year = date1.getFullYear()
  var month = date1.getMonth()
  const date0 = new Date(year, month, 1)
  return [date0, date1]
}
/**
 * 当前年默认时间段
 */
export function currentYearDefaultQuantum() {
  let date1 = new Date()
  var year = date1.getFullYear()
  var month = date1.getMonth()
  date1 = new Date(year, month, 1)
  const date0 = new Date(year, 0, 1)
  return [date0, date1]
}
/**
 * 当前年默认时间段
 */
export function currentMonthFirstDay() {
  const date1 = new Date()
  var year = date1.getFullYear()
  var month = date1.getMonth()
  const date0 = new Date(year, month, 1)
  return date0
}
