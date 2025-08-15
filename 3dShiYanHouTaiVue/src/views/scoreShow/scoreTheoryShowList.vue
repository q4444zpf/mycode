<template>
  <!-- -->
  <div class="app-container">
    <div class="filter-container">
      <el-row>
        <el-col :span="3" v-show="isorgYuanId">
          <el-select v-model="listQuery.orgYuanId" placeholder="请选择集团" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)">
            <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
        </el-col>
        <el-col :span="3" v-show="isorgXiId">
          <el-select v-model="listQuery.orgXiId" placeholder="请选择单位" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
            <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
        </el-col>
        <el-col :span="3">
          <el-input  v-model="listQuery.name" clearable class="filter-item" placeholder="关键字"></el-input>
        </el-col>
        <el-col :span="3">
          <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
        </el-col>
      </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="orgYuanName" align="center" label="所属集团"></el-table-column>
      <el-table-column prop="orgXiName" align="center" label="所属单位"></el-table-column>
      <!-- <el-table-column prop="tpName" align="center" label="试卷名称"></el-table-column> -->
      <el-table-column prop="realname" align="center" label="学员姓名"></el-table-column>
      <el-table-column prop="minAchievement" align="center" label="最低成绩"></el-table-column>
      <el-table-column prop="avgAchievement" align="center" label="平均成绩"></el-table-column>
      <el-table-column prop="maxAchievement" align="center" label="最高成绩"></el-table-column>
      <!-- <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleUpdate(row,1)">查看考试信息</el-button>
        </template>
      </el-table-column> -->
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import { FenXin } from '@/api/shiyan/examininfo'
import {
  // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import {
  // 课程
  getCurrforPro
} from '@/api/shiyan/procourses'
import {
  // 年级
  getClasses
} from '@/api/shiyan/class'
import {
  // 学期
  getTerms
} from '@/api/shiyan/term'
import {
  // 学期
  getteachers
} from '@/api/sys/user'
import { getSubjects } from '@/api/shiyan/subject'
import { getuser } from '@/utils/auth'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'ScoreExperimentShow',
  components: { Pagination },
  data() {
    return {
      subIds: [],
      questions: [],
      teachers: [],
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [],
      // 院
      orgYuanIdName: [],
      // 系
      orgXiIdName: [],
      // 专业
      orgIdName: [],
      // 课程
      currIdNmae: [],

      // 学期
      termIdNme: [],
      // 年级
      classIdName: [],
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
      iscurrId: true,
      istermId: true, // 学期
      isclassId: true, // 年纪
      // 开启与禁用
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

      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        name: '',
        pageNumber: 1,
        pageSize: 20,
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        state: 1
      },
      selectDate: undefined,
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建',
        view: '查看'
      },

      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
        // stuYear: [{ required: true, message: '请填写学年', trigger: 'change' }],
        // currId: [{ required: true, message: '请选择课程', trigger: 'change' }],
        tpName: [
          { required: true, message: '请填写试卷名', trigger: 'change' }
        ],
        userId: [
          { required: true, message: '请选择出卷老师', trigger: 'change' }
        ],
        answerTime: [
          { required: true, message: '请选择答卷开始时间', trigger: 'change' }
        ]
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
    ...mapGetters([
      'id',
      'roles',
      'rolesIds',
      'departmentId',
      'departmentCode'
    ])
  },
  created() {
    var user = getuser()
    if (user.orgYuanId) {
      this.listQuery.orgYuanId = user.orgYuanId
      this.isorgYuanId = false
    }
    if (user.orgXiId) {
      this.listQuery.orgXiId = user.orgXiId
      this.isorgXiId = false
    }
    // 加载列表
    this.getList()
    // 院
    this.getyuan()
  },
  methods: {
    addDomain() {
      this.questions.push({
        qindex: '',
        subId: '',
        fraction: ''
      })
    },
    removeDomain(item) {
      var index = this.questions.indexOf(item)
      if (index !== -1) {
        this.questions.splice(index, 1)
      }
    },
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    },

    formatstate(row, column, cellValue, index) {
      var state = ''
      switch (row.state) {
        case 1:
          state = '开启'
          break
        case 0:
          state = '禁用'
          break
      }
      return state
    },
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    },
    // 查询列表信息
    getList() {
      this.listLoading = true
      FenXin(this.listQuery).then((response) => {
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
    gettimu(temp) {
      getSubjects(temp).then((response) => {
        // console.log('11' +JSON.stringify(response))
        if (response.code === 20000) {
          this.subIds = response.data
        } else {
          this.subIds = []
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
    getTeachers(obj) {
      var tmp = {
        orgId: obj.orgId,
        classId: obj.classId,
        termId: obj.termId
      }
      getteachers(tmp).then((response) => {
        if (response.code === 20000) {
          this.teachers = response.data
          this.gettimu(tmp)
        } else {
          this.teachers = []
        }
      })
    },

    // 查询下拉课程
    getKeCheng(temp) {
      getCurrforPro(temp).then((response) => {
        if (response.code === 20000) {
          this.currIdNmae = response.data
          this.getTeachers(temp)
          this.gettimu(temp)
        } else {
          this.currIdNmae = []
        }
      })
    },
    // 年级
    getNianJi() {
      getClasses().then((response) => {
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
    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '1',
        termId: '1',
        state: 1,
        currId: '1',
        subType: '1'
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.questions = []
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
      this.temp.orgYuanId = this.listQuery.orgYuanId
      this.temp.orgXiId = this.listQuery.orgXiId
      this.temp.orgId = this.listQuery.orgId
      this.temp.classId = '1'
      this.temp.termId = '1'
      this.temp.currId = '1'
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.FormLoading = true
          this.temp.questions = this.questions
          addTestpage(this.temp).then((response) => {
            console.log('123' + JSON.stringify(response))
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
    handleUpdate(row, id) {
      this.resetTemp()
      this.temp = row
      this.getXi(row.orgYuanId)
      this.getZhuanYe(row.orgXiId)
      // this.getKeCheng(row)
      // this.getXueqi()
      if (row.orgYuanId) {
        this.getXi(row.orgYuanId)
        if (row.orgId) {
          this.getZhuanYe(row.orgXiId)
        }
        // this.getKeCheng(row)
        this.getTeachers(row)
        this.gettimu(row)
      }
      this.soptions = []
      getTestpage(row.id).then((response) => {
        if (response.code === 20000) {
          if (id == 1) this.dialogStatus = 'view'
          else this.dialogStatus = 'update'
          this.dialogFormVisible = true
          if (response.data.questions != null) {
            this.questions = response.data.questions
          }
        }
      })
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))

          this.temp.questions = this.questions
          editTestpage(this.temp).then((response) => {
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
      const tempData = Object.assign({}, row) // copy obj
      getTestpage(tempData.id).then((response) => {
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
    handleDelete(row) {
      this.$confirm('此操作将永久删除该行数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          const tempData = Object.assign({}, row) // copy obj
          // console.log('测试删除ID' + JSON.stringify(tempData.id))
          delTestpage(tempData.id).then((response) => {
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
