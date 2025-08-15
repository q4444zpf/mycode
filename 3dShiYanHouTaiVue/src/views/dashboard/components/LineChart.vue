<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
import router from '../../../router'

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
      default: '350px'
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
    setOptions({ legend, xAxis, Data, nextUrl, params } = {}) {
      this.chart.setOption({
        title: {
          text: legend[0],
          // subtext: '纯属虚构',
          x: 'center',
          // bottom: 10
          textStyle: {
            fontSize: 16
          },
          bottom: 10
          // top: 0
        },
        // backgroundColor: '#F7F7F7',
        xAxis: {
          data: xAxis, // ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        grid: {
          left: 10,
          right: 10,
          bottom: 40,
          top: 10,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          },
          padding: [5, 10]
        },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        // legend: {
        //   data: legend //["name1","name2"]
        // },
        series: [
          {
            name: legend[0], // "name1"
            itemStyle: {
              normal: {
                color: '#FF005A',
                lineStyle: {
                  color: '#FF005A',
                  width: 2
                }
              }
            },
            smooth: true,
            type: 'line',
            data: Data.seriesData,
            animationDuration: 2800,
            animationEasing: 'cubicInOut'
          }
          // ,{
          //   name: 'actual', // "name2"
          //   smooth: true,
          //   type: 'line',
          //   itemStyle: {
          //     normal: {
          //       color: '#3888fa',
          //       lineStyle: {
          //         color: '#3888fa',
          //         width: 2
          //       },
          //       areaStyle: {
          //         color: '#f3f8ff'
          //       }
          //     }
          //   },
          //   data: actualData,
          //   animationDuration: 2800,
          //   animationEasing: 'quadraticOut'
          // }
        ]
      })
      this.chart.on('click', function(param) {
        if (nextUrl.length > 0) {
          // 判断 nexurl数与那个列
          var url = ''
          for (var i = 0; i < nextUrl.length; i++) {
            if (nextUrl[i].name === param.name) {
              url = nextUrl[i].url
            }
          }
          // --在当前路径新窗口打开
          router.push({
            path: url,
            query: {
              id: param.name,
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
