<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
// import router from '../../../router'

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
    }
  },
  data () {
    return {
      chart: null
    }
  },
  watch: {
    chartData: {
      deep: true,
      handler (val) {
        this.setOptions(val)
      }
    }
  },
  mounted () {
    this.$nextTick(() => {
      this.initChart()
    })
  },
  beforeDestroy () {
    if (!this.chart) {
      return
    }
    this.chart.dispose()
    this.chart = null
  },
  methods: {
    initChart () {
      this.chart = echarts.init(this.$el, 'macarons')
      this.setOptions(this.chartData)
    },
    setOptions ({
      title,
      legend,
      seriesName,
      Data,
      nextUrl,
      unit,
      params
    } = {}) {
      this.chart.setOption({
        title: title,
        grid: {
          left: 10,
          right: 10,
          bottom: 10,
          top: 30
          // containLabel: true
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b} : {c} ' + unit + ' ({d}%)'
          // formatter: '{a} <br/>{b} : {c} ({d}%)'
        },
        legend: {
          right: '10',
          top: '10',
          data: legend, // ['Industries', 'Technology', 'Forex', 'Gold', 'Forecasts']
          textStyle: {
            // fontSize: 14,
            color: '#fff'
            // fontWeight: 'bolder' // 字体加粗
          }
        },
        series: [
          {
            name: seriesName, // 'WEEKLY WRITE ARTICLES',
            type: 'pie',
            // roseType: 'radius',
            radius: [0, 75],
            center: ['50%', '50%'],
            data: Data.seriesData,
            // [
            //   { value: 320, name: 'Industries' },
            //   { value: 240, name: 'Technology' },
            //   { value: 149, name: 'Forex' },
            //   { value: 100, name: 'Gold' },
            //   { value: 59, name: 'Forecasts' }
            // ],

            animationEasing: 'cubicInOut',
            animationDuration: 2600,
            label: {
              normal: {
                // formatter: '{a|{a}}{abg|}\n{hr|}\n  {b|{b}：}{c} \n{hr|}\n  {per|{d}%}  ',
                formatter: '{b|{b}：}{c} ' + unit + ' {per|{d}%}  ',
                // backgroundColor: '#eee',
                // borderColor: '#aaa',
                // borderWidth: 1,
                // borderRadius: 4,
                // shadowBlur:3,
                // shadowOffsetX: 2,
                // shadowOffsetY: 2,
                // shadowColor: '#999',
                padding: [0, 7],
                rich: {
                  // a: {
                  //   color: '#999',
                  //   lineHeight: 22,
                  //   align: 'center'
                  // },
                  // abg: {
                  //     backgroundColor: '#333',
                  //     width: '100%',
                  //     align: 'right',
                  //     height: 22,
                  //     borderRadius: [4, 4, 0, 0]
                  // },
                  hr: {
                    borderColor: '#aaa',
                    width: '100%',
                    borderWidth: 0.5,
                    height: 0
                  },
                  b: {
                    fontSize: 12,
                    lineHeight: 33
                  },
                  per: {
                    color: '#eee',
                    backgroundColor: '#334455',
                    padding: [2, 4],
                    borderRadius: 2
                  }
                }
              }
            }
          }
        ]
      })
      var _this = this
      this.chart.on('click', function (param) {
        // console.log('选择：' + JSON.stringify(param.data))
        _this.callParents(param.data)
      })
    },
    // 调用父组件
    callParents (data) {
      // console.log('调用：' + name)
      this.$emit('piecharChildFunction', data)
    }
  }
}
</script>
