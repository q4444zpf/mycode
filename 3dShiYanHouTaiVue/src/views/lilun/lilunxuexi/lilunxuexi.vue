<template>
  <!-- -->
  <div class="app-container">
         <!-- 查询条件 -->
   <div class="filter-container">
     <er-row>
        <el-col :span="4">
          <el-input v-model="listQuery.name" clearable style="width: 200px;" class="filter-item" placeholder="关键字"></el-input>
       </el-col>
       <el-col :span="3" v-show="isorgYuanId">
          <el-select v-model="listQuery.orgYuanId" placeholder="请选择院" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)" >
            <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
      </el-col>
      <el-col :span="3"  v-show="isorgXiId">
          <el-select v-model="listQuery.orgXiId" placeholder="请选择系" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
            <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
      </el-col>
      <el-col :span="3"  v-show="isorgId">
          <el-select v-model="listQuery.orgId" placeholder="请选择专业" clearable class="filter-item"  @change="getKeCheng(listQuery)">
              <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
      </el-col>
      <el-col :span="3" v-show="isclassId">
          <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
            <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id"  />
          </el-select>
      </el-col>
       <el-col :span="3" v-show="istermId" >
          <el-select v-model="listQuery.termId" placeholder="请选择学期" clearable class="filter-item" @change="getKeCheng(listQuery)">
              <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id"  />
          </el-select>
       </el-col>
       <el-col :span="3" >
          <el-select v-model="listQuery.currId" placeholder="请选择课程" clearable class="filter-item" @change="getJiaoCai(listQuery)">
              <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
          </el-select>
       </el-col>
       <el-col :span="3">
          <el-select v-model="listQuery.tmId" placeholder="请选择教材" clearable class="filter-item" @change="getZhang(listQuery)">
              <el-option v-for="item in tmIdName" :key="item.id" :label="item.tmName" :value="item.id" />
          </el-select>
       </el-col>
       <el-col :span="3">
          <el-select v-model="listQuery.chapterPid" placeholder="请选择章" clearable class="filter-item" @change="getJie(listQuery)">
              <el-option v-for="item in cIdName" :key="item.id" :label="item.chapterName" :value="item.id" />
          </el-select>
        </el-col>
        <el-col :span="3">
          <el-select v-model="listQuery.cid" placeholder="请选择节" clearable class="filter-item" @change="getzhiShiDian(listQuery)" >
              <el-option v-for="item in cpIdName" :key="item.id" :label="item.chapterName" :value="item.id" />
          </el-select>
        </el-col>
        <el-col :span="3">
            <el-select v-model="listQuery.pointId" placeholder="请选择知识点" clearable class="filter-item">
                <el-option v-for="item in kpIdName" :key="item.id" :label="item.koName" :value="item.id" />
              </el-select>
        </el-col>
      <el-col  :span="6">
          <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      </el-col>
    </er-row>
      <!-- <el-button type="info" @click="clearTable"  class="btnmg">清空</el-button> -->
      <!-- <el-button  class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button> -->
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <!-- <el-table-column  prop="id "  align="center" label="学员"></el-table-column> -->
      <el-table-column prop="realname" align="center" label="学员" ></el-table-column>
       <el-table-column prop="sno" align="center" label="职工员" ></el-table-column>

      <el-table-column prop="orgName" align="center" label="专业" :formatter="formatterOrg"></el-table-column>
      <el-table-column prop="termname" align="center" label="学期"></el-table-column>
      <el-table-column prop="className" align="center" label="年级"></el-table-column>

       <el-table-column  prop="currName" align="center" label="课程"></el-table-column>
       <el-table-column prop="tmName" align="center" label="教材"></el-table-column>
       <el-table-column prop="chaptername" align="center" label="章节" :formatter="formatterc"></el-table-column>
       <el-table-column prop="kpName" align="center" label="知识点名称"></el-table-column>
        <el-table-column prop="thName" align="center" label="理论" ></el-table-column>
     <el-table-column prop="createTime" align="center" label="学习时间"></el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
// import {
//   getList,
//   addArticle,
//   getArticle,
//   editArticle,
//   delArticle
// } from '@/api/yanglao/article'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
// import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
// 查询学员
// import { getXueqi,getList } from '@/api/shiyan/theory'
import { // 学期
  getTerms
} from '@/api/shiyan/term'

import { getChaXun } from '@/api/shiyan/theory'
import {
  getList,
  addTheory,
  getTheory,
  editTheory,
  delTheory
} from '@/api/shiyan/theory'
import { // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import { // 课程
  getCurrforPro
} from '@/api/shiyan/procourses'
// 下拉教材
import {
  getTeachMatherials
} from '@/api/shiyan/teachmaterial'
import {
  getChapters // 章节
} from '@/api/shiyan/chapter'
import { // 知识点
  getknowPoints
} from '@/api/shiyan/zhishidian'
import { // 年级
  getClasses
} from '@/api/shiyan/class'
export default {
  name: 'Lilunxuexi',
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
      list: [{
        xm: '杨光霞',
        lxdh: '19832698522', dz: '园林四期',
        szsq: '园林社区', cjr: '',
        cjsj: '2019-11-19 14:58:42', glxm: '杨光霞',
        glhm: '19832698522'
      }
      ],

      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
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
      // 院
      orgYuanIdName: [],
      // 系
      orgXiIdName: [],
      // 专业
      orgIdName: [],
      // 课程
      currIdNmae: [],
      // 教材
      tmIdName: [],
      // 章
      cIdName: [],
      // 节
      cpIdName: [],
      // 知识点
      kpIdName: [],
      // 学期
      termIdNme: [],
      // 年级
      classIdName: [],
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
      istermId: true, // 学期
      isclassId: true// 年纪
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
    // 下拉学员
    this.getXiaLa()
    // 学期
    this.getXueqi(),
    // 年级
    this.getNianJi(),
    // 院
    this.getyuan()
  },
  methods: {
    init() {
      // 根据当前用户. 加载当前页面的按钮权限
      //  findButtonByUserId(this.$route.path).then(response => {
      // if (
      //   response.code === 20000 &&
      //   response.data &&
      //   response.data.length > 0
      // ) {
      //   this.menuState = ConvertMenuState(response.data) // 处理各按钮显示状态
      // }
      //  })
      // 绑定文章类型
      // this.bindAcType()
    },
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    },
    formatterc(row, column, cellValue, index) {
      return row.chapterPname + '/' + row.chaptername
    },
    // 查询院
    getyuan() {
      GetYuanById().then((response) => {
        // console.log('11' +JSON.stringify(response))
        if (response.code === 20000) {
          this.orgYuanIdName = response.data
        } else {
          this.orgYuanIdName = []
        }
      })
    },
    // 查询系
    getXi(id) {
      // console.log(id)
      // 获取接口
      if (id) {
        Getxis(id).then((response) => {
        // console.log('11' + JSON.stringify(response))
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
    // 查询下拉课程
    getKeCheng(temp) {
      getCurrforPro(temp).then((response) => {
        if (response.code === 20000) {
          this.currIdNmae = response.data
        } else {
          this.currIdNmae = []
        }
      })
    },
    // 下拉教材
    getJiaoCai(obj) {
      var tmp = {
        orgId: obj.orgId,
        orgYuanId: obj.orgYuanId,
        orgXiId: obj.orgXiId,
        classId: obj.classId,
        termId: obj.termId,
        currId: obj.currId
      }
      // console.log('123' + JSON.stringify(obj))
      getTeachMatherials(tmp).then((response) => {
        // console.log('123' + JSON.stringify(response))
        if (response.code === 20000) {
          this.tmIdName = response.data
        } else {
          this.tmIdName = []
        }
      })
    },
    // 章
    getZhang(obj) {
      var tmp = {
        tmId: obj.tmId,
        chapterType: 1
      }
      getChapters(tmp).then((response) => {
        if (response.code === 20000) {
          this.cIdName = response.data
          console.log('aaaa0', this.cIdName)
        } else {
          this.cIdName = []
        }
      })
    },
    // 节
    getJie(obj) {
      var tmp = {
        tmId: obj.tmId,
        chapterType: 2,
        chapterPid: obj.chapterPid
      }
      console.log('123', JSON.stringify(tmp))
      getChapters(tmp).then((response) => {
        if (response.code === 20000) {
          this.cpIdName = response.data
        } else {
          this.cpIdName = []
        }
      })
    },
    // 知识点
    getzhiShiDian(obj) {
      var tmp = {
        cid: obj.cid
      }
      getknowPoints(tmp).then((response) => {
        console.log('789' + JSON.stringify(response))
        if (response.code === 20000) {
          this.kpIdName = response.data
        } else {
          this.kpIdName = []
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
      // 查询前时间条件
      // if (this.selectDate !== undefined && this.selectDate !== null) {
      //   this.listQuery.startDate = this.selectDate[0]
      //   this.listQuery.endDate = this.selectDate[1]
      // }

      getChaXun(this.listQuery).then(response => {
        this.listLoading = false
        if (response.code === 20000) {
          this.list = response.data.records
          console.log('aaaa', this.list)
          this.total = response.data.total
        } else {
          this.list = []
          this.total = 0
        }
      })
    },
    // 查询下拉学员
    getXiaLa() {
      getTerms().then((response) => {
        console.log('11' + JSON.stringify(response))
        if (response.code === 2000) {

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
        title: '',
        subTitle: '',
        shequ: '1',
        content: '',
        author: ''
        // isYongYouSheBei: '0',
        // imageUrl: '',
        // FileLoadList: '',
        // videoUrl: ''
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
      // 清空验证
      this.$nextTick(() => {
        this.$refs['dataForm'].clearValidate()
      })
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          if (this.temp.content.indexOf('data:image') !== -1) {
            this.$notify({
              title: '提示',
              message:
                '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
              type: 'error',
              duration: 2000
            })
            return
          }
          this.FormLoading = true
          addArticle(this.temp).then(response => {
            // console.log('数据聚聚聚' + JSON.stringify(response))
            this.FormLoading = false
            if (response.code === 20000) {
              this.dialogFormVisible = false
              this.$notify({
                title: '提示',
                message: '添加成功',
                type: 'success',
                duration: 2000
              })
              this.getList()
            } else {
              this.$notify({
                title: '提示',
                message: '添加失败',
                type: 'error',
                duration: 2000
              })
            }
          })
        }
      })
    },
    // 打开修改对话框
    handleUpdate(row) {
      this.dialogStatus = 'update'
      this.dialogFormVisible = true
      // this.resetTemp()
      // const tempData = Object.assign({}, row) // copy obj
      // this.FormLoading = true

      // getArticle(tempData.id).then(response => {
      //   // console.log('修改打开:' + JSON.stringify(response.data))
      //   this.FormLoading = false
      //   if (response.code === 20000) {
      //     this.temp = response.data
      //     // 视频文件
      //     // if (response.data.fileList != undefined) {
      //     //   this.temp.FileLoadList = JSON.stringify(response.data.fileList)
      //     // }
      //     this.dialogStatus = 'update'
      //     this.dialogFormVisible = true
      //     this.$nextTick(() => {
      //       this.$refs['dataForm'].clearValidate()
      //     })
      //   } else {
      //     this.$notify({
      //       title: '失败',
      //       message: '修改失败',
      //       type: 'error'
      //     })
      //   }
      // })
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))
          delete this.temp.fileList
          editArticle(this.temp).then(response => {
            this.FormLoading = false
            if (response.code === 20000) {
              this.getList()
              this.dialogFormVisible = false
              this.$notify({
                title: '提示',
                message: '修改成功',
                type: 'success',
                duration: 2000
              })
            } else {
              this.$notify({
                title: '失败',
                message: '修改失败',
                type: 'error'
              })
            }
          })
        }
      })
    },
    // 打开查看对话框
    handleCheck(row) {
      this.dialogFormShowVisible = true
      // const tempData = Object.assign({}, row) // copy obj
      // getArticle(tempData.id).then(response => {
      //   if (response.code === 20000) {
      //     // 1. 回显查看对话框
      //     this.templook = response.data
      //     this.templook.categoryName = tempData.categoryName
      //     this.templook.isTopName = tempData.isTopName
      //     this.templook.xqxxbzName = tempData.xqxxbzName
      //     // 2. 打开查看对话框
      //     this.dialogFormShowVisible = true
      //   }
      // })
    },
    // 根据本行ID删除数据
    handleDelete(row) {
      this.$confirm('此操作将永久删除该行数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          const tempData = Object.assign({}, row) // copy obj
          // console.log('测试删除ID' + JSON.stringify(tempData.id))
          delArticle(tempData.id).then(response => {
            if (response.code === 20000) {
              // console.log('测试删除' + JSON.stringify(response))
              this.$notify({
                title: '提示',
                message: '删除成功',
                type: 'success',
                duration: 2000
              })
              this.getList()
            } else {
              this.$notify({
                title: '失败',
                message: response.msg,
                type: 'error'
              })
            }
          })
        })
        .catch(() => {
          this.$message({
            type: 'info',
            message: '已取消删除'
          })
        })
    }

  }
}
</script>
<style scoped>

</style>
