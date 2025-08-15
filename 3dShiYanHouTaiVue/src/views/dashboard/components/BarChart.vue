<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
import router from '../../../router/index'

const animationDuration = 6000
const colorList = [
  '#B5C334',
  '#FCCE10',
  '#E87C25',
  '#C1232B',
  '#27727B',
  '#FE8463',
  '#9BCA63',
  '#FAD860',
  '#F3A43B',
  '#60C0DD',
  '#D7504B',
  '#C6E579',
  '#F4E001',
  '#F0805A',
  '#26C0C0'
]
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
    chartData: {
      type: Object,
      required: true
    },
    select: () => {
      o =>
        function() {
          console.log('出入参数')
        }
    }
  },
  data() {
    return {
      chart: null,
      title: ''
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
    setOptions({ legend, xAxis, Data, nextUrl, rotate, unit, params } = {}) {
      this.chart.setOption({
        title: {
          text: legend[0],
          x: 'left',
          // bottom: 5,
          top: 10,
          left: 30,
          textStyle: {
            fontSize: 14,
            color: '#fff',
            fontWeight: 'bolder' // 字体加粗
          }
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            // 坐标轴指示器，坐标轴触发有效
            type: 'shadow' // 默认为直线，可选为：'line' | 'shadow'
          },
          formatter: '{b} : {c} ' + unit
        },
        grid: {
          top: 60,
          left: '20',
          right: '20',
          bottom: 30,
          containLabel: true
        },
        xAxis: [
          {
            type: 'category',
            data: xAxis, // ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
            axisTick: {
              alignWithLabel: true
            },
            axisLine: {
              lineStyle: {
                type: 'solid',
                color: '#fff', // 左边线的颜色
                width: '1' // 坐标线的宽度
              }
            },
            axisLabel: {
              color: '#ffffff',
              interval: 0,
              rotate: rotate
            }
          }
        ],
        yAxis: [
          {
            type: 'value',
            axisTick: {
              show: false
            },
            axisLine: {
              lineStyle: {
                type: 'solid',
                color: '#fff', // 左边线的颜色
                width: '1' // 坐标线的宽度
              }
            },
            axisLabel: {
              color: '#ffffff',
              show: true,
              formatter: '{value}' + unit
            },
            // 网格样式
            splitLine: {
              show: false,
              lineStyle: {
                color: '#e6fdef',
                width: 1,
                type: 'solid'
              }
            }
          }
        ],
        // legend: {
        //   data: legend // ['pageA', 'pageB', 'pageC']
        // },
        series: [
          {
            name: legend[0],
            type: 'bar',
            // stack: 'vistors',
            barWidth: '30',
            itemStyle: {
              normal: {
                color: function(params) {
                  return colorList[params.dataIndex]
                },
                label: {
                  show: true,
                  position: 'top',
                  textStyle: {
                    color: '#ffffff'
                  }
                }
              }
            },
            data: Data.seriesData
          }
        ]
      })
      var _this = this
      this.chart.on('click', function(param) {
        _this.callParents(param.name)
      })
    },
    // 调用父组件
    callParents(name) {
      this.$emit('parentFunction', name)
    }
  }
}
</script>
