<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-col :span="4">
        <el-input v-model="listQuery.name" clearable class="filter-item" placeholder="关键字"></el-input>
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
        <el-select v-model="listQuery.orgId" placeholder="请选择部门" clearable class="filter-item">
          <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
        </el-select>
      </el-col>
      <el-col :span="3">
        <el-select v-model="listQuery.state" placeholder="请选择状态" clearable class="filter-item">
          <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-col>
      <el-col :span="20">
        <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>

        <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
        <el-button class="btnmg" type="success" icon="el-icon-edit" @click="handleopen">开启</el-button>
        <!-- <el-button class="btnmg" type="success" icon="el-icon-edit" @click="handleopen">科普权限开启</el-button>
        <el-button class="btnmg" type="success" icon="el-icon-edit" @click="handleopen">场景编辑开启</el-button> -->
        <el-button class="btnmg" type="success" icon="el-icon-edit" @click="handlenoopen">禁用</el-button>
        <el-button class="btnmg" type="success" icon="el-icon-edit" @click="exportExcel">导出</el-button>
        <!-- <el-button class="btnmg" type="success" icon="el-icon-edit" @click="daoru">导入</el-button> -->
      </el-col>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" @selection-change="handleSelectionChange">
      <el-table-column type="selection" align="center" label="序号" width="50"></el-table-column>
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <!-- <el-table-column prop="realname" align="center" label="真实姓名"></el-table-column> -->
      <el-table-column prop="username" align="center" label="用户名"></el-table-column>
      <el-table-column prop="sex" align="center" label="性别" :formatter="formatsex">
      </el-table-column>
      <el-table-column prop="sno" align="center" label="职工号"></el-table-column>
      <el-table-column prop="realname" align="center" label="学员名"></el-table-column>
      <!-- <el-table-column prop="mima" align="center" label="密码"></el-table-column> -->
      <el-table-column prop="phone" align="center" label="手机号"></el-table-column>
      <el-table-column prop="email" align="center" label="邮箱"></el-table-column>
      <!-- <el-table-column prop="className" align="center" label="年级"></el-table-column>-->
      <el-table-column prop="orgName" align="center" label="单位" :formatter="formatterOrg"></el-table-column>
      <!-- <el-table-column prop="termname" align="center" label="学期"></el-table-column> -->
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column prop="createTime" align="center" label="创建时间"></el-table-column>
      <!-- <el-table-column prop="remark" align="center" label="备注"></el-table-column> -->
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row, 1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row, 2)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleSet(row)">重置密码</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total > 0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="1100px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="150px" :rules="rules" class="data-formline" :disabled="dialogStatus == 'view'">
        <el-row>
          <el-col :span="8">
            <el-form-item prop="username">
              <span slot="label">用户名：</span>
              <el-input v-model="temp.username" placeholder="用户名" maxlength="50" class="addinputwidth" clearable style="width:200px" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="sex">
              <span slot="label">性别：</span>
              <el-radio-group v-model="temp.sex">
                <el-radio :label="1">男</el-radio>
                <el-radio :label="2">女</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="realname">
              <span slot="label">真实姓名：</span>
              <el-input v-model="temp.realname" placeholder="真实姓名" maxlength="25" class="addinputwidth" clearable style="width:200px" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item prop="sno">
              <span slot="label">职工号：</span>
              <el-input v-model="temp.sno" placeholder="职工号" maxlength="50" class="addinputwidth" clearable style="width:200px" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="phone">
              <span slot="label">手机号：</span>
              <el-input v-model="temp.phone" placeholder="手机号" maxlength="11" class="addinputwidth" clearable style="width:200px" />
            </el-form-item>
          </el-col>

          <el-col :span="8">
            <el-form-item prop="email">
              <span slot="label">邮箱：</span>
              <el-input v-model="temp.email" placeholder="邮箱" maxlength="50" class="addinputwidth" clearable style="width:200px" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item prop="classId">
              <span slot="label">状态：</span>
              <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 200px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="classId">
              <span slot="label">科普系统权限：</span>
              <el-select v-model="temp.gmState" placeholder="科普系统权限" clearable class="filter-item" style="width: 200px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item prop="classId">
              <span slot="label">场景编辑权限：</span>
              <el-select v-model="temp.editState" placeholder="请选择场景编辑权限" clearable class="filter-item" style="width: 200px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="orgYuanId">
              <span slot="label">单位:</span>
              <el-col :span="8">
                <el-select v-model="temp.orgYuanId" placeholder="请选择集团" clearable class="filter-item" style="width: 280px" @change="getXi(temp.orgYuanId)" :disabled="!isorgYuanId">
                  <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
              </el-col>
              <el-col :span="8">
                <el-select v-model="temp.orgXiId" placeholder="请选择单位" clearable class="filter-item" style="width: 280px" @change="getZhuanYe(temp.orgXiId)" :disabled="!isorgXiId">
                  <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
              </el-col>
              <el-col :span="8">
                <el-select v-model="temp.proId" placeholder="请选择部门" clearable class="filter-item" style="width: 280px" :disabled="!isorgId">
                  <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
                </el-select>
              </el-col>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="8">
            <el-form-item prop="thumbnail">
              <span slot="label">头像：</span>
              <ImageUpload v-model="temp.photo" :files="temp.filethumb" :limit="1" bucketName="map" class="loadImage" style="float:left; height:200px; border:1px #000000 solid" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="personSign">
              <span slot="label">个人签名：</span>
              <el-input v-model="temp.personSign" placeholder="个人签名" maxlength="125" class="addinputwidth" clearable style="width:850px" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
        <el-button @click="dialogFormVisible = false" v-show="dialogStatus != 'view'">取消</el-button>
        <el-button type="primary" @click="dialogStatus === 'create' ? createData() : updateData()" v-show="dialogStatus != 'view'">确定</el-button>
        <el-button type="primary" @click="dialogFormVisible = false" v-show="dialogStatus == 'view'">关闭</el-button>
      </div>
    </el-dialog>
    <el-dialog title="导入学员" :visible.sync="daoruVisible" width="650px">
      <div>
        <el-form ref="daoruForm" :model="daoruForm" label-width="140px">

          <el-form-item label="集团：">
            <el-select v-model="daoruForm.orgYuanId" placeholder="请选择集团" clearable class="filter-item" @change="getXi(daoruForm.orgYuanId)" :disabled="!isorgYuanId">
              <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="单位：">
            <el-select v-model="daoruForm.orgXiId" placeholder="请选择单位" clearable class="filter-item" @change="getZhuanYe(daoruForm.orgXiId)" :disabled="!isorgXiId">
              <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="部门：">
            <el-select v-model="daoruForm.orgId" placeholder="请选择部门" clearable class="filter-item" @change="getKeCheng(daoruForm)" :disabled="!isorgId">
              <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="年级：">
            <el-select v-model="daoruForm.classId" placeholder="请选择年级" clearable class="filter-item" style="width: 250px" :disabled="!isclassId">
              <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id" />
            </el-select>
          </el-form-item>
          <el-form-item label="文件上传：" prop="pfpdf" :rules="[
        { required: true, message: '请上传文件', trigger: 'blur' },]">
            <div class="content">
              <el-upload class="upload-demo" accept="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet, application/vnd.ms-excel, .csv, .xls" :action="uploadUrl" :on-success="handleSuccess" :data="daoruForm" multiple>
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
                <div class="el-upload__text" style="color: red">请导入.xls, doc, pdf格式文件</div>
              </el-upload>
            </div>
          </el-form-item>
        </el-form>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="daoruVisible = false">取 消</el-button>
        <el-button type="primary" @click="daoruVisible = false">确 定</el-button>
      </span>
    </el-dialog>

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getstudents,
  getList,
  addStudent,
  getStudent,
  editStudent,
  SetPass,
  setStateForDisable,
  setStateForOPen
} from '@/api/shiyan/student'
import {
  // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import {
  // 年级
  getClasses
} from '@/api/shiyan/class'
import {
  // 学期
  getTerms
} from '@/api/shiyan/term'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import { getuser } from '@/utils/auth'
import { export_json_to_excel } from '@/utils/Export2Excel'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import ImageUpload from '@/components/Upload/ImageUpload'
export default {
  name: 'Xueshengguanli',
  components: { Pagination, ImageUpload },

  data() {
    var checkEmail = (rule, value, callback) => {
      //邮箱校验
      const mailReg = /^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+(.[a-zA-Z0-9_-])+/
      if (!value) {
        return callback(new Error('邮箱不能为空!'))
      }
      setTimeout(() => {
        if (mailReg.test(value)) {
          callback()
        } else {
          callback(new Error('请输入正确的邮箱格式!'))
        }
      }, 100)
    }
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
      multipleSelection: [],
      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20
      },
      selectDate: undefined,
      temp: { sex: 1 }, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建',
        view: '查看'
      },
      statename: '开启',
      options: [
        {
          value: 0,
          label: '男'
        },
        {
          value: 1,
          label: '女'
        }
      ],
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
      daoruForm: {},
      daoruVisible: false,
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        email: [
          {
            required: true,
            trigger: 'blur',
            validator: checkEmail
          }
        ],
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
        username: [
          { required: true, message: '请填写用户名', trigger: 'change' }
        ],
        realname: [
          { required: true, message: '请填写真实姓名', trigger: 'change' }
        ],
        phone: [{ required: true, message: '请填写手机号', trigger: 'change' }],
        sno: [{ required: true, message: '请填写职工员', trigger: 'change' }]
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
      // 下拉选择数据
      orgYuanIdName: [],
      orgXiIdName: [],
      orgIdName: [],
      termIdNme: [],
      classIdName: []
    }
  },
  computed: {
    uploadUrl: function() {
      return process.env.VUE_APP_BASE_API + 'st/student/ImportStudent'
    },
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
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
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
    this.getYuan()
    if (this.listQuery.orgYuanId) {
      this.getXi(this.listQuery.orgYuanId)
      if (this.listQuery.orgId) {
        this.getZhuanYe(this.listQuery.orgXiId)
      }
    }
  },
  methods: {
    getphoto() {
      var obj = {
        url: this.temp.photo
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.filethumb = response.data[0].url
        }
      })
    },
    handleSuccess(res, file) {
      this.$message(res.data)
    },
    daoru() {
      this.daoruVisible = true
    },
    handleSelectionChange(val) {
      this.multipleSelection = val
    },
    formatterOrg(row, column, cellValue, index) {
      var yuan = row.orgYuanName ? row.orgYuanName : ''
      var xi = row.orgXiName ? row.orgXiName : ''
      var org = row.orgName ? row.orgName : ''
      var rel = ''
      if (yuan != '') {
        rel = yuan
      }
      if (xi != '') {
        rel = yuan + '/' + xi
      }
      if (xi != '') {
        rel = yuan + '/' + xi + '/' + org
      }
      return rel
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
    // 下拉选院
    getYuan() {
      GetYuanById().then(response => {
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
        Getxis(id).then(response => {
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
        Getzhuanyes(id).then(response => {
          console.log('专业123' + JSON.stringify(response.data))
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
      getClasses().then(response => {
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
      getTerms().then(response => {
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
        sex: 1,
        orgYuanId: '',
        orgXiId: '',
        orgId: '',
        classId: '1',
        teamId: '1',
        state: 1,
        proId: ''
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.dialogStatus = 'create'
      this.temp.sex = 1
      this.dialogFormVisible = true
      this.temp.orgYuanId = this.listQuery.orgYuanId
      this.temp.orgXiId = this.listQuery.orgXiId
      this.temp.proId = this.listQuery.orgId
      this.temp.classId = '1'
      this.temp.teamId = '1'
      // 清空验证
      this.$nextTick(() => {
        this.$refs['dataForm'].clearValidate()
      })
    },
    // 性别
    // select(data) {
    //   console.log(data)
    //   this.temp.sex = data
    // },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          //   if (this.temp.content.indexOf('data:image') !== -1) {
          //     this.$notify({
          //       title: '提示',
          //       message:
          //         '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
          //       type: 'error',
          //       duration: 2000
          //     })
          //     return
          //   }
          this.FormLoading = true
          //   console.log('数据聚聚聚' + JSON.stringify(this.temp))
          addStudent(this.temp).then(response => {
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
                message: '添加失败:' + response.msg,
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
      this.dialogFormVisible = true

      // this.resetTemp()
      const tempData = Object.assign({}, row) // copy obj
      this.FormLoading = true

      getStudent(tempData.id).then(response => {
        // console.log('修改打开:' + JSON.stringify(response.data))
        this.FormLoading = false
        if (response.code === 20000) {
          this.temp = response.data
          this.getYuan()
          this.getXi(this.temp.orgYuanId)
          this.getZhuanYe(this.temp.orgXiId)
          // if (this.temp.photo) {
          //   this.getthumbFile()
          // }
          if (id == 1) {
            this.dialogStatus = 'view'
          } else {
            this.dialogStatus = 'update'
          }
          this.dialogFormVisible = true
          this.$nextTick(() => {
            this.$refs['dataForm'].clearValidate()
          })
        } else {
          this.$notify({
            title: '失败',
            message: '修改失败',
            type: 'error'
          })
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
          delete this.temp.fileList
          editStudent(this.temp).then(response => {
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
      getStudent(tempData.id).then(response => {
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
    handleSet(row) {
      this.$confirm('此操作将重置该用户密码, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          const tempData = Object.assign({}, row) // copy obj
          // console.log('测试删除ID' + JSON.stringify(tempData.id))
          SetPass(tempData).then(response => {
            if (response.code === 20000) {
              console.log('重置密码' + JSON.stringify(response))
              this.$notify({
                title: '提示',
                message: '重置密码成功',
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
            message: '已取消重置'
          })
        })
    },
    handleopen() {
      var self = this
      if (this.multipleSelection.length == 0) {
        this.$alert('请勾选要开启的数据', '提示')
      } else {
        this.$confirm('是否确认开启该记录, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          for (const o of self.multipleSelection) {
            setStateForOPen(o).then(response => {})
          }
          self.cur_page = 1
          self.getList()
        })
      }
    },
    handlenoopen() {
      var self = this
      if (this.multipleSelection.length == 0) {
        this.$alert('请勾选要禁用的数据', '提示')
      } else {
        this.$confirm('是否确认禁用启该记录, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          for (const o of self.multipleSelection) {
            setStateForDisable(o).then(response => {})
          }
          self.cur_page = 1
          self.getList()
        })
      }
    },
    formatsex(row, column, cellValue, index) {
      var sex = ''
      switch (row.sex) {
        case 1:
          sex = '男'
          break
        case 2:
          sex = '女'
          break
      }
      return sex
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
    exportExcel() {
      this.$confirm('确定要导出当前数据？', '提示', {
        dangerouslyUseHTMLString: true,
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      })
        .then(() => {
          this.getExpportData()
        })
        .catch(() => {})
    }, // 导出数据
    getExpportData: function() {
      var self = this
      // --导出过程中等待动作
      const loading = this.$loading({
        lock: true,
        text: '正在导出，请稍等......',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
      //   this.url = process.env.VUE_APP_BASE_API + 'InsureController/GetVInsures'
      //   this.$axios
      //     .post(this.url, obj)
      getstudents(self.listQuery)
        .then(
          res => {
            // --查询完成
            if (res.data.length > 0) {
              require.ensure([], () => {
                const tHeader = [
                  '序号',
                  '用户名',
                  '性别',
                  '职工员',
                  '学员名',
                  '手机号',
                  '集团',
                  '单位',
                  '部门',
                  // '年级',
                  // '学期',
                  '状态',
                  '创建时间'
                ]
                const filterVal = [
                  'index',
                  'username',
                  'sex',
                  'sno',
                  'realname',
                  'phone',
                  'orgYuanName',
                  'orgXiName',
                  'orgName',
                  // 'className',
                  // 'termname',
                  'state',
                  'createTime'
                ]
                var templist = res.data
                var i = 1
                templist.forEach(element => {
                  element.index = i++
                })
                const data = self.formatJson(filterVal, templist)
                export_json_to_excel(tHeader, data, '学员列表')
              })
            } else {
              this.$message({
                message: '数据出錯，请联系管理员',
                duration: 2000,
                type: 'warning'
              })
            }
            // 关闭等待
            loading.close()
          },
          error => {
            // 关闭等待
            this.$message({
              message: '数据出錯，请联系管理员',
              duration: 2000,
              type: 'warning'
            })
            loading.close()
          }
        )
        .catch(res => {
          // 关闭等待
          this.$message('请与管理员联系')
          loading.close()
        })
    },
    formatJson(filterVal, jsonData) {
      return jsonData.map(v => filterVal.map(j => v[j]))
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep .loadImage {
  img {
    height: 200px;
  }
}
</style>
