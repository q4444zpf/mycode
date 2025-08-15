<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import echarts from 'echarts'
// require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'
// import router from '../../../router'

// const animationDuration = 6000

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
      seriesName,
      legend,
      xAxis,
      Data,
      nextUrl,
      rotate,
      unit,
      params
    } = {}) {
      // Data:[{name:"name",date:[ { value: 335, name: "直达", selected: true }]},{name:"name",date:[ { value: 335, name: "直达" }]}]
      var option = {
        title: {
          text: seriesName,
          x: 'left',
          // bottom: 10,
          top: 10,
          left: 30,
          textStyle: {
            fontSize: 14,
            color: '#fff',
            fontWeight: 'bolder' // 字体加粗
          }
        },
        grid: {
          left: 15,
          right: 15,
          bottom: 0,
          // top: 90,
          containLabel: true
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b} : {c} ' + unit + ' ({d}%)'
          // formatter: "{a} <br/>{b}: {c} ({d}%)"
        },
        series: [
          {
            // name: Data[0].name,
            type: 'pie',
            selectedMode: 'single',
            radius: [0, '25%'],

            label: {
              normal: {
                position: 'inner'
              }
            },
            labelLine: {
              normal: {
                show: false
              }
            },
            data: Data[0].data
            // data: [
            //   { value: 335, name: "直达", selected: true },
            //   { value: 679, name: "营销广告" },
            //   { value: 1548, name: "搜索引擎" }
            // ]
          },
          {
            // name: Data[1].name,
            type: 'pie',
            radius: ['30%', '45%'],
            label: {
              normal: {
                // formatter: "{a|{a}}{abg|}\n{hr|}\n  {b|{b}：}{c}  {per|{d}%}  ",
                formatter: '{b} \n{hr|}\n {per| {c}' + unit + '({d}%})',
                // backgroundColor: "#eee",
                // borderColor: "#aaa",
                // borderWidth: 1,
                // borderRadius: 4,
                // shadowBlur:3,
                // shadowOffsetX: 2,
                // shadowOffsetY: 2,
                // shadowColor: '#999',
                // padding: [0, 7],
                rich: {
                  //   a: {
                  //     color: "#999",
                  //     lineHeight: 22,
                  //     align: "center"
                  //   },
                  //   // abg: {
                  //   //     backgroundColor: '#333',
                  //   //     width: '100%',
                  //   //     align: 'right',
                  //   //     height: 22,
                  //   //     borderRadius: [4, 4, 0, 0]
                  //   // },
                  hr: {
                    borderColor: '#aaa',
                    width: '100%',
                    borderWidth: 0.5,
                    height: 0
                  },
                  //   b: {
                  //     fontSize: 16,
                  //     lineHeight: 33
                  //   },
                  per: {
                    color: '#eee',
                    backgroundColor: '#334455',
                    padding: [2, 4],
                    borderRadius: 2
                  }
                }
              },
              textStyle: {
                fontSize: '8px'
              }
            },
            data: Data[1].data
            // data: [
            //   { value: 335, name: "直达" },
            //   { value: 310, name: "邮件营销" },
            //   { value: 234, name: "联盟广告" },
            //   { value: 135, name: "视频广告" },
            //   { value: 1048, name: "百度" },
            //   { value: 251, name: "谷歌" },
            //   { value: 147, name: "必应" },
            //   { value: 102, name: "其他" }
            // ]
          }
        ]
      }
      this.chart.setOption(option)
      var _this = this
      this.chart.on('click', function(param) {
        _this.callParents(param.name)
      })
    },
    // 调用父组件
    callParents(name) {
      this.$emit('piesFunction', name)
    }
  }
}
</script>
