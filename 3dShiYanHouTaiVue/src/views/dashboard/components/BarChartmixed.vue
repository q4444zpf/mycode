<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
// import router from '../../../router'

// const animationDuration = 6000
// const colorList = [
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
      seriesName,
      legend,
      xAxis,
      Data,
      nextUrl,
      rotate,
      unit,
      params,
      max
    } = {}) {
      var option = {
        title: {
          text: seriesName,
          // x: "left",
          // bottom: 5,
          top: 5,
          left: 30,
          textStyle: {
            fontSize: 14,
            color: '#fff',
            fontWeight: 'bolder' // 字体加粗
          }
        },
        grid: {
          top: 80,
          left: '20',
          right: '20',
          bottom: 35,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'line',
            crossStyle: {
              // color: "#999"
            }
          }
        },
        // toolbox: {
        //   feature: {
        //     dataView: { show: true, readOnly: false },
        //     magicType: { show: true, type: ["line", "bar"] },
        //     restore: { show: true },
        //     saveAsImage: { show: true }
        //   }
        // },
        legend: {
          data: legend,
          bottom: 20,
          textStyle: {
            fontSize: 14,
            color: '#fff'
            // fontWeight: 'bolder' // 字体加粗
          }
        },
        xAxis: [
          {
            type: 'category',
            data: xAxis,
            axisPointer: {
              type: 'shadow'
            },
            axisLine: {
              lineStyle: {
                type: 'solid',
                color: '#fff', // 左边线的颜色
                width: '1' // 坐标线的宽度
              }
            },
            axisLabel: {
              color: '#fff',
              interval: 0,
              rotate: rotate
            }
          }
        ],
        yAxis: [
          {
            type: 'value',
            name: '营房数量',
            top: 10,
            min: 0,
            max: max,
            interval: 10,
            axisLabel: {
              formatter: '{value} 栋'
            }, // 网格样式
            axisLine: {
              lineStyle: {
                type: 'solid',
                color: '#fff', // 左边线的颜色
                width: '1' // 坐标线的宽度
              }
            },

            splitLine: {
              show: false,
              lineStyle: {
                color: '#e6fdef',
                width: 1,
                type: 'solid'
              }
            }
          },
          {
            type: 'value',
            name: '电气火灾报警次数',
            top: 10,
            min: -1,
            max: 5,
            interval: 1,
            axisLabel: {
              formatter: '{value} 次'
            }, // 网格样式
            axisLine: {
              lineStyle: {
                type: 'solid',
                color: '#fff', // 左边线的颜色
                width: '1' // 坐标线的宽度
              }
            },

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
        series: [
          {
            name: Data[0].name,
            type: 'bar',
            barWidth: '30',
            itemStyle: {
              normal: {
                // 好，这里就是重头戏了，定义一个list，然后根据所以取得不同的值，这样就实现了，
                // color: function(params) {
                //   return colorList[params.dataIndex];
                // }, //以下为是否显示，显示位置和显示格式的设置了
                label: {
                  show: true,
                  position: 'top',
                  formatter: '{c}',
                  // formatter: "{b}\n{c}"
                  textStyle: {
                    color: '#fff'
                  }
                }
              }
            },
            data: Data[0].data
          },
          {
            name: Data[1].name,
            type: 'line',
            barWidth: '30',
            yAxisIndex: 1,
            itemStyle: {
              normal: {
                // 好，这里就是重头戏了，定义一个list，然后根据所以取得不同的值，这样就实现了，
                color: '#fff'
              }
            },
            data: Data[1].data
          }
        ]
      }

      this.chart.setOption(option)
      var _this = this
      this.chart.on('click', function (param) {
        _this.callParents(param.name)
      })
    },
    // 调用父组件
    callParents (name) {
      this.$emit('mixedFunction', name)
    }
  }
}
</script>
