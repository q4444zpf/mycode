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
    setOptions({ tooltip,series } = {}) {
      this.chart.setOption({
       tooltip: {
        formatter: '{a} <br/>{b} : {c}%'
        },
        series: [{
            name: series[0].name,
            type: 'gauge',
            radius: '90%',
            center : ['50%', '50%'],
            detail: {
                formatter: '{value}'
            },
            data:series[0].data
        //     data: [{
        //     value: 200,
        //     name: 'SCORE'
        // }]
        }]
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
