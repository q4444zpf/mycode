<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <el-form ref="form" class="filter-container">
      <el-input class="filter-item searchinputw" placeholder="学员姓名" clearable v-model="listQuery.name"></el-input>
      <el-input class="filter-item searchinputw" placeholder="手机号" clearable v-model="listQuery.phone"></el-input>
      <el-select v-model="listQuery.orgId" placeholder="所属单位" clearable class="filter-item">
        <el-option v-for="item in organizationList" :key="item.id" :label="item.orgName" :value="item.id"></el-option>
      </el-select>
      <el-button type="primary" @click="getList" class="btnmgleft">查询</el-button>
      <el-button type="success" @click="handleCreate" class="btnmg">创建</el-button>
      <el-button type="danger" @click="handleRemove" class="btnmg">删除</el-button>
    </el-form>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" @selection-change="handleSelectionChange">
      <el-table-column type="selection" align="center" label="序号" width="55"></el-table-column>
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="realname" align="center" label="学员姓名"></el-table-column>
      <el-table-column prop="orgName" align="center" label="所属单位"></el-table-column>
      <el-table-column prop="username" align="center" label="登录账号"></el-table-column>
      <el-table-column prop="phone" align="center" label="手机号"></el-table-column>
      <el-table-column prop="email" align="center" label="邮箱"></el-table-column>
      <el-table-column prop="sex" align="center" label="性别" :formatter="formatSex"></el-table-column>
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column prop="createTime" align="center" label="创建时间"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleSet(row)">重置密码</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="1100px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="200px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col :span="10">
            <el-form-item prop="realname">
              <span slot="label">学员姓名：</span>
              <el-input v-model="temp.realname" placeholder="学员姓名" maxlength="125" clearable class="addinputwidth" />
            </el-form-item>
          </el-col>
          <el-col :span="14">
            <el-form-item prop="orgId">
              <span slot="label">所属单位：</span>
              <el-select v-model="temp.orgId" placeholder="请选择单位" clearable class="filter-item addinputwidth">
                <el-option v-for="item in organizationList" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="10">
            <el-form-item prop="username">
              <span slot="label">登陆账号：</span>
              <el-input v-model="temp.username" placeholder="登录账号" maxlength="11" class="addinputwidth" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="14">
            <el-form-item prop="password">
              <span slot="label">账号密码：</span>
              <el-input v-model="temp.password" placeholder="账号密码" maxlength="125" class="addinputwidth" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="10">
            <el-form-item prop="phone">
              <span slot="label">手机号：</span>
              <el-input v-model="temp.phone" placeholder="手机号/登录账号" maxlength="125" class="addinputwidth" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="10">
            <el-form-item prop="email">
              <span slot="label">邮箱：</span>
              <el-input v-model="temp.email" placeholder="邮箱" maxlength="125" class="addinputwidth" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="10">
            <el-form-item prop="sex">
              <span slot="label">性别:</span>
              <el-select v-model="temp.sex" placeholder="请选择性别" clearable class="filter-item addinputwidth">
                <el-option v-for="item in genderOption" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false" v-show="dialogStatus!='view'">取消</el-button>
        <el-button type="primary" @click="dialogStatus==='create'?createData():updateData()" v-show="dialogStatus!='view'">确定</el-button>
        <el-button type="primary" @click="dialogFormVisible = false" v-show="dialogStatus=='view'">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  getList,
  addStudent,
  getStudent,
  editStudent,
  SetPass,
  delStudent
} from '@/api/shiyan/student'
import {
  getOrganizationList
} from '@/api/shiyan/organization'
import { ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Xueshengguanli',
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
      // 性别
      genderOption: [
        {
          value: 1,
          title: '男'
        },
        {
          value: 2,
          title: '女'
        }
      ],
      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20
      },
      temp: { sex: 1 }, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建',
        view: '查看'
      },
      statename: "开启",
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
      multipleSelection: [],
      daoruVisible: false,
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        realName: [{ required: true, message: '请填写学员姓名', trigger: 'change' }],
        orgId: [{ required: true, message: '请选择专业', trigger: 'blur' }],
        username: [{ required: true, message: '请填写用户名', trigger: 'change' }],
        phone: [{ required: true, message: '请填写手机号', trigger: 'change' }],
      },
      organizationList: [],
    }
  },
  computed: {
    uploadUrl: function () {
      return (
        process.env.VUE_APP_BASE_API +
        'st/student/ImportStudent'
      )
    },
    ...mapGetters([
      'id',
      'roles',
      'rolesIds',
      'departmentId',
      'departmentCode'
    ])
  },
  created() {
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
    this.selfGetOrganizationList()
  },
  methods: {
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
    // 下拉选单位
    selfGetOrganizationList() {
      getOrganizationList({ state: 1 }).then((response) => {
        if (response.code === 20000) {
          this.organizationList = response.data.records
        } else {
          this.organizationList = []
        }
      })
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
    // 查询列表信息
    getList() {
      this.listLoading = true
      getList(this.listQuery).then((response) => {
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
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        orgId: '',
        state: 1,
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      this.dialogStatus = 'create'
      this.temp.sex = 1
      this.dialogFormVisible = true
      // 清空验证
      this.$nextTick(() => {
        this.$refs['dataForm'].clearValidate()
      })
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.FormLoading = true
          // console.log('数据聚聚聚' + JSON.stringify(this.temp))
          addStudent(this.temp).then((response) => {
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
                message: response.msg,
                type: 'error',
                duration: 2000
              })
            }
          })
        }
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
            delStudent({ ids: ids }).then(res => {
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
    // 打开修改对话框
    handleUpdate(row, id) {
      this.dialogFormVisible = true
      const tempData = Object.assign({}, row) // copy obj
      this.FormLoading = true
      getStudent(tempData.id).then(response => {
        this.FormLoading = false
        if (response.code === 20000) {
          this.temp = response.data
          if (id == 1) { this.dialogStatus = 'view' } else { this.dialogStatus = 'update' }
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
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.FormLoading = true
          delete this.temp.fileList
          editStudent(this.temp).then((response) => {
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
          SetPass(tempData).then((response) => {
            if (response.code === 20000) {
              // console.log('重置密码' + JSON.stringify(response))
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
    formatSex(row, column, cellValue, index) {
      var state = ''
      switch (row.state) {
        case 1:
          state = '男'
          break
        case 0:
          state = '女'
          break
      }
      return state
    },
  }
}
</script>
<style scoped>
</style>
