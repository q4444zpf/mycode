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
            <LineChartFuWuPaiDan :chartData="lb_Chart"></LineChartFuWuPaiDan>
          </div>
        </div>
        <!-- 第2个图表 -->
        <div class="barbox">
        <div class="bar">
          <!-- <pie-chartrenyuan :chart-data="sz_Chart"></pie-chartrenyuan> -->
          <LineChartFuWuPaiDan :chartData="sy_Chart" />
        </div>
      </div>
        <!-- 第3个图表 -->
        <div class="barbox">
          <div class="bar">
            <LineChartFuWuPaiDan :chartData="zy_Chart"></LineChartFuWuPaiDan>
          </div>
        </div>
      </div>
    </div>

    <div class="top">
      <!-- 第1个图表 -->
      <div class="barbox">

        <div class="bar">
          <!-- <pie-chartrenyuan :chart-data="sz_Chart"></pie-chartrenyuan> -->
          <LineChartFuWuPaiDan :chartData="chartData" />
        </div>

      </div>
      <!-- 第2个图表 -->
      <div class="barbox">

        <div class="bar">
          <LineChartFuWuPaiDan :chartData="xk_Chart" />
          <!-- <pie-chartrenyuan :chart-data="xk_Chart"></pie-chartrenyuan> -->
        </div>

      </div>
      <!-- 第3个图表 -->
      <div class="barbox">

        <div class="bar">
          <LineChartFuWuPaiDan :chartData="lx_Chart" />
          <!-- <pie-chartrenyuan :chart-data="lx_Chart"></pie-chartrenyuan> -->
        </div>

      </div>
    </div>

  </div>
</template>

<script>
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import waves from '@/directive/waves' // waves directive
import { lbHuiZongs, yHuiZongs } from '@/api/shiyan/experiment'
import { getAnalysis, manCount, AchievementAnx, avgYear } from '@/api/shiyan/examininfo'
import { manCount1, ScoreAnx, avgTitle } from '@/api/shiyan/experexerc'
import { zyHuiZongs } from '@/api/shiyan/teachmaterial'
import { xkHuiZongs } from '@/api/shiyan/procourses'
import { szHuiZongs } from '@/api/sys/user'
import BarChartsren from '@/views/dashboard/components/BarChartsrenyuan'
import LineChartsHuJiao from '@/views/dashboard/components/LineChartsHuJiao'
import LineChartFuWuPaiDan from '@/views/dashboard/components/LineChartFuWuPaiDan'
import PieChartrenyuan from '@/views/dashboard/components/PieChartrenyuan'
import LineChartsHuJiaoZhongXin from '@/views/dashboard/components/LineChartsHuJiaoZhongXin'

const lb_Chart = {
  title: ['理论成绩等级分布'],
  xAxis: ['优', '良', '差'],
  series: ['2', '6', '0']
}
const sy_Chart = {
  title: ['理论成绩分析'],
  xAxis: ['平均分', '最高分', '最低分'],
  series: ['2', '6', '0']
}

// 1.3资源统计饼图
const zy_Chart = {
  title: ['理论场次成绩分析'],
  xAxis: [],
  series: []
}

const achievementData = {
  title: ['实验成绩等级分布'],
  xAxis: ['优', '良', '差'],
  series: ['2', '6', '0']
}

// 2.2学科统计数据柱图
const xk_Chart = {
  title: ['实验成绩分析'],
  xAxis: ['平均分', '最高分', '最低分'],
  series: ['2', '6', '0']

}

// 2.3练习统计数据柱图
const lx_Chart = {
  title: ['实验平均成绩分析'],
  xAxis: [],
  series: []
}

export default {
  name: 'Mengjin',
  components: {
    BarChartsren,
    LineChartsHuJiao,
    PieChartrenyuan,
    LineChartFuWuPaiDan,
    LineChartsHuJiaoZhongXin,
    Pagination
  },
  directives: { waves },
  data() {
    return {
      width: '',
      coord: '',
      activeName: 'first',
      lb_Chart: lb_Chart, // 2.1 师资统计柱图
      sy_Chart: sy_Chart, // 2.2 成绩统计柱图
      zy_Chart: zy_Chart, // 2.4 项目统计柱图
      xk_Chart: xk_Chart, // 1.2
      lx_Chart: lx_Chart, // 1.3
      chartData: achievementData, // 2.4 项目统计柱图
      tableKey: 0,
      list: null,
      total: 0,
      renYuan: {}, // 人员信息,
      listQuery: {}
    }
  },
  created() {
    this.getlb()
    this.getAnalysisMath1()
    this.getzy()
    this.getxk()
    this.getlx()

    this.getAnalysisMath()
  },
  methods: {
    getAnalysisMath() {
      ScoreAnx().then((res) => {
        if (res.success) {
          this.chartData.series = []
          this.chartData.series.push(res.data.avgScore)
          this.chartData.series.push(res.data.maxScore)
          this.chartData.series.push(res.data.minScore)
        }
      })
    },

    getAnalysisMath1() {
      AchievementAnx().then((res) => {
        if (res.success) {
          this.sy_Chart.series = []
          this.sy_Chart.series.push(res.data.avgAchievement)
          this.sy_Chart.series.push(res.data.maxAchievement)
          this.sy_Chart.series.push(res.data.minAchievement)
        }
      })
    },
    getlb() {
      manCount().then((res) => {
        if (res.success) {
          this.lb_Chart.series = []
          this.lb_Chart.series.push(res.data.maxcount)
          this.lb_Chart.series.push(res.data.midcount)
          this.lb_Chart.series.push(res.data.mincount)
        }
      })
    },

    getzy() {
      avgYear().then((response) => {
        if (response.code === 20000) {
          var list = response.data
          this.zy_Chart.xAxis = []
          this.zy_Chart.series = []
          for (var i = 0; i < list.length; i++) {
            this.zy_Chart.xAxis.push(list[i].stuYear)

            this.zy_Chart.series.push(list[i].avgAchievement)
          }
        } else {
          this.zy_Chart.xAxis = []
          this.zy_Chart.series = []
        }
      })
    },

    getxk() {
      manCount1().then((res) => {
        if (res.success) {
          this.xk_Chart.series = []
          this.xk_Chart.series.push(res.data.maxcount)
          this.xk_Chart.series.push(res.data.midcount)
          this.xk_Chart.series.push(res.data.mincount)
        }
      })
    },
    getlx() {
      avgTitle().then((response) => {
        if (response.code === 20000) {
          var list = response.data
          this.lx_Chart.xAxis = []
          this.lx_Chart.series = []
          for (var i = 0; i < list.length; i++) {
            this.lx_Chart.xAxis.push(list[i].title)

            this.lx_Chart.series.push(list[i].avgScore)
          }
        } else {
          this.lx_Chart.xAxis = []
          this.lx_Chart.series = []
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.app-container {
  background-color: #f0f2f5;
}
.top {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;
  padding: 0;
}
.top .barbox {
  flex: 1;
  margin: 0 10px 0 0;
  background-color: #fff;
  padding: 10px;
}
.top .barbox:last-of-type {
  margin: 0;
}
.top .barbox .title {
  color: #333;
  font-size: 16px;
}
.top .barbox .num {
  font-size: 20px;
  padding: 10px 0 0 0;
  font-weight: bold;
}
.top .barbox .bar {
  margin: 0;
  padding: 0;
}
.top .barbox .note {
  color: #333;
  font-size: 14px;
  padding: 2px 0;
}
.midbox {
  padding: 20px 0;
}
.midbox .title {
  color: #1890fe;
  font-size: 22px;
  padding: 10px 0;
}
.midbox .content {
  background-color: #fff;
  padding: 0 10px;
}
.barthreebox {
  padding: 10px 0;
}
.barthreebox .title {
  color: #1890fe;
  font-size: 22px;
  padding: 10px 0;
}
.barthree {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;
  padding: 0;
}

.barthree .barbox {
  flex: 1;
  margin: 0 10px 0 0;
  background-color: #fff;
  padding: 10px;
}
.barthree .barbox:last-of-type {
  margin: 0;
}
.barthree .barbox .bar {
  margin: 0;
  padding: 0;
}

.barfourbox {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;
  padding: 10px 0;
  width: 100%;
}
.barfourbox .barfour {
  flex: 1;
  margin: 0 10px 0 0;
  padding: 0px;
}
.barfourbox .barfour:last-of-type {
  margin: 0;
}
.barfourbox .barfour .title {
  color: #1890fe;
  font-size: 22px;
  padding: 10px 0;
}
.barfourbox .barfour .bar {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  justify-content: flex-start;
  width: 100%;
  margin: 0;
  padding: 10px;
  background-color: #fff;
}
.barfourbox .barfour .bar .left {
  flex: 1;
}
</style>
