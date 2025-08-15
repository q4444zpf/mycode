<template>
  <!-- -->
  <div class="app-container">
         <!-- 查询条件 -->
    <div class="filter-container">
 <el-date-picker
            v-model="listQuery.riqi"
            type="daterange"
            value-format="yyyy-MM-dd HH:mm:ss"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            :default-time="['00:00:00', '23:59:59']"
          ></el-date-picker>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
     </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column  prop="session"  align="center" label="SESSIONID"></el-table-column>
      <el-table-column  prop="principal"  align="center" label="Principal"></el-table-column>
      <el-table-column  prop="currTime"  align="center" label="访问时间"></el-table-column>
      <el-table-column  prop="lastTime"  align="center" label="最后访问时间"></el-table-column>
       <el-table-column  prop="ip"  align="center" label="访问ip地址"></el-table-column>
        <el-table-column  prop="num"  align="center" label="请求次数"></el-table-column>
   </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />

  </div>
</template>
<script>
import { mapGetters } from 'vuex'

import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
// import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Chengjichaxun',
  components: { Pagination },
  directives: {
    drag: {
      // 指令的定义
      bind: function(el) {
        const odiv = el // 获取当前元素
        el.onmousedown = e => {
          // 算出鼠标相对元素的位置
          const disX = e.clientX - odiv.offsetLeft
          const disY = e.clientY - odiv.offsetTop
          let left = ''
          let top = ''
          document.onmousemove = e => {
            // 用鼠标的位置减去鼠标相对元素的位置，得到元素的位置
            left = e.clientX - disX
            top = e.clientY - disY
            // 绑定元素位置到positionX和positionY上面
            // 移动当前元素
            odiv.style.left = left + 'px'
            odiv.style.top = top + 'px'
          }
          document.onmouseup = e => {
            document.onmousemove = null
            document.onmouseup = null
          }
        }
      }
    },
    // 注册一个局部的自定义指令 v-focus
    focus: {
      // 指令的定义
      inserted: function(el) {
        // 聚焦元素
        el.querySelector('input').focus()
      }
    }
  },
  data() {
    return {
      // --按钮菜单-------
      menuState: {
        add: false, // 添加
        edit: false, // 编辑
        delete: false, // 删除
        view: false, // 查看
        audit: false, // 审核
        input: false, // 导入
        output: false, // 导出
        upload: false, // 同步
        release: false // 下发
      },
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [],

      total: 0,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        riqi: [],
        pageNumber: 1,
        pageSize: 20
      },
      selectDate: undefined,
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建'
      },

      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
      },
      // ------------------------------------
      FangWuLeiBie: [], //
      // 时间
      pickerOptionsStart: {
        disabledDate(time) {
          return (
            time.getTime() > new Date(new Date().toLocaleDateString()).getTime()
          )
        }
      },
      shequList: []
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
  },
  methods: {
    init() {

    },
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    },
    // 搜索条件时间
    selectTime(obj) {
      if (obj == null) {
        this.listQuery.startDate = ''
        this.listQuery.endDate = ''
      }
    },
    // clearTable() {
    // },
    // 查询列表信息
    getList() {

    },
    // 查询按钮
    handleFilter() {
      this.listQuery.pageNumber = 1
      this.getList()
    }

    // ----------------------------------方法--------------------
    // 添加前数据初始化

  }
}
</script>
<style scoped>

</style>
