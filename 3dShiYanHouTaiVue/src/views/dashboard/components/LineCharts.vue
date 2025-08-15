<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
import router from '../../../router'
const colorList = [
  '#87cefa',
  '#ffd700',
  '#6b8e23',
  '#ff7f50',
  '#da70d6',
  '#32cd32',
  '#cd5c5c',
  '#00fa9a',
  '#1e90ff',
  '#ba55d3',
  '#ff00ff',
  '#7b68ee',
  '#6495ed',
  '#3cb371',
  '#b8860b',
  '#ff69b4',
  '#ff6347',
  '#ffa500',
  '#40e0d0',
  '#30e0e0'
]
// const colorList1 = [
//   '#C1232B',
//   '#B5C334',
//   '#FCCE10',
//   '#E87C25',
//   '#27727B',
//   '#FE8463',
//   '#9BCA63',
//   '#FAD860',
//   '#F3A43B',
//   '#60C0DD',
//   '#D7504B',
//   '#C6E579',
//   '#F4E001',
//   '#F0805A',
//   '#26C0C0'
// ]
// const colorList2 = [
//   '#2F9323',
//   '#D9B63A',
//   '#2E2AA4',
//   '#9F2E61',
//   '#4D670C',
//   '#BF675F',
//   '#1F814A',
//   '#357F88',
//   '#673509',
//   '#310937',
//   '#1B9637',
//   '#F7393C'
// ]

export default {
  mixins: [resize],
  props: {
    className: {
      type: String,
      default: 'chart'
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      default: '385px'
    },
    autoResize: {
      type: Boolean,
      default: true
    },
    chartData: {
      type: Object,
      required: true
    },
    nextUrl: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      chart: null
    }
  },
  watch: {
    chartData: {
      deep: true,
      handler(val) {
        this.setOptions(val)
      }
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.initChart()
    })
  },
  beforeDestroy() {
    if (!this.chart) {
      return
    }
    this.chart.dispose()
    this.chart = null
  },
  methods: {
    initChart() {
      this.chart = echarts.init(this.$el, 'macarons')
      this.setOptions(this.chartData)
    },
    setOptions({ name, legend, xAxis, Data, nextUrl, unit, params } = {}) {
      const list = []
      for (var i = 0; i < legend.length; i++) {
        const item = {
          name: legend[i], // "name1"
          itemStyle: {
            normal: {
              color: colorList[i],
              lineStyle: {
                color: colorList[i],
                width: 2
              }
            }
          },
          // smooth: true,
          type: 'line',
          stack: '总量', // 叠加
          areaStyle: {}, // 叠加区域颜色
          data: Data.seriesData[i].value,
          animationDuration: 2800,
          animationEasing: 'cubicInOut'
        }
        list.push(item)
      }

      this.chart.setOption({
        title: {
          text: name,
          // subtext: '纯属虚构',
          x: 'center',
          bottom: 10,
          // top: 5,
          textStyle: {
            fontSize: 16
          }
        },
        // backgroundColor: '#F7F7F7',
        xAxis: {
          data: xAxis, // ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
          boundaryGap: false,
          axisTick: {
            show: false
          }
          // axisLabel: {
          //   interval: 0,
          //   rotate: 40
          // }
        },
        grid: {
          left: 10,
          right: 10,
          bottom: 50,
          top: 40,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          },
          padding: [5, 10]
          // formatter: '{a} {b} : {c} ' + unit
        },
        yAxis: {
          axisTick: {
            show: false
          },
          axisLabel: {
            show: true,
            formatter: '{value}' + unit
          }
        },
        legend: {
          data: legend // ["name1","name2"]
        },
        series: list
      })
      this.chart.on('click', function(param) {
        if (nextUrl.length > 0) {
          // 判断 nexurl数与那个列
          var url = ''
          for (var i = 0; i < nextUrl.length; i++) {
            if (nextUrl[i].name === param.seriesName) {
              url = nextUrl[i].url
            }
          }
          // --在当前路径新窗口打开
          router.push({
            path: url,
            query: {
              id: param.seriesName,
              start: params.start,
              end: params.end
            }
          })
          // --在最外层新窗口打开
          // let routeUrl = router.resolve({
          //   path: './situationMapZhiDui',
          //   query: { id: 96 }
          // })
          // window.open(routeUrl.href, '_blank')

          // 方法1：<router-link :to="{ name: 'details',params: { id: 123 }}">点击按钮</router-link>
          // 方法2：this.$router.push({name:'details',params:{id:123}})
          // 方法3: this.$router.push({name:'detail',params:{id:123,name:'lisi'}})
        }
      })
    }
  }
}
</script>
