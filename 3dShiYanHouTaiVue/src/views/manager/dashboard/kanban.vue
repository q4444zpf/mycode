<template>
  <!-- 分析 -->
<div class="app-container">

  <!-- 第三行 -->
  <div class="barthreebox">
    <!-- <div class="title">教学统计</div> -->
    <div class="barthree">

      <!-- 第1个图表 -->
      <div class="barbox">
        <div class="bar">
          <pie-chartrenyuan :chart-data="lb_Chart"></pie-chartrenyuan>
        </div>
      </div>
      <!-- 第2个图表 -->
      <div class="barbox">
        <div class="bar">
          <pie-chartrenyuan :chart-data="sy_Chart"></pie-chartrenyuan>
        </div>
      </div>
      <!-- 第3个图表 -->
      <div class="barbox">
        <div class="bar">
          <pie-chartrenyuan :chart-data="zy_Chart"></pie-chartrenyuan>
        </div>
      </div>
    </div>
  </div>

  <div class="top">
    <!-- 第1个图表 -->
    <div class="barbox">

      <div class="bar">
          <pie-chartrenyuan :chart-data="sz_Chart"></pie-chartrenyuan>
      </div>

    </div>
    <!-- 第2个图表 -->
    <div class="barbox">

      <div class="bar">
          <pie-chartrenyuan :chart-data="xk_Chart"></pie-chartrenyuan>
      </div>

    </div>
    <!-- 第3个图表 -->
    <div class="barbox">

      <div class="bar">
         <pie-chartrenyuan :chart-data="lx_Chart"></pie-chartrenyuan>
      </div>

    </div>
  </div>

</div>
</template>

<script>
import { mapState, mapGetters } from 'vuex'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import waves from '@/directive/waves' // waves directive
import { lbHuiZongs, yHuiZongs } from '@/api/shiyan/experiment'
import { HuiZongs } from '@/api/shiyan/experexerc'
import { zyHuiZongs } from '@/api/shiyan/teachmaterial'
import { xkHuiZongs } from '@/api/shiyan/procourses'
import { szHuiZongs } from '@/api/sys/user'
import { parseDate } from '@/utils'
import BarChartsren from '@/views/dashboard/components/BarChartsrenyuan'
import LineChartsHuJiao from '@/views/dashboard/components/LineChartsHuJiao'
import LineChartFuWuPaiDan from '@/views/dashboard/components/LineChartFuWuPaiDan'
import PieChartrenyuan from '@/views/dashboard/components/PieChartrenyuan'
import LineChartsHuJiaoZhongXin from '@/views/dashboard/components/LineChartsHuJiaoZhongXin'

// 1.1开课统计饼图
const lb_Chart = {
  seriesName: '实训类别统计',
  unit: '次',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']

}
// 1.2实训统计饼图
const sy_Chart = {
  seriesName: '实训统计',
  unit: '次',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']

}
// 1.3资源统计饼图
const zy_Chart = {
  seriesName: '资源统计',
  unit: '本',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']

}

// 2.1师资统计柱图
const sz_Chart = {
  seriesName: '师资统计',
  unit: '人',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']
}
// 2.2学科统计数据柱图
const xk_Chart = {
  seriesName: '学科统计',
  unit: '个',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']
}

// 2.3练习统计数据柱图
const lx_Chart = {
  barname: '项目使用',
  unit: '次',
  color: ['#fe7f02', '#049f51', '#fdc004'],
  Data: {
    seriesData: [
      { value: 16, name: '校' },
      { value: 28, name: '院' },
      { value: 39, name: '学年' },
      { value: 39, name: '学期' }
    ]
  },
  label: {
    normal: {
      position: 'inner',
      show: false
    }
  },

  radius: ['30%', '50%']
}

export default {
  name: 'Mengjin',
  components: {
    BarChartsren, LineChartsHuJiao, PieChartrenyuan, LineChartFuWuPaiDan, LineChartsHuJiaoZhongXin,
    Pagination
  },
  directives: { waves },
  data() {
    return { width: '', coord: '',
      activeName: 'first',
      lb_Chart: lb_Chart, // 2.1 师资统计柱图
      sy_Chart: sy_Chart, // 2.2 成绩统计柱图
      zy_Chart: zy_Chart, // 2.4 项目统计柱图
      sz_Chart: sz_Chart, // 1.1
      xk_Chart: xk_Chart, // 1.2
      lx_Chart: lx_Chart, // 1.3

      tableKey: 0,
      list: null,
      total: 0,
      renYuan: {} // 人员信息

    }
  },
  methods: {

  }
}
</script>

<style lang="scss" scoped>
.app-container{background-color: #f0f2f5;}
.top{  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;padding: 0;}
.top .barbox{flex: 1;margin: 0 10px 0 0;background-color: #fff;padding: 10px;}
.top .barbox:last-of-type{margin: 0;}
.top .barbox .title{color: #333;font-size: 16px;}
.top .barbox .num{font-size: 20px;padding: 10px 0 0 0;font-weight: bold;}
.top .barbox .bar{margin: 0;padding: 0;}
.top .barbox .note{color: #333;font-size: 14px;padding: 2px 0;}
.midbox{padding: 20px 0;}
.midbox .title{color: #1890fe;font-size: 22px;padding: 10px 0;}
.midbox .content{background-color: #fff;padding: 0 10px;}
 .barthreebox{padding: 10px 0;}
 .barthreebox .title{color: #1890fe;font-size: 22px;padding: 10px 0;}
.barthree{ display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;padding: 0;}

.barthree .barbox{flex: 1;margin: 0 10px 0 0;background-color: #fff;padding: 10px;}
.barthree .barbox:last-of-type{margin: 0;}
.barthree .barbox .bar{margin: 0;padding: 0;}

.barfourbox{display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;padding: 10px 0;width: 100%;}
 .barfourbox .barfour{ flex: 1;margin: 0 10px 0 0;padding: 0px;}
 .barfourbox .barfour:last-of-type{margin: 0;}
 .barfourbox .barfour .title{color: #1890fe;font-size: 22px;padding: 10px 0;}
 .barfourbox .barfour .bar{display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;width: 100%;
   margin: 0;padding: 10px;background-color: #fff;}
 .barfourbox .barfour .bar .left{flex: 1;}
</style>
