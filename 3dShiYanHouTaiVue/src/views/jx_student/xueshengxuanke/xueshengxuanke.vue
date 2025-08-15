<template>
  <!-- -->
  <div class="app-container">
         <!-- 查询条件 -->
    <div class="filter-container">
     <el-row>
      <el-col :span="4">
      <el-input v-model="listQuery.name" clearable  class="filter-item" placeholder="关键字"></el-input>
      </el-col>
      <el-col :span="3" v-show="isorgYuanId">
          <el-select v-model="listQuery.orgYuanId" placeholder="请选择院" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)" >
            <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
      </el-col>
            <el-col :span="3" v-show="isorgXiId">
             <el-select v-model="listQuery.orgXiId" placeholder="请选择系" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
                <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
          <el-col :span="3"  v-show="isorgId">
            <el-select v-model="listQuery.orgId" placeholder="请选择专业" clearable class="filter-item"  @change="getKeCheng(listQuery)">
                <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
            <el-col :span="3"  v-show="isclassId">
             <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id"  />
             </el-select>
            </el-col>
             <el-col :span="3" v-show="istermId">
            <el-select v-model="listQuery.termId" placeholder="请选择学期" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id"  />
              </el-select>
            </el-col>

            <el-col  :span="5">
              <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>

            </el-col>
    </el-row>
      <!-- <el-button type="info" @click="clearTable"  class="btnmg">清空</el-button> -->
      <!-- <el-button  class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button> -->
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
        <el-table-column prop="realname" align="center" label="学员"></el-table-column>
        <el-table-column prop="sno" align="center" label="职工员"></el-table-column>
      <el-table-column prop="orgName" align="center" label="专业" :formatter="formatterOrg"></el-table-column>

      <!-- <el-table-column prop="isCompulsory" align="center" label="是否必修" :formatter="formatisComu"></el-table-column> -->
      <el-table-column prop="className" align="center" label="年级"></el-table-column>
      <el-table-column prop="termname" align="center" label="学期"></el-table-column>
        <el-table-column prop="currName" align="center" label="课程"></el-table-column>
     <el-table-column prop="createTime" align="center" label="选课时间"></el-table-column>
      <!-- <el-table-column  prop="remark" align="center" label="备注"></el-table-column> -->
      <!-- <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleUpdate(row)">查看</el-button>
        </template>
      </el-table-column> -->
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="900px" >
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="150px">
        <el-row>
          <el-col :span="13">
            <el-form-item prop="orgName">
              <span slot="label">专业：</span>
              {{templook.orgName}}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="currName">
              <span slot="label">课程：</span>
               {{templook.currName}}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="isCompulsory">
              <span slot="label">是否必修：</span>
               {{templook.isCompulsory}}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="className">
              <span slot="label">年级：</span>
               {{templook.className}}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="termname">
              <span slot="label">学期：</span>
               {{templook.termname}}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="realname">
              <span slot="label">学员：</span>
               {{templook.realname}}
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormShowVisible = false">关闭</el-button>
      </div>
    </el-dialog>

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getList,
  getStudyterm
} from '@/api/shiyan/studyterm'
import { // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import { // 年级
  getClasses
} from '@/api/shiyan/class'
import { // 学期
  getTerms
} from '@/api/shiyan/term'
import { getuser } from '@/utils/auth'
// import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Xueshengxuanke',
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
      orgYuanIdName: [],
      orgXiIdName: [],
      orgIdName: [],
      termIdNme: [],
      classIdName: [],
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
      istermId: true, // 学期
      isclassId: true, // 年纪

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
      }
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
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
    this.getYuan()
    //
    this.getNianJi()
    //
    this.getXueqi()
    if (this.listQuery.orgYuanId) {
      this.getXi(this.listQuery.orgYuanId)
      if (this.listQuery.orgId) {
        this.getZhuanYe(this.listQuery.orgXiId)
      }
    }
    // 加载列表
    this.getList()
  },
  methods: {
    formatisComu(row, column, cellValue, index) {
      if (row.isCompulsory == 1) {
        return '必修'
      } else {
        return '选修'
      }
    },
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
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
    // // 打开添加对话框
    // handleCreate() {
    //   this.resetTemp()
    //   this.dialogStatus = 'create'
    //   this.dialogFormVisible = true
    //   // 清空验证
    //   this.$nextTick(() => {
    //     this.$refs['dataForm'].clearValidate()
    //   })
    // },
    // // 提交添加数据
    // createData() {
    //   //   console.log('提交：' + JSON.stringify(this.temp))
    //   this.$refs['dataForm'].validate(valid => {
    //     if (valid) {
    //       if (this.temp.content.indexOf('data:image') !== -1) {
    //         this.$notify({
    //           title: '提示',
    //           message:
    //             '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
    //           type: 'error',
    //           duration: 2000
    //         })
    //         return
    //       }
    //       this.FormLoading = true
    //       addArticle(this.temp).then(response => {
    //         // console.log('数据聚聚聚' + JSON.stringify(response))
    //         this.FormLoading = false
    //         if (response.code === 20000) {
    //           this.dialogFormVisible = false
    //           this.$notify({
    //             title: '提示',
    //             message: '添加成功',
    //             type: 'success',
    //             duration: 2000
    //           })
    //           this.getList()
    //         } else {
    //           this.$notify({
    //             title: '提示',
    //             message: '添加失败',
    //             type: 'error',
    //             duration: 2000
    //           })
    //         }
    //       })
    //     }
    //   })
    // },
    // // 打开修改对话框
    // handleUpdate(row) {
    //   this.dialogStatus = 'update'
    //   this.dialogFormVisible = true
    //   this.resetTemp()
    //   const tempData = Object.assign({}, row) // copy obj
    //   this.FormLoading = true

    //   getArticle(tempData.id).then(response => {
    //     // console.log('修改打开:' + JSON.stringify(response.data))
    //     this.FormLoading = false
    //     if (response.code === 20000) {
    //       this.temp = response.data
    //       // 视频文件
    //       // if (response.data.fileList != undefined) {
    //       //   this.temp.FileLoadList = JSON.stringify(response.data.fileList)
    //       // }
    //       this.dialogStatus = 'update'
    //       this.dialogFormVisible = true
    //       this.$nextTick(() => {
    //         this.$refs['dataForm'].clearValidate()
    //       })
    //     } else {
    //       this.$notify({
    //         title: '失败',
    //         message: '修改失败',
    //         type: 'error'
    //       })
    //     }
    //   })
    // },
    // // 提交修改数据
    // updateData() {
    //   this.$refs['dataForm'].validate(valid => {
    //     if (valid) {
    //       // 转换撰写时间类型
    //       this.FormLoading = true
    //       //   console.log('提交信息：' + JSON.stringify(this.temp))
    //       delete this.temp.fileList
    //       editArticle(this.temp).then(response => {
    //         this.FormLoading = false
    //         if (response.code === 20000) {
    //           this.getList()
    //           this.dialogFormVisible = false
    //           this.$notify({
    //             title: '提示',
    //             message: '修改成功',
    //             type: 'success',
    //             duration: 2000
    //           })
    //         } else {
    //           this.$notify({
    //             title: '失败',
    //             message: '修改失败',
    //             type: 'error'
    //           })
    //         }
    //       })
    //     }
    //   })
    // },
    // 打开查看对话框
    handleCheck(row) {
      this.dialogFormShowVisible = true
      const tempData = Object.assign({}, row) // copy obj
      getStudyterm(tempData.id).then(response => {
        if (response.code === 20000) {
          // 1. 回显查看对话框
          this.templook = response.data
          this.templook.categoryName = tempData.categoryName
          this.templook.isTopName = tempData.isTopName
          this.templook.xqxxbzName = tempData.xqxxbzName
          // 2. 打开查看对话框
          this.dialogFormShowVisible = true
        }
      })
    },
    // 根据本行ID删除数据
    // handleDelete(row) {
    //   this.$confirm('此操作将永久删除该行数据, 是否继续?', '提示', {
    //     confirmButtonText: '确定',
    //     cancelButtonText: '取消',
    //     type: 'warning'
    //   })
    //     .then(() => {
    //       const tempData = Object.assign({}, row) // copy obj
    //       // console.log('测试删除ID' + JSON.stringify(tempData.id))
    //       delArticle(tempData.id).then(response => {
    //         if (response.code === 20000) {
    //           // console.log('测试删除' + JSON.stringify(response))
    //           this.$notify({
    //             title: '提示',
    //             message: '删除成功',
    //             type: 'success',
    //             duration: 2000
    //           })
    //           this.getList()
    //         } else {
    //           this.$notify({
    //             title: '失败',
    //             message: response.msg,
    //             type: 'error'
    //           })
    //         }
    //       })
    //     })
    //     .catch(() => {
    //       this.$message({
    //         type: 'info',
    //         message: '已取消删除'
    //       })
    //     })
    // }
    formatstate(row, column, cellValue, index) {
      var state = ''
      switch (row.isCompulsory) {
        case 1:
          state = '必修'
          break
        case 0:
          state = '非必修'
          break
      }
      return state
    }
  }
}
</script>
<style scoped>
</style>
