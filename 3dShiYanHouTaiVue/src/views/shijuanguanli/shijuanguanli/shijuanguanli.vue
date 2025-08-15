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
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id" />
              </el-select>
            </el-col>
              <el-col :span="3">
               <el-select v-model="listQuery.currId" placeholder="请选择课程" clearable class="filter-item" @change="getTeachers(listQuery)">
              <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
            </el-select>
            </el-col> -->
            <el-col :span="3">
            <el-select v-model="listQuery.state" placeholder="请选择状态" clearable class="filter-item" >
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-col>
            <el-col  :span="6">
              <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
              <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
            </el-col>
    </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="tpName"  align="center" label="试卷名"></el-table-column>
      <el-table-column prop="username" align="center" label="出卷教师" ></el-table-column>
      <el-table-column prop="answerTime" align="center" label="答卷时间" ></el-table-column>
      <el-table-column prop="stuYear" align="center" label="学年" ></el-table-column>
      <el-table-column prop="orgName" align="center" label="专业" :formatter="formatterOrg"></el-table-column>
    <!-- <el-table-column prop="termname" align="center"  label="学期" ></el-table-column>
     <el-table-column prop="className" align="center" label="年级" ></el-table-column>
    <el-table-column prop="currName" align="center" label="课程"></el-table-column> -->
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
    <el-dialog  :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="800px" :close-on-click-modal="false">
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
              <el-select v-model="temp.classId" placeholder="请选择年级" clearable class="filter-item" style="width: 250px" @change="getKeCheng(temp)" :disabled="!isorgYuanId">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
            <el-col :span="12" >
             <el-form-item  prop="termId">
              <span slot="label">学期：</span>
              <el-select v-model="temp.termId" placeholder="请选择学期" clearable class="filter-item" style="width: 250px" @change="getKeCheng(temp)" :disabled="!isorgYuanId">
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>-->
        <el-row>
          <el-col :span="12">
            <el-form-item  prop="stuYear">
              <span slot="label">学年：</span>
              <el-input v-model="temp.stuYear" placeholder="学年" maxlength="125" class="addinputwidth" clearable style="width:250px" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item prop="currId">
               <span slot="label">课程：</span>
                <el-select v-model="temp.currId" placeholder="请选择课程" clearable class="filter-item" @change="getTeachers(temp)">
              <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
            </el-select>
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
          <el-form-item  prop="tpName">
              <span slot="label">试卷名：</span>
              <el-input v-model="temp.tpName" placeholder="试卷名"  class="addinputwidth" clearable  style="width:250px"/>
            </el-form-item>
        </el-col>

</el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item  prop="userId">
              <span slot="label">出卷教师：</span>
             <el-select v-model="temp.userId" placeholder="请选择出卷教师" clearable class="filter-item" style="width: 250px">
                <el-option v-for="item in teachers" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item  prop="answerTime">
              <span slot="label">答卷开始时间：</span>
              <el-date-picker v-model="temp.answerTime" format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" type="datetime" placeholder="选择日期时间" style="width:250px"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

<table
          cellpadding="0"
          cellspacing="0"
          width="100%"
          class="table-diy table-print"
          style="text-align: center;    border: 5px"
         v-show="temp.subType!='3'"
        >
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
                  <el-option
                    v-for="item in subIds"
                    :key="item.id"
                    :label="item.subjectContent"
                    :value="item.id"
                  ></el-option>
                </el-select>
              </td>
              <td>
                <el-input v-model="item.fraction" style="width: 150px"></el-input>
              </td>

              <td style="width: 100px">
                <el-button
                  icon="el-icon-minus"
                  style="padding:6px"
                  size="mini"
                  circle
                  @click.prevent="removeDomain(item,1)"
                ></el-button>
              </td>
            </tr>
            <tr>
              <td colspan="3"></td>
              <td>
                <el-button
                  icon="el-icon-plus"
                  style="padding:6px"
                  size="mini"
                  circle
                  @click="addDomain(1)"
                ></el-button>
              </td>
            </tr>
          </tbody>
        </table>
<el-row>
      <el-form-item prop="state" label-width="100px">
            <span slot="label">状态：</span>
            <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 250px">
              <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </el-form-item>

      </el-row>
       <el-row>
           <el-form-item  prop="remark">
              <span slot="label">备注：</span>
              <el-input v-model="temp.remark" placeholder="备注"  type="textarea" :rows="3" class="addinputwidth" clearable style="width:600px"/>
            </el-form-item>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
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
  delTestpage
} from '@/api/shiyan/testpage'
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
import { // 学期
  getteachers
} from '@/api/sys/user'
import {
  getSubjects
} from '@/api/shiyan/subject'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import { getuser } from '@/utils/auth'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Shijuanguanli',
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
        pageNumber: 1,
        pageSize: 20,
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        state: '',
        currId: ''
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
        tpName: [{ required: true, message: '请填写试卷名', trigger: 'change' }],
        userId: [{ required: true, message: '请选择出卷老师', trigger: 'change' }],
        answerTime: [{ required: true, message: '请选择答卷开始时间', trigger: 'change' }]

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
      // this.getKeCheng(this.listQuery)
    }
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
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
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
        classId: '1',
        termId: '1'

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
      this.$nextTick(() => {
        this.$refs['dataForm'].clearValidate()
      })
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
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
      this.soptions = [

      ]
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
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))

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
          delTestpage(tempData.id).then(response => {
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
.thead{padding: 20px 20px !important;}
.table-diy{padding: 10px;border: 1px solid #d5d7da;}
.table-diy td{border: 1px solid #d5d7da;padding: 10px 20px;}
</style>
