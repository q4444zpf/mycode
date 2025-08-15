<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-row>
        <el-col :span="3">
          <el-select v-model="listQuery.state" placeholder="请选择状态" clearable class="filter-item">
            <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-col>
        <el-col :span="6">
          <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
          <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
        </el-col>
      </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="testType" align="center" label="试卷类别" :formatter="formattype"></el-table-column>
      <el-table-column prop="testPageName" align="center" label="试卷名"></el-table-column>
      <el-table-column prop="fullMark" align="center" label="满分"></el-table-column>
      <el-table-column prop="teststart" align="center" label="考试开始时间"></el-table-column>
      <el-table-column prop="testend" align="center" label="考试结束时间"></el-table-column>
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="900px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col :span="12">
            <el-form-item prop="testType">
              <span slot="label">考试项类别：</span>
              <el-select v-model="temp.testType" placeholder="请选择类别" clearable class="filter-item" style="width: 250px" @change="testTypeChange(temp)">
                <el-option v-for="item in testtypes" :key="item.value" :label="item.label" :value="item.value" />
              </el-select></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="tpId" v-show="temp.testType!=2">
              <span slot="label">试卷：</span>
              <el-select v-model="temp.testId" placeholder="请选择试卷" clearable class="filter-item" style="width: 250px">
                <el-option v-for="item in testPages" :key="item.id" :label="item.tpName" :value="item.id" />
              </el-select>
            </el-form-item>
            <el-form-item prop="exId" v-show="temp.testType==2">
              <span slot="label">实训：</span>
              <el-select v-model="temp.exId" placeholder="请选择实训" clearable class="filter-item" style="width: 250px">
                <el-option v-for="item in experiments" :key="item.id" :label="item.experName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="fullMark">
              <span slot="label">满分：</span>
              <el-input v-model="temp.fullMark" placeholder="满分" maxlength="125" class="addinputwidth" clearable style="width: 250px" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="state">
              <span slot="label">状态：</span>
              <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 250px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="teststart">
              <span slot="label">开始时间：</span>
              <el-date-picker v-model="temp.teststart" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="考试开始时间" style="width: 250px">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="testend">
              <span slot="label">结束时间：</span>
              <el-date-picker v-model="temp.testend" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="考试开始时间" style="width: 250px">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="remark">
              <span slot="label">备注：</span>
              <el-input v-model="temp.remark" type="textarea" :rows="3" placeholder="备注" class="addinputwidth" clearable style="width: 700px" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">关闭</el-button>
        <el-button type="primary" v-show="this.dialogStatus!='view'" @click="dialogStatus==='create'?createData():updateData()">确定</el-button>
      </div>
    </el-dialog>

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getList,
  addgroupexam,
  getById,
  editgroupexam,
  delAllByIds
} from '@/api/shiyan/groupexam'
import {
  getTests
} from '@/api/shiyan/testpage'
import { ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Kaoshianpai',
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
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [],
      //
      value1: '',
      //
      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20,
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        currId: '',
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
      testPages: [],
      experiments: [],
      // 院
      orgYuanIdName: [],
      // 系
      orgXiIdName: [],
      // 专业
      orgIdName: [],
      // 课程
      currIdName: [],

      // 学期
      termIdNme: [],
      // 年级
      classIdName: [],
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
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
      testtypes: [
        {
          value: 1,
          label: '试卷'
        },
        {
          value: 2,
          label: '实训'
        }
      ],
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        // stuYear: [{ required: true, message: '请填写学年', trigger: 'change' }],
      },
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
    // 查询试卷列表
    this.getTestPages()
    // 加载列表
    this.getList()
  },
  methods: {

    formatterOrg(row, column, cellValue, index) {
      return row
    },
    formattype(row, column, cellValue, index) {
      var testType = ''
      switch (row.testType) {
        case 1:
          testType = '试卷'
          break
        case 2:
          testType = '实训'
          break
      }
      return testType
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
    testTypeChange(temp) {
      if (temp.testType == 1) {
        this.temp.tpId = ''
        this.getTestPages()
      } else {
        this.temp.exId = ''
        this.getexperiments(temp)
      }
    },
    getTestPages() {
      getTests().then((response) => {
        console.log('jddkz', response)
        if (response.code === 20000) {
          this.testPages = response.data
        } else {
          this.testPages = []
        }
      })
    },
    init() {
      // 根据当前用户.加载当前页面的按钮权限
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
    // 搜索条件时间
    selectTime(obj) {
      if (obj == null) {
        this.listQuery.startDate = ''
        this.listQuery.endDate = ''
      }
    },
    // 查询列表信息
    getList() {
      getList(this.listQuery).then(response => {
        // console.log('列表查询结果：' + JSON.stringify(response))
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
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        state: 1,
        currId: '',
        exId: '',
        tpId: '',
        testId: ''

      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          if (this.temp.testType == 1) { this.temp.testId = this.temp.testId } else if (this.temp.testType == 2) { this.temp.testId = this.temp.exId }
          addgroupexam(this.temp).then(response => {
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
    handleUpdate(row, id) {
      this.temp = row
      this.dialogFormVisible = true
      if (id == 1) {
        this.dialogStatus = 'view'
      } else {
        this.dialogStatus = 'update'
      }
      this.dialogFormVisible = true
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          if (this.temp.testType == 1) { this.temp.testId = this.temp.tpId } else if (this.temp.testType == 2) { this.temp.testId = this.temp.exId }

          editgroupexam(this.temp).then(response => {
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
          delAllByIds(tempData.id).then(response => {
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
