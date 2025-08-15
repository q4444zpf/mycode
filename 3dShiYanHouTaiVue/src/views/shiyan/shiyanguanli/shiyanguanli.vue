<template>
  <!-- -->
  <div class="app-container">
         <!-- 查询条件 -->
    <div class="filter-container">
       <el-row>
     <el-col :span="4">
      <el-input v-model="listQuery.name" clearable  class="filter-item" placeholder="关键字"></el-input>
      </el-col>
          <!-- <el-col :span="3" v-show="isorgYuanId">
              <el-select v-model="listQuery.orgYuanId" placeholder="请选择院" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)">
                <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
              </el-col>
            <el-col :span="3" v-show="isorgXiId">
             <el-select v-model="listQuery.orgXiId" placeholder="请选择系" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
                <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
          <el-col :span="3"  v-show="isorgId">
            <el-select v-model="listQuery.orgId" placeholder="请选择专业" clearable class="filter-item"  @change="getKeCheng(listQuery)" >
                <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
            <el-col :span="3" v-show="isclassId">
             <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id"  />
              </el-select>
            </el-col>
           <el-col :span="3">
               <el-select v-model="listQuery.currId" placeholder="请选择课程" clearable class="filter-item" >
              <el-option v-for="item in currIdName" :key="item.id" :label="item.currName" :value="item.id" />
            </el-select>
            </el-col> -->
            <el-col :span="3">
            <el-select v-model="listQuery.state" placeholder="请选择状态" clearable class="filter-item" >
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-col>
            <el-col  :span="6">
              <el-button v-if="menuState.view" class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
              <el-button v-if="menuState.add"  class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
           </el-col>
    </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" :rules='rules' v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
       <!-- <el-table-column prop="orgId" align="center" label="专业"  width="150" :formatter="formatterOrg"></el-table-column>
       <el-table-column prop="className" align="center" label="年级"  width="100"></el-table-column>
      <el-table-column prop="currName" align="center" label="课程"  width="100"></el-table-column> -->
      <el-table-column prop="experName" align="center" label="实训名称"  width="150"></el-table-column>
      <el-table-column prop="ecName" align="center" label="实训类别" width="100"></el-table-column>
      <!-- <el-table-column prop="username"  align="center"  label="负责人" width="100"></el-table-column> -->
      <el-table-column prop="phone"  align="center"  label="联系电话" width="120"></el-table-column>
      <el-table-column prop="dzcount" align="center" label="点赞数">
        <template slot-scope="{row}">
          <!-- <el-link @click="view(row.id,1)" type="success">{{row.dzcount}}</el-link> -->
          <el-button @click="view(row.id,1)" type="success">{{row.dzcount}}</el-button>
       </template>
      </el-table-column>
       <el-table-column prop="sccount" align="center" label="收藏数">
         <template slot-scope="{row}">
          <!-- <el-link @click="view(row.id,2)" type="success">{{row.sccount}}</el-link> -->
          <el-button @click="view(row.id,2)" type="success">{{row.sccount}}</el-button>
       </template>
       </el-table-column>
        <el-table-column prop="sccount" align="center" label="评论数">
         <template slot-scope="{row}">
          <!-- <el-link @click="view(row.id,3)" type="success">{{row.plcount}}</el-link> -->
          <el-button  @click="view(row.id,3)" type="success">{{row.plcount}}</el-button>
       </template>
         </el-table-column>
         <el-table-column prop="pfcount" align="center" label="评分数">
           <template slot-scope="{row}">
          <!-- <el-link @click="view(row.id,4)" type="success">{{row.pfcount}}</el-link> -->
          <el-button @click="view(row.id,4)" type="success">{{row.pfcount}}</el-button>
       </template>
         </el-table-column>
       <el-table-column prop="isRecommend" align="center" label="推荐状态" :formatter="formatrecomment"></el-table-column>
        <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
         <el-table-column prop="createTime" align="center" label="发布时间" width="150px"></el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
           <!-- <el-button size="mini" type="success" @click="open(row)">实训查看</el-button> -->
          <el-button size="mini" type="primary" @click="tuijian(row)">{{row.isRecommend==1?'取消推荐':'推荐'}}</el-button>
      </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
 <!-- 添加和修改 -->
    <el-dialog  :title="title" :visible.sync="dialogFormVisible" width="1000px" :close-on-click-modal="false">
      <el-table  :data="childs" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod1"></el-table-column>
       <el-table-column prop="realname" align="center" label="学员"  width="150" ></el-table-column>
       <el-table-column prop="sno" align="center" label="职工员"  width="100"></el-table-column>
       <el-table-column prop="sourceName" align="center" label="实训名称"  width="160"></el-table-column>
       <el-table-column prop="contern" align="center" label="评价内容"  width="150"  v-if="typeid==3"></el-table-column>
        <el-table-column prop="score" align="center" label="评分"  width="150" v-if="typeid==4">
           <template slot-scope="{row}">
         <el-rate show-text v-model="row.score"></el-rate>
      </template>
        </el-table-column>
      <el-table-column prop="createTime" align="center" label="创建时间"  width="160"></el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width"  v-if="typeid===3">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" v-if="row.commentList!=null&&row.commentList.length<=0" @click="huifu(row,1)">回复</el-button>
          <el-button size="mini" type="success" v-if="row.commentList!=null&&row.commentList.length>0" @click="huifu(row,2)">查看回复</el-button>
      </template>
      </el-table-column>
    </el-table>
     <pagination v-show="total1>0" :total="total1" :page.sync="listQuery1.pageNumber" :limit.sync="listQuery1.pageSize" @pagination="view(sourceId,typeid)" />
    </el-dialog>

     <el-dialog  title="回复" :visible.sync="dialogFormVisible1" width="600px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" label-position="right" label-width="150px" :rules="rules" class="data-formline">
        <el-row>
          <el-col :span="12">
            <el-form-item  prop="ecName">
              <span slot="label">回复人：</span>
              <el-input v-model="temp.realname" placeholder="回复人" maxlength="125" class="addinputwidth" clearable  style="width:300px" disabled/>
            </el-form-item>
          </el-col>
        </el-row>
         <el-row>
          <el-col :span="12">
            <el-form-item  prop="remark" >
              <span slot="label">回复内容：</span>
              <el-input v-model="temp.contern" placeholder="回复内容" :rows="5" type="textarea" class="addinputwidth" clearable style="width:300px" :disabled="huifuview"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible1 = false">关闭</el-button>
        <el-button type="primary" @click="huifuqr()" v-show="!huifuview">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getList,
  editExperiment
} from '@/api/shiyan/experiment'
import { // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import { // 课程
  getCurrforPro
} from '@/api/shiyan/procourses'
import { // 年级
  getClasses
} from '@/api/shiyan/class'
import { // 学期
  getTerms
} from '@/api/shiyan/term'
import { setinfo } from '@/utils/auth'
import { // 实训类别
  Expercategory
} from '@/api/shiyan/expercategory'
import {
  getInteractionList
} from '@/api/shiyan/interaction'
import {
  getscoreList
} from '@/api/shiyan/score'
import {
  getcommentList, addcomment
} from '@/api/shiyan/comment'
import { getuser } from '@/utils/auth'
import { findButtonByUserId } from '@/api/sys/permission'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import ShiPinUpload from '@/components/Upload/ShiPinTwoUpload'
import FileUpload from '@/components/Upload/FileUpload'

export default {
  name: 'Xitilianxi',
  components: { Pagination, ShiPinUpload, FileUpload },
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
      sourceId: '',
      typeid: '',
      listQuery1: {
        pageNumber: 1,
        pageSize: 20

      },
      total1: 1,
      title: '实训评分',

      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [],
      childs: [],

      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20
      },
      selectDate: undefined,
      temp: {
        FileLoadList: ''
      }, // 添加和修改
      templook: {}, // 查看实体
      accept: '',
      FangWuLeiBie: [], //
      dialogFormVisible: false,
      dialogFormVisible1: false,
      // 时间
      pickerOptionsStart: {
        disabledDate(time) {
          return (
            time.getTime() > new Date(new Date().toLocaleDateString()).getTime()
          )
        }
      },
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
      istermId: true, // 学期
      isclassId: true, // 年纪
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
      huifuview: false,
      temp:{
        thumbnail:""
      },
      orgYuanIdName: [],
      orgXiIdName: [],
      orgIdName: [],
      currIdName: [],
      termIdNme: [],
      classIdName: [],
      ecIdName: [], rules: {}
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    var user = getuser()
    // 初始化变量
    this.init()
    var user = getuser()
    if (user.orgYuanId) {
      this.listQuery.orgYuanId = user.orgYuanId
      this.isorgYuanId = false
    }
    if (user.orgXiId) {
      this.listQuery.orgXiId = user.orgXiId
      this.isorgXiId = false
    }
    if (user.orgId) {
      this.listQuery.orgId = user.orgId
      this.isorgId = false
    }
    // if (user.currId) {
    //   this.listQuery.currId = user.currId
    //   this.iscurrId = false
    // }
    if (user.termId) {
      this.listQuery.termId = user.termId
      this.istermId = false
    }
    if (user.classId) {
      this.listQuery.classId = user.classId
      this.isclassId = false
    }
    // 加载列表
    this.getList()
    //
    // this.getYuan()
    // //
    // this.getNianJi()
    // //
    // this.getXueqi()
    // //
    this.getShiYanLeiBie()
    // this.getKeCheng(this.listQuery)
  },
  methods: {
    huifu(row, id) {
      this.dialogFormVisible1 = true
      this.temp = {}
      if (id == 2) {
        this.temp = row.commentList[0]
        this.huifuview = true
      } else {
        var user = getuser()
        this.temp.comId = row.id
        this.temp.comType = 2
        this.temp.sourseId = row.sourseId
        this.temp.sourseType = 2
        this.temp.createUser = user.id
        this.temp.realname = user.name
        this.huifuview = false
      }
    },
    huifuqr() {
      if (!this.temp.contern) {
        this.$message('回复内容不能为空')
        return false
      }
      addcomment(this.temp).then((res) => {
        if (res.code === 20000) {
          this.view(this.sourseId, this.typeid)
          this.dialogFormVisible1 = false
        }
      })
    },
    getPf(sourceId) {
      this.listQuery1.sourceId = sourceId
      getscoreList(this.listQuery1).then((res) => {
        if (res.code === 20000) {
          this.childs = res.data.records
          this.total1 = res.data.total
        }
      })
    },
    getPJ(sourceId) {
      this.listQuery1.sourseId = sourceId
      getcommentList(this.listQuery1).then((res) => {
        if (res.code === 20000) {
          this.childs = res.data.records
          this.total1 = res.data.total
        }
      })
    },

    getHD(sourceId, id) {
      this.listQuery1.sourceId = sourceId
      this.listQuery1.interType = id
      getInteractionList(this.listQuery1).then((res) => {
        if (res.code === 20000) {
          this.childs = res.data.records
          this.total1 = res.data.total
        }
      })
    },
    view(souceId, id) {
      this.sourceId = souceId
      this.typeid = id
      this.dialogFormVisible = true
      switch (id) {
        case 1:
          this.getHD(souceId, id)
          this.title = '实训点赞'
          break
        case 2:
          this.getHD(souceId, id)
          this.title = '实训收藏'
          break
        case 3:
          this.getPJ(souceId)
          this.title = '实训评价'
          break
        default:
          this.getPf(souceId)
          this.title = '实训评分'
          break
      }
    },

    // 提交修改数据
    tuijian(row) {
      var obj = row
      obj.isRecommend = row.isRecommend == 1 ? 0 : 1
      editExperiment(obj).then(response => {
        this.FormLoading = false
        if (response.code === 20000) {
          this.getList()
        } else {
          this.$notify({
            title: '失败',
            message: '修改失败',
            type: 'error'
          })
        }
      })
    },
    // formatterOrg(row, column, cellValue, index) {
    //   return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    // },
    formatrecomment(row, column, cellValue, index) {
      var isRecommend = ''
      switch (row.isRecommend) {
        case 1:
          isRecommend = '推荐'
          break
        case 0:
          isRecommend = '不推荐'
          break
      }
      return isRecommend
    },

    formatstate(row, column, cellValue, index) {
      var state = ''
      switch (row.state) {
        case 1:
          state = '开启'
          break
        case 0:
          state = '禁用'
          break
      }
      return state
    },
    init() {
      // 根据当前用户. 加载当前页面的按钮权限
      findButtonByUserId(this.$route.path).then(response => {
        if (
          response.code === 20000 &&
        response.data &&
        response.data.length > 0
        ) {
          this.menuState = ConvertMenuState(response.data) // 处理各按钮显示状态
        }
      })
      // 绑定文章类型
      // this.bindAcType()
    },
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    },
    indexMethod1(index) {
      var pagestart = (this.listQuery1.pageNumber - 1) * this.listQuery1.pageSize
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
      // 查询前时间条件
      // if (this.selectDate !== undefined && this.selectDate !== null) {
      //   this.listQuery.startDate = this.selectDate[0]
      //   this.listQuery.endDate = this.selectDate[1]
      // }

      getList(this.listQuery).then(response => {
        this.listLoading = false
        if (response.code === 20000) {
          this.list = response.data.records
          this.total = response.data.total
        } else {
          this.list = []
          this.total = 0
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
        FileLoadList: '',
        virtualfile: '',
        experattach: '',
        guidedvideoimage: '',
        thumbnail: '',
        singleImage: '',
        introvideo: '',
        introvideocover: '',
        guidedvideo: ''

      }
    },

    // 下拉选院
    getYuan() {
      GetYuanById().then((response) => {
        // console.log('院123' + JSON.stringify(response.data))
        if (response.code === 20000) {
          this.orgYuanIdName = response.data
        } else {
          this.orgYuanIdName = []
        }
      })
    },
    // 系
    getXi(id) {
      if (id) {
        Getxis(id).then((response) => {
        // console.log('系123' + JSON.stringify(response.data))
          if (response.code === 20000) {
            this.orgXiIdName = response.data
          } else {
            this.orgXiIdName = []
          }
        })
      } else {
        this.orgXiIdName = []
      }
    },
    // 专业
    getZhuanYe(id) {
      if (id) {
        Getzhuanyes(id).then((response) => {
        //  console.log('专业123' + JSON.stringify(response.data))
          if (response.code === 20000) {
            this.orgIdName = response.data
          } else {
            this.orgIdName = []
          }
        })
      } else {
        this.orgIdName = []
      }
    },
    // 课程
    getKeCheng(temp) {
      this.currIdNmae = []
      var obj = {
        classId: temp.classId,
        currId: temp.currId,
        orgId: temp.orgId
      }
      getCurrforPro(obj).then((response) => {
        if (response.code === 20000) {
          this.currIdName = response.data
        } else {
          this.currIdName = []
        }
      })
    },
    // 年级
    getNianJi() {
      getClasses().then((response) => {
        //  console.log('专业123' + JSON.stringify(response.data))
        if (response.code === 20000) {
          this.classIdName = response.data
        } else {
          this.classIdName = []
        }
      })
    },
    // 学期
    getXueqi() {
      getTerms().then((response) => {
        if (response.code === 20000) {
          this.termIdNme = response.data
        } else {
          this.termIdNme = []
        }
      })
    },
    // 实训类别
    getShiYanLeiBie() {
      Expercategory().then((response) => {
        // console.log('123' + JSON.stringify(response))
        if (response.code === 20000) {
          this.ecIdName = response.data
        } else {
          this.ecIdName = []
        }
      })
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.temp.orgYuanId = 1
      this.temp.orgXiId = 2
      this.temp.orgId = 3
      this.temp.classId = 1
      this.temp.currId = 1
      setinfo(this.temp)
      this.dialogStatus = 'create'
      this.$router.push({
        path: '/manager/shiyan/shiyanxinxi',
        query: { dialogStatus: 'create' }
      })
    },

    // 打开修改对话框
    handleUpdate(row, id) {
      setinfo(row)
      if (id == 1) {
        this.$router.push({
          path: '/manager/shiyan/shiyanxinxi',
          query: { dialogStatus: 'view' }
        })
      } else {
        this.$router.push({
          path: '/manager/shiyan/shiyanxinxi',
          query: { dialogStatus: 'update' }
        })
      }
    },
    open(row) {
      var user = getuser()
      window.open(row.experlink + '?userId=' + user.id + '&examId=' + row.id + '&userType=2')
    }

  }
}
</script>
<style scoped>
</style>
