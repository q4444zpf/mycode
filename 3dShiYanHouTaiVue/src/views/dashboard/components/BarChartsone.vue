<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
// import router from '../../../router'
// import { constants } from 'crypto'

// // const animationDuration = 6000
// const colorList = [
//   '#87cefa',
//   '#ffd700',
//   '#6b8e23',
//   '#ff7f50',
//   '#da70d6',
//   '#32cd32',
//   '#cd5c5c',
//   '#00fa9a',
//   '#1e90ff',
//   '#ba55d3',
//   '#ff00ff',
//   '#7b68ee',
//   '#6495ed',
//   '#3cb371',
//   '#b8860b',
//   '#ff69b4',
//   '#ff6347',
//   '#ffa500',
//   '#40e0d0',
//   '#30e0e0'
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
      default: '350px'
    },
    chartData: {
      type: Object,
      required: true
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
    setOptions({
      barname,
      legend,
      xAxis,
      Data,
      nextUrl,
      rotate,
      unit,
      params
    } = {}) {
      const list = []
      var sum = []
      for (var i = 0; i < legend.length; i++) {
        const item = {
          name: legend[i],
          type: 'bar',
          stack: 'one', // 在一行
          barGap: 0,
          itemStyle: {
            // normal: {
            //   label: {
            //     show: true,
            //     position: "top",
            //     textStyle: {
            //       color: colorList[i] //'#1e90ff'
            //     }
            //   }
            // }
          },
          data: Data.seriesData[i].value
          // animationDuration
        }
        list.push(item)

        // --计算每个item总数
        var itemNumber = 0
        for (var j = 0; j < Data.seriesData[i].value.length; j++) {
          itemNumber += parseInt(Data.seriesData[i].value[j])
        }
        sum.push(itemNumber)
      }

      // var last = {
      //   name: "总计",
      //   type: "bar",
      //   stack: "one",
      //   label: {
      //     normal: {
      //       show: true,
      //       position: "top",
      //       textStyle: {
      //         color: "#000"
      //       },
      //       formatter: "{c}"
      //     }
      //   },
      //   data: [1, 0, 0, 0, 0, 0]
      // };
      // list.push(last);

      var Option = {
        title: {
          text: barname,
          //   // subtext: '纯属虚构',
          x: 'left',
          //   bottom: 10,
          top: 10,
          left: 30,
          textStyle: {
            // fontSize: 16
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
          }
          // formatter: '{b} : {c}'
        },
        // legend: {
        //   data: legend, // ['pageA', 'pageB', 'pageC']
        //   x: 'center',
        //   // left: 0,
        //   bottom: 10,
        //   textStyle: {
        //     color: '#fff'
        //     // fontSize: 16
        //   }
        // },
        grid: {
          top: 60,
          left: 20,
          right: 20,
          bottom: 20,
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

        series: list
      }

      // //加载页面时候替换最后一个series的formatter
      // var series = Option["series"];
      // //加载页
      // series[series.length - 1]["label"]["normal"]["formatter"] = "";

      this.chart.setOption(Option)
      var _this = this
      this.chart.on('click', function(param) {
        _this.callParents(param.name)
      })
    },
    // 调用父组件
    callParents(name) {
      this.$emit('barCharsOneFunction', name)
    }
  }
}
</script>
