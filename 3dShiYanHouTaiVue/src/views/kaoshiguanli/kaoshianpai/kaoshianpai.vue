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
              <el-select v-model="listQuery.orgYuanId" placeholder="请选择集团" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)">
                <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
              </el-col>
            <el-col :span="3" v-show="isorgXiId">
             <el-select v-model="listQuery.orgXiId" placeholder="请选择单位" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
                <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
          <el-col :span="3" v-show="isorgId">
            <el-select v-model="listQuery.orgId" placeholder="请选择部门" clearable class="filter-item"  @change="getKeCheng(listQuery)">
                <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
            <!-- <el-col :span="3" v-show="isclassId">
             <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id"  />
              </el-select>
            </el-col>
             <el-col :span="3" v-show="istermId">
            <el-select v-model="listQuery.termId" placeholder="请选择学期" clearable class="filter-item"  @change="getKeCheng(listQuery)">
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id"  />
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
             <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
             <el-button v-if="menuState.add"  class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
           </el-col>
    </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="orgName" align="center" label="单位" :formatter="formatterOrg"></el-table-column>
      <!-- <el-table-column prop="termname" align="center"  label="学期" ></el-table-column>
     <el-table-column prop="className" align="center" label="年级" ></el-table-column>
     <el-table-column prop="currName" align="center" label="课程" ></el-table-column> -->
      <el-table-column  prop="stuYear"  align="center" label="学年"></el-table-column>
      <el-table-column  prop="testPageName"  align="center"  label="试卷名"></el-table-column>
      <el-table-column  prop="testType"  align="center"  label="试卷类别" :formatter="formattype" ></el-table-column>
      <el-table-column  prop="fullMark"  align="center"  label="满分"></el-table-column>
      <el-table-column  prop="teststart"  align="center"  label="考试开始时间"></el-table-column>
      <el-table-column  prop="testend"  align="center"  label="考试结束时间"></el-table-column>
       <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
          <!-- <el-button size="mini" type="danger" @click="handleDelete(row)">删除</el-button> -->
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog  :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="900px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
       <el-row>
          <el-form-item  prop="orgYuanId">
              <span slot="label">单位:</span>
              <el-col :span="8">
                <el-select v-model="temp.orgYuanId" placeholder="请选择集团" clearable class="filter-item" @change="getXi(temp.orgYuanId)" :disabled="!isorgYuanId">
                  <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
              </el-col>
              <el-col :span="8">
                <el-select v-model="temp.orgXiId" placeholder="请选择单位" clearable class="filter-item" @change="getZhuanYe(temp.orgXiId)" :disabled="!isorgXiId">
                  <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
               </el-col>
              <el-col :span="8">
                <el-select v-model="temp.orgId" placeholder="请选择部门" clearable class="filter-item"  @change="getKeCheng(temp)" :disabled="!isorgId">
                  <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
              </el-col>
           </el-form-item>
        </el-row>
         <!-- <el-row>
          <el-col :span="12" >
            <el-form-item  prop="classId">
              <span slot="label">年级：</span>
              <el-select v-model="temp.classId" placeholder="请选择年级" clearable  style="width: 220px" @change="getKeCheng(temp)" :disabled="!isclassId">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
            <el-col :span="12" >
             <el-form-item  prop="termId">
              <span slot="label">学期：</span>
              <el-select v-model="temp.termId" placeholder="请选择学期" clearable class="filter-item" style="width: 220px"  @change="getKeCheng(temp)" :disabled="!istermId">
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row> -->
        <el-row>
          <el-col :span="24">
            <el-form-item  prop="stuYear">
              <span slot="label">学年：</span>
              <el-input v-model="temp.stuYear" placeholder="学年" maxlength="125" class="addinputwidth" clearable style="width:650px"  />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item prop="currId">
               <span slot="label">课程：</span>
                <el-select v-model="temp.currId" placeholder="请选择课程" clearable class="filter-item" style="width:250px">
              <el-option v-for="item in currIdName" :key="item.id" :label="item.currName" :value="item.id" />
            </el-select>
            </el-form-item>
          </el-col> -->

</el-row>
<el-row>
   <el-col :span="12">
            <el-form-item  prop="testType">
              <span slot="label">考试项类别：</span>
               <el-select v-model="temp.testType" placeholder="请选择类别" clearable class="filter-item" style="width: 250px" @change="testTypeChange(temp)">
              <el-option v-for="item in testtypes" :key="item.value" :label="item.label" :value="item.value" />
            </el-select></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item  prop="tpId" v-show="temp.testType!=2">
              <span slot="label">试卷：</span>
               <el-select v-model="temp.tpId" placeholder="请选择试卷" clearable class="filter-item" style="width: 250px" >
              <el-option v-for="item in testPages" :key="item.id" :label="item.tpName" :value="item.id" />
            </el-select>
             </el-form-item>
             <el-form-item prop="exId"  v-show="temp.testType==2">
               <span slot="label">实训：</span>
              <el-select v-model="temp.exId" placeholder="请选择实训" clearable class="filter-item" style="width: 250px" >
              <el-option v-for="item in experiments" :key="item.id" :label="item.experName" :value="item.id" />
              </el-select>
             </el-form-item>

          </el-col>

    </el-row>
   <el-row>
          <el-col :span="12">
            <el-form-item  prop="fullMark">
              <span slot="label">满分：</span>
              <el-input v-model="temp.fullMark" placeholder="满分" maxlength="125" class="addinputwidth" clearable  style="width: 250px"/>
            </el-form-item>
          </el-col>
            <el-col :span="12">
             <el-form-item prop="state" label-width="100px">
            <span slot="label">状态：</span>
            <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 250px">
              <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item  prop="teststart">
              <span slot="label">开始时间：</span>
            <el-date-picker
                    v-model="temp.teststart"
                    type="datetime"
                    value-format="yyyy-MM-dd HH:mm:ss"
                    placeholder="考试开始时间"
                    style="width: 250px">
                  </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item  prop="testend">
              <span slot="label">结束时间：</span>
              <el-date-picker
                    v-model="temp.testend"
                    type="datetime"
                    value-format="yyyy-MM-dd HH:mm:ss"
                    placeholder="考试结束时间"
                    style="width: 250px">
                  </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
         <el-col :span="24">
              <el-form-item  prop="remark">
                <span slot="label">备注：</span>
                <el-input v-model="temp.remark" type="textarea" :rows="3" placeholder="备注" class="addinputwidth" clearable  style="width: 700px"/>
              </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
        <el-button @click="dialogFormVisible = false">关闭</el-button>
        <el-button type="primary" :vv-show="dialogStatus!='view'" @click="dialogStatus==='create'?createData():updateData()">确定</el-button>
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
import {
  getExperiments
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

import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import { getuser } from '@/utils/auth'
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
        classId: '1',
        termId: '1',
        currId: '1',
        state: ''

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
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
        stuYear: [{ required: true, message: '请填写学年', trigger: 'change' }],
        currId: [{ required: true, message: '请选择课程', trigger: 'change' }],
        testtype: [{ required: true, message: '请选考试项类别', trigger: 'change' }],
        // tpId: [{ required: true, message: '请选择试卷', trigger: 'change' }],
        fullMark: [{ required: true, message: '请填写学分', trigger: 'change' }],
        teststart: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
        testend: [{ required: true, message: '请选择结束时间', trigger: 'change' }]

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
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()

    // 院
    this.getyuan()
    // // 年级
    // this.getNianJi()
    // // 学期
    // this.getXueqi()
    if (this.listQuery.orgYuanId) {
      this.getXi(this.listQuery.orgYuanId)
      if (this.listQuery.orgId) {
        this.getZhuanYe(this.listQuery.orgXiId)
      }
      this.getKeCheng(this.listQuery)
    }
  },
  methods: {

    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    },
    formattype(row, column, cellValue, index) {
      var testType = ''
      switch (row.testType) {
        case 1:
          testType = '试卷'
          break
        case 2:
          testType = '实训'
          break
      }
      return testType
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
    testTypeChange(temp) {
      if (temp.testType == 1) {
        this.temp.tpId = ''
        this.gettestPages(temp)
      } else {
        this.temp.exId = ''
        this.getexperiments(temp)
      }
    },
    getexperiments(temp) {
      getExperiments(temp).then((response) => {
        // console.log('11' +JSON.stringify(response))
        if (response.code === 20000) {
          this.experiments = response.data
        } else {
          this.experiments = []
        }
      })
    },
    gettestPages(temp) {
      getTests(temp).then((response) => {
        // console.log('11' +JSON.stringify(response))
        if (response.code === 20000) {
          this.testPages = response.data
        } else {
          this.testPages = []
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
      this.termIdNme = []
      getTerms().then((response) => {
        if (response.code === 20000) {
          this.termIdNme = response.data
        } else {
          this.termIdNme = []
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
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '1',
        termId: '1',
        state: '',
        currId: '1',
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
      this.temp.orgYuanId = this.listQuery.orgYuanId
      this.temp.orgXiId = this.listQuery.orgXiId
      this.temp.orgId = this.listQuery.orgId
      this.temp.classId = this.listQuery.classId
      this.temp.termId = this.listQuery.termId
      this.temp.currId = this.listQuery.currId
      this.$refs['dataForm'].resetFields()
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          if (this.temp.testType == 1) { this.temp.testId = this.temp.tpId } else if (this.temp.testType == 2) { this.temp.testId = this.temp.exId }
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
      if (id == 1) this.dialogStatus = 'view'; else this.dialogStatus = 'update'
      this.getXi(row.orgYuanId)
      this.getZhuanYe(row.orgXiId)
      this.getXueqi()
      if (row.orgYuanId) {
        this.getXi(row.orgYuanId)
        if (row.orgId) {
          this.getZhuanYe(row.orgXiId)
        }
        this.getKeCheng(row)
        if (this.temp.testType == 1) {
          this.temp.tpId = this.temp.testId
          this.gettestPages(this.temp)
        } else {
          this.temp.exId = this.temp.testId
          this.getexperiments(this.temp)
        }
      }

      if (id == 1) this.dialogStatus = 'view'; else this.dialogStatus = 'update'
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
