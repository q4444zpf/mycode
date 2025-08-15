<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-col :span="4">
        <el-input v-model="listQuery.realname" clearable class="filter-item" placeholder="真实名"></el-input>
      </el-col>
      <el-col :span="10">
        <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      </el-col>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" >
      <el-table-column type="selection" align="center" label="序号" width="55"></el-table-column>
      <el-table-column prop="username" align="center" label="公共观摩对象"></el-table-column>

      <el-table-column prop="realname" align="center" label="真实名称"></el-table-column>

      <el-table-column prop="experName" align="center" label="实训名称"></el-table-column>
       <el-table-column prop="loginTime" align="center" label="开始时间"></el-table-column>
       <el-table-column prop="vedioState" align="center" label="观摩状态" :formatter="formatterstate"></el-table-column>
       <el-table-column label="操作" align="center" width="150px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
           <el-button size="mini" type="primary"  @click="setVodieState(row)" >{{row.vedioState==0?'开启':'禁用'}}</el-button>
           <el-button size="mini" type="primary"  @click="openVedio(row)" :disabled="row.vedioState==0">观摩</el-button>
         </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->

    <el-dialog v-drag title="视频" :visible.sync="dialogVedioVisible" @close="closeVedio" width="800px">
      <div style="height: 400px;">
          <!-- 注意！必须为video标签 -->
          <video ref="video" controls autoplay  style="width: 100%;" muted="false"></video>
      </div>
      <div slot="footer" class="dialog-footer">
         <!-- <el-button type="primary" @click="setCorrect">批改</el-button> -->
        <el-button @click="closeVedio">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import FlvExtend from 'flv-extend'

import {
  // 学期
  getLoginList,
  setVodieState
} from '@/api/shiyan/student'
import { getuser } from '@/utils/auth'
import { export_json_to_excel } from '@/utils/Export2Excel'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import Checkbox from '../../my-components/tree-table/Checkbox/Checkbox.vue'
// import { findButtonByUserId } from '@/api/sys/permission'
export default {
  name: 'Shiyanlianxi',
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
      multipleSelection: [],
      userid: '',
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

      total: 1,
      FormLoading: false,
      listLoading: false,
      dialogVedioVisible: false,
      flv: null,
      listQuery: {

        realname: ''
      },
      selectDate: undefined,
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建'
      },

      states: [
        {
          value: 1,
          label: '开启'
        },
        {
          value: 0,
          label: '禁用'
        }
      ],
      dialogFormVisible: false
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    var user = getuser()
    // if (user.orgYuanId) {
    //   this.listQuery.orgYuanId = user.orgYuanId
    //   this.isorgYuanId = false
    // }
    // if (user.orgXiId) {
    //   this.listQuery.orgXiId = user.orgXiId
    //   this.isorgXiId = false
    // }
    // if (user.orgId) {
    //   this.listQuery.orgId = user.orgId
    //   this.isorgId = false
    // }
    // if (user.termId) {
    //   this.listQuery.termId = user.termId
    //   this.istermId = false
    // }
    // if (user.classId) {
    //   this.listQuery.classId = user.classId
    //   this.isclassId = false
    // }
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
    // // 学期
    // this.getXueqi()
    // // 年级
    // // 院
    // this.getyuan()
    // if (this.listQuery.orgYuanId) {
    //   this.getXi(this.listQuery.orgYuanId)
    //   if (this.listQuery.orgId) {
    //     this.getZhuanYe(this.listQuery.orgXiId)
    //   }
    //   this.getKeCheng(this.listQuery)
    //   this.getJiaoCai(this.listQuery)
    //   this.getZhang(this.listQuery)
    //   this.getJie(this.listQuery)
    //   this.getzhiShiDian(this.listQuery)
    // }
  },
  methods: {
    formatterstate(row, column, cellValue, index) {
      var vedioState1 = ''
      switch (row.vedioState) {
        case 1:
          vedioState1 = '启动'
          break
        case 0:
          vedioState1 = '未启动'
          break
      }
      return vedioState1
    },
    openVedio(row) {
      window.open(row.vedioUrl)
      // this.dialogVedioVisible = true
      // this.$nextTick(() => {
      //   this.playVideo(row.id, row.vedioUrl)
      // })
    },
    // openVedio(row) {
    //   this.dialogVedioVisible = true
    //   this.$nextTick(() => {
    //     this.playVideo(row.id, row.vedioUrl)
    //   })
    // },

    // playVideo(id, rtsp) {
    //   var protocol = window.location.protocol
    //   var domain = window.location.hostname
    //   console.log('domain', window.location.hostname)
    //   var url = rtsp
    //   // if (protocol === 'http:') {
    //   //   url = 'ws://' + domain + ':9999/rtsp'
    //   // } else {
    //   //   url = 'wss://' + domain + ':9998/rtsp'
    //   // }
    //   console.log('url', url)
    //   // 调用 init 方法初始化视频
    //   // init 方法的参数与 flvjs.createPlayer 相同，并返回 flvjs.player 实例
    //   var videoElement = this.$refs['video']
    //   console.log(videoElement)
    //   // 配置需要的功能
    //   const flv = new FlvExtend({
    //     element: videoElement, // *必传
    //     frameTracking: true, // 开启追帧设置
    //     updateOnStart: true, // 点击播放后更新视频
    //     updateOnFocus: true, // 获得焦点后更新视频
    //     reconnect: true, // 开启断流重连
    //     reconnectInterval: 0 // 断流重连间隔
    //   })
    //   this.player = flv.init(
    //     {
    //       type: 'flv',
    //       url: url,
    //       isLive: true
    //     },
    //     {
    //       enableStashBuffer: false, // 如果您需要实时（最小延迟）来进行实时流播放，则设置为false
    //       autoCleanupSourceBuffer: true, // 对SourceBuffer进行自动清理
    //       stashInitialSize: 128, // 减少首帧显示等待时长
    //       enableWorker: true // 启用分离的线程进行转换
    //     }
    //   )
    //   // 直接调用play即可播放
    //   this.player.play()
    // },
    closeVedio() {
      this.player.pause()
      this.dialogVedioVisible = false
    },
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    },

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
      this.listLoading = true

      getLoginList(this.listQuery).then(response => {
        this.listLoading = false
        if (response.code === 20000) {
          this.list = response.data
        } else {
          this.list = []
        }
      })
    },
    setVodieState(row) {
      this.listLoading = true
      var vodieState1 = 1
      if (row.vedioState == 1) {
        vodieState1 = 0
      }
      var obj = {
        id: row.id,
        vedioState: vodieState1
      }
      setVodieState(obj).then(response => {
        this.listLoading = true
        if (response.code === 20000) {
          this.getList()
          this.$notify({
            title: '提示',
            message: '修改成功',
            type: 'success',
            duration: 2000
          })
        } else {
          this.listLoading = false
          this.$notify({
            title: '提示',
            message: response.msg,
            type: 'error',
            duration: 2000
          })
        }
      })
    },
    // 查询按钮
    handleFilter() {
      this.listQuery.pageNumber = 1
      this.getList()
    },

    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        state: 1,
        currId: '',
        tmId: '',
        cid: '',
        chapterPid: '',
        kpId: ''
      }
    },

    setCorrect() {
      setCorrect(this.temp).then(response => {
        if (response.code === 20000) {
          this.dialogFormVisible = false
          this.getList()
        } else {
          this.$Message('批改失败')
        }
      })
    },



    // 打开修改对话框
    handleCheck(row) {
      this.resetTemp()
      this.temp = row

      getexperexerc(row.id).then(response => {
        if (response.code === 20000) {
          this.dialogFormVisible = true
          this.temp.experexercChildren = response.data.experexercChildren
        } else {
          this.termIdNme = []
        }
      })
    },

    formatJson(filterVal, jsonData) {
      return jsonData.map(v => filterVal.map(j => v[j]))
    }
  }
}
</script>
<style scoped>
.el-table thead th {
  background-color: #f8f8f8;
}

.el-table tr:hover {
  background: #f6faff;
}

.el-table th {
  font-size: 14px;
}

.el-table__row {
  display: inline-table;
  height: 30px;
}

.thead {
  padding: 20px 20px !important;
}

.table-diy {
  padding: 10px;
  border: 1px solid #d5d7da;
}

.table-diy td {
  border: 1px solid #d5d7da;
  padding: 10px 20px;
}
</style>
