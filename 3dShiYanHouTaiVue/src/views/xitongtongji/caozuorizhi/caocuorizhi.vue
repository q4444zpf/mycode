<template>
  <!-- 菜单：操作日志 -->
  <div class="app-container">
    <div class="filter-container">
    <!-- 搜索版块 -->
    <el-form ref="search" :model="search" class="search-form">
    <el-date-picker class="filter-item" v-model="search.riqi" type="daterange" value-format="yyyy-MM-dd" start-placeholder="开始日期" end-placeholder="结束日期" :default-time="['00:00:00', '23:59:59']"></el-date-picker>

      <el-button v-if="menuState.view" class="filter-item" type="primary" @click="query">查询</el-button>
      <el-button class="filter-item" @click="clearTable">清空</el-button>

    </el-form>

    <!-- 列表 -->
    <el-table :data="tableData.list" border style="width: 100%" ref="multipleTable" v-loading="loading" @selection-change="handleSelectionChange">
      <el-table-column type="index" align="center" label="序号" width="80px" :index="indexMethod"></el-table-column>
      <el-table-column prop="createTime" align="center" label="操作时间" ></el-table-column>
      <el-table-column prop="userName" align="center" label="操作人账户" ></el-table-column>
       <el-table-column prop="content" align="left" label="操作内容" ></el-table-column>
      <el-table-column prop="remark" align="left" label="接口" ></el-table-column>
      <el-table-column prop="loginIp" align="left" label="访问IP"></el-table-column>
    </el-table>

    <!-- 翻页 -->
    <div class="pagination">
      <el-pagination @current-change="handleCurrentChange" layout="prev, pager, next" :current-page="cur_page" :total="tableData.total"></el-pagination>
    </div>
  </div>
  </div>
</template>

<script>
import auth from '@/utils/auth'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'

import { getPage } from '@/api/shiyan/operationlog'
import _ from 'lodash'

export default {
  name: 'CodeManager',
  data() {
    return {
      // --按钮菜单-------
      menuState: {
        view: false, // 查询，清空
      },
      loading: false,
      url: '',
      tableData: {
        list: [],
        total: 0,
      },
      cur_page: 1,
      multipleSelection: [],
      search: {
        type: '',
        riqi: [],
      },
      
    }
  },
  created() {
    // 根据当前用户. 加载当前页面的按钮权限
    findButtonByUserId(this.$route.path).then((response) => {
      //   console.log('查询按钮权限：' + JSON.stringify(response))
      if (
        response.code === 20000 &&
        response.data &&
        response.data.length > 0
      ) {
        this.menuState = ConvertMenuState(response.data) // 处理各按钮显示状态
        // console.log('按钮状态：' + JSON.stringify(this.menuState))
      }
    })
    //
    this.getData()
  },
  computed: {},
  methods: {
    
    // 页码
    indexMethod(index) {
      return (this.cur_page - 1) * 10 + index + 1
    },
    // 分页导航
    handleCurrentChange(val) {
      this.cur_page = val
      this.getData()
    },
    clearTable() {
      this.search = {}
    },

    // 获取 easy-mock 的模拟数据
    getData() {
      var self = this
      self.loading = true
      var startTime = null
      var endTime = null
      if (self.search.riqi != null) {
        startTime = self.search.riqi[0]
        endTime = self.search.riqi[1]
      }

      getPage({
        pageNumber: self.cur_page,
        pageSize: 10,
        startTime: startTime,
        endTime: endTime
      })
        .then((res) => {
          self.loading = false
          console.log('查看：' + JSON.stringify(res))
          if (res.code === 20000) {
            self.tableData.list = res.data.records
            self.tableData.total = res.data.total
          } else {
            self.tableData.list = []
            self.tableData.total = 0
          }
        })
        .catch((res) => {
          self.loading = false
          // this.$message("请与管理员联系");
        })
    },
    // 查询
    query() {
      this.cur_page = 1
      this.getData()
    },

    // 选择
    handleSelectionChange(val) {
      this.multipleSelection = val
    },

    // 搜索input 上滑效果
  },
}
</script>

<style scoped>
.search-form {
  padding: 15px 0;
}
</style>
