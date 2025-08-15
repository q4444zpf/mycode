<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-row>
        <!-- <el-col :span="3">
          <el-select v-model="listQuery.currId" placeholder="请选择课程" clearable class="filter-item" @change="getTeachers(listQuery)">
            <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
          </el-select>
        </el-col> -->
        <el-col :span="6">
          <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
          <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
          <el-button type="danger" icon="el-icon-delete" class="btnmg" @click="handleRemove">批量删除</el-button>
        </el-col>
      </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" @selection-change="handleSelectionChange">
      <el-table-column type="selection" align="center" label="序号" width="55"></el-table-column>
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="testPageType" align="center" label="试卷类型" :formatter="formatType"></el-table-column>
      <el-table-column prop="tpName" align="center" label="试卷名称"></el-table-column>
      <el-table-column prop="createTime" align="center" label="创建时间"></el-table-column>
      <el-table-column prop="studentState" align="center" label="是否对学员开放" :formatter="formatStudentState"></el-table-column>
      <el-table-column prop="state" align="center" label="试卷状态" :formatter="formatstate"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
          <el-button v-if="menuState.delete" size="mini" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="800px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col :span="20">
            <el-form-item prop="classId">
              <span slot="label">试卷类型：</span>
              <el-select v-model="temp.testPageType" placeholder="请选择试卷类型" clearable class="filter-item" style="width: 350px">
                <el-option v-for="item in testPageTyps" :key="item.id" :label="item.title" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="20">
            <el-form-item prop="tpName">
              <span slot="label">试卷名称：</span>
              <el-input v-model="temp.tpName" placeholder="试卷名" class="addinputwidth" clearable style="width:350px" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="20">
            <el-form-item prop="testTotalTime">
              <span slot="label">考试时长(分)：</span>
              <el-input v-model="temp.testTotalTime" placeholder="考试时长(分)" class="addinputwidth" clearable style="width:350px" />
            </el-form-item>
          </el-col>
        </el-row>
        <!-- <el-row>
          <el-col :span="12">
            <el-form-item prop="answerTime">
              <span slot="label">答卷开始时间：</span>
              <el-date-picker v-model="temp.answerTime" format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" type="datetime" placeholder="选择日期时间" style="width:250px"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row> -->
        <table cellpadding="0" cellspacing="0" width="100%" class="table-diy table-print" style="text-align: center;    border: 5px">
          <tbody>
            <tr class="thead" style="height:50px">
              <td style="width:150px">题号</td>
              <td style="width:250px">题目</td>
              <td style="width:150px">分数</td>
              <td style="width:100px">操作</td>
            </tr>
            <tr v-for="item in questions" :key="item.id">
              <td>
                <el-input v-model="item.qindex" style="width: 150px"></el-input>
              </td>
              <td>
                <el-select v-model="item.subId">
                  <el-option v-for="item in subIds" :key="item.id" :label="item.subjectContent" :value="item.id"></el-option>
                </el-select>
              </td>
              <td>
                <el-input v-model="item.fraction" style="width: 150px"></el-input>
              </td>
              <td style="width: 100px">
                <el-button icon="el-icon-minus" style="padding:6px" size="mini" circle @click.prevent="removeDomain(item,1)"></el-button>
              </td>
            </tr>
            <tr>
              <td colspan="3"></td>
              <td>
                <el-button icon="el-icon-plus" style="padding:6px" size="mini" circle @click="addDomain(1)"></el-button>
              </td>
            </tr>
          </tbody>
        </table>
        <el-row>
          <el-form-item prop="state" label-width="100px">
            <span slot="label">是否开放：</span>
            <el-select v-model="temp.studentState" placeholder="请选择状态" clearable class="filter-item" style="width: 250px">
              <el-option v-for="item in studentStates" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
        </el-row>
        <el-row>
          <el-form-item prop="remark">
            <span slot="label">备注：</span>
            <el-input v-model="temp.remark" placeholder="备注" type="textarea" :rows="3" class="addinputwidth" clearable style="width:600px" />
          </el-form-item>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">关闭</el-button>
        <el-button type="primary" v-show="dialogStatus!='view'" @click="dialogStatus==='create'?createData():updateData()">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getList,
  addTestpage,
  getTestpage,
  editTestpage,
  delTestpage,
  delTestpageAll
} from '@/api/shiyan/testpage'
import {
  getSubjectList
} from '@/api/shiyan/subject'
import { ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Shijuanguanli',
  components: { Pagination },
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
      subIds: [],
      questions: [],
      teachers: [],
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [],
      testPageTyps: [{
        id: 0,
        title: '期中考试'
      },
      {
        id: 1,
        title: '期末考试'
      }],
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
      // 开启与禁用
      studentStates: [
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
        pageNumber: 1,
        pageSize: 20,
        state: 1,
      },
      multipleSelection: [],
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
        tpName: [{ required: true, message: '请填写试卷名', trigger: 'change' }],
        answerTime: [{ required: true, message: '请选择答卷开始时间', trigger: 'change' }]
      },
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    // 初始化变量
    this.init()
    // 加载题目列表
    this.getQuestionList()
    // 加载列表
    this.getList()
  },
  methods: {
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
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

    formatStudentState(row) {
      var state = ''
      switch (row.studentState) {
        case 1:
          state = '开启'
          break
        case 0:
          state = '禁用'
          break
      }
      return state
    },
    formatstate(row) {
      var state = ''
      switch (row.state) {
        case 1:
          state = '未下发'
          break
        case 0:
          state = '已下发'
          break
      }
      return state
    },
    formatType(row) {
      var testPageType = ''
      switch (row.testPageType) {
        case 0:
          testPageType = '期中考试'
          break
        case 1:
          testPageType = '期末考试'
          break
      }
      return testPageType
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
    getQuestionList(temp) {
      getSubjectList(temp).then((response) => {
        if (response.code === 20000) {
          this.subIds = response.data.records
        } else {
          this.subIds = []
        }
      })
    },
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        orgId: '',
        state: 1,
        subType: '1'
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.questions = []
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
    },
    // 提交添加数据
    createData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          this.temp.questions = this.questions
          addTestpage(this.temp).then(response => {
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
      getTestpage(row.id).then((response) => {
        if (response.code === 20000) {
          if (id == 1) this.dialogStatus = 'view'; else this.dialogStatus = 'update'
          this.dialogFormVisible = true
          if (response.data.questions != null) { this.questions = response.data.questions }
        }
      })
    },

    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          this.temp.questions = this.questions
          editTestpage(this.temp).then(response => {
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
      getTestpage(tempData.id).then(response => {
        if (response.code === 20000) {
          // 1. 回显查看对话框
          this.templook = response.data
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
          delTestpage(tempData.id).then(response => {
            if (response.code === 20000) {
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
    },
    // 删除数据
    handleRemove() {
      let ids = ''
      for (let i = 0; i < this.multipleSelection.length; i++) {
        ids += this.multipleSelection[i].id + ','
      }

      if (ids == '') {
        this.$notify({
          title: '提示',
          message: '请最少选择删除一条',
          type: 'info',
          duration: 2000
        })
      } else {
        this.$confirm('此操作将删除选中数据, 是否继续?', '提示', {
          confirmButtonText: '删除',
          cancelButtonText: '取消',
          type: 'warning'
        })
          .then(() => {
            delTestpageAll({ ids: ids }).then(res => {
              this.getList()
              if (res.code === 20000) {
                this.$notify({
                  title: '提示',
                  message: '删除成功',
                  type: 'success',
                  duration: 2000
                })
              } else {
                this.$notify({
                  title: '提示',
                  message: res.msg,
                  type: 'error',
                  duration: 2000
                })
              }
            })
          })
      }
    },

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
