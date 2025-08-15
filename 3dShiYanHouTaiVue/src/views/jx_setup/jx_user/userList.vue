<template>
  <!--系统设置 用户管理 -->
  <div class="app-container">
    <!-- 搜索版块 -->
    <el-form ref="form" class="filter-container">
      <el-input class="filter-item searchinputw" placeholder="姓名" clearable v-model="listQuery.name"></el-input>
      <el-input class="filter-item searchinputw" placeholder="登陆账号" clearable v-model="listQuery.username"></el-input>
      <el-select v-model="listQuery.role" placeholder="角色" clearable class="filter-item">
        <el-option v-for="item in roleList" :key="item.id" :label="item.name" :value="item.id"></el-option>
      </el-select>
      <el-select v-model="listQuery.state" placeholder="状态" clearable class="filter-item">
        <el-option v-for="item in statusArry" :key="item.value" :label="item.title" :value="item.value"></el-option>
      </el-select>
      <el-button type="primary" @click="getList" class="btnmgleft">查询</el-button>
      <el-button type="success" @click="handleCreate" class="btnmg">创建</el-button>
    </el-form>
    <el-table class="eltab" style="width: 100%" :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row>
      <el-table-column type="index" :index="indexMethod" align="center" />
      <el-table-column prop="name" align="center" label="用户姓名">
        <template slot-scope="scope">
          <span>{{scope.row.name}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="username" align="center" label="登录账号">
        <template slot-scope="scope">
          <span>{{ scope.row.username}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="rolesName" align="center" label="角色">
        <template slot-scope="scope">
          <span>{{ scope.row.rolesName}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="departmentTitle" align="center" label="所属单位">
        <template slot-scope="scope">
          <span>{{ scope.row.orgName}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" align="center" label="状态">
        <template slot-scope="scope">
          <span>{{ scope.row.state ===1?'启用':'禁用' }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="操作" width="300px">
        <template slot-scope="scope">
          <el-button v-if="menuState.view" size="mini" type="success" class="btnmgb" @click="handleUpdate(scope.row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="primary" class="btnmgb" @click="handleUpdate(scope.row,2)">编辑</el-button>
          <el-button v-if="menuState.edit" size="mini" type="primary" class="btnmgb" @click="HandleResetPass(scope.row)">重置密码</el-button>
          <!-- <el-button v-if="menuState.delete" size="mini" type="danger" class="btnmgb" @click="handleDelete(scope.row)">删除</el-button> -->
        </template>
      </el-table-column>
    </el-table>

    <!-- 翻页 -->
    <div class="pagination">
      <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    </div>
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="600px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" label-position="right" class="data-formline" label-width="150px" v-loading="FormLoading" :rules="rules" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col :span="24">
            <el-form-item prop="name">
              <span slot="label">用户姓名：</span>
              <el-input v-model="temp.name" maxlength="25" placeholder="用户姓名" class="addinputwidth" style="width:380px;" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="username">
              <span slot="label">登录账号：</span>
              <el-input v-model="temp.username" maxlength="11" placeholder="登录账号" class="addinputwidth" style="width:380px;" clearable />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="roleId">
              <span slot="label">所属角色：</span>
              <el-select v-model="temp.roleId" placeholder="请选择角色" clearable @change="orleSelect" class="filter-item" style="width: 220px">
                <el-option v-for="item in roleList" :key="item.id" :label="item.name" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="orgId">
              <span slot="label">所属单位：</span>
              <el-select v-model="temp.orgId" placeholder="请选择所属单位" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in organizationList" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="status">
              <span slot="label">用户状态：</span>
              <el-select v-model="temp.state" placeholder="请选择用户状态" class="filter-item" style="width: 220px">
                <el-option v-for="item in statusArry" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">关闭</el-button>
        <el-button type="primary" @click="dialogStatus==='create'?createData():updateData()" v-show="dialogStatus!='view'">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import {
  getUserPageList,
  addUser,
  editUser,
  deleteUser,
  resetUserPass
} from '@/api/sys/index'
import {
  getOrganizationList,
} from '@/api/shiyan/organization'
import { getListByType } from '@/api/sys/role'
import { ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination'
export default {
  name: 'Usermanager',
  components: { Pagination },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  data() {
    /* 是否手机号码*/
    var validatePhone = function (rule, value, callback) {
      const reg = /^[1][3,4,5,7,8][0-9]{9}$/
      if (value == '' || value == undefined || value == null) {
        callback()
      } else {
        if (!reg.test(value) && value != '') {
          callback(new Error('请使用正确的电话号码作为账号'))
        } else {
          callback()
        }
      }
    }
    /* 是否身份证*/
    var validatezjhm = function (rule, value, callback) {
      const reg = /^(^[1-9]\d{7}((0\d)|(1[0-2]))(([0|1|2]\d)|3[0-1])\d{3}$)|(^[1-9]\d{5}[1-9]\d{3}((0\d)|(1[0-2]))(([0|1|2]\d)|3[0-1])((\d{4})|\d{3}[X])$)$/
      if (value == '' || value == undefined || value == null) {
        callback()
      } else {
        if (!reg.test(value) && value != '') {
          callback(new Error('请输入正确的身份证号码'))
        } else {
          callback()
        }
      }
    }
    return {
      // --按钮菜单-------
      menuState: {
        width: '220px',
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
      // ---列表查询-----
      tableKey: 0,
      list: null,
      total: 0,
      listLoading: true,
      FormLoading: false, // 按钮加载
      listQuery: {
        pageNumber: 1,
        pageSize: 10,
        startDate: '', // 时间
        endDate: '',
        title: '', //
        name: '', //
        status: '',
        roleId: '',
        communityId: '',
        roleType: '-1'
      },
      selectDate: undefined,
      departmentcodeTemp: undefined,
      temp: {
        name: '',
        username: '', // 用户名
        password: '', // 密码
        departmentId: '', // 所属机构
        userType: '', // 用户类型
        phone: '', // 联系电话
        certificates: '', // 身份证号
        enabled: 0, // 是否禁用
        communityId: '', // 小区id
        status: 0, // 用户状态（正常1、待签约2、离开3）
        dataElement: '', // 数据元内部标识符
        determiners: '', // 限定词内部标识符
        dataItem: '', // 数据项标识符
        state: 1, // 信息状态
        token: '',
        userNumber: '', // 员工编号
        gender: 1, // 性别
        age: 0, // 年龄
        serviceType: '', // 服务类型
        address: '' // 居住地址
      }, // 添加和修改
      templook: {}, // 查看实体
      roleList: [],
      roleTypeName: '',
      props: {
        value: 'id',
        label: 'title',
        children: 'children'
      },
      // 状态
      statusArry: [
        {
          value: 1,
          title: '启用'
        },
        {
          value: 0,
          title: '停用'
        }
      ],
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      textMap: {
        update: '编辑',
        create: '创建',
        view: '查看'
      },
      FangWuLeiBie: [], // 服务类别
      SheQuOption: [], // 社区
      organizationList: [],
      rules: {
        name: [{ required: true, message: '请填写姓名', trigger: 'blur' }],
        username: [
          { required: true, message: '请填用户名', trigger: 'blur' },
          { required: true, trigger: 'blur', validator: validatePhone }
        ],
        roleId: [
          { required: true, message: '请选择角色', trigger: 'change' }
        ],
        orgId: [
          { required: true, message: '请选择单位', trigger: 'change' }
        ],
      }
    }
  },
  mounted() {

  },
  created() {
    this.init()
    this.selfGetOrganizationList()
    this.getRoleList()
    this.getList()
  },
  methods: {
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
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    },
    // 绑定角色
    getRoleList() {
      getListByType({ type: '-1' }).then(res => {
        if (res.success) {
          this.roleList = res.data
        }
      })
    },
    // 查询列表信息
    getList() {
      this.listLoading = true
      getUserPageList(this.listQuery).then(response => {
        this.listLoading = false
        if (
          response.code === 20000 &&
          response.data &&
          response.data.total > 0
        ) {
          this.list = response.data.records
          this.total = response.data.total
        } else {
          this.list = []
          this.total = 0
        }
      })
    },
    orleSelect(e) {
      this.roleTypeName = ''
      for (var i = 0; i < this.roleList.length; i++) {
        if (this.roleList[i].id === e) {
          this.roleTypeName = this.roleList[i].name
          break
        }
      }
    },
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        name: '',
        username: '', // 用户名
        password: '', // 密码
        departmentId: '', // 所属机构
        userType: '', // 用户类型
        phone: '', // 联系电话
        certificates: '', // 身份证号
        enabled: 0, // 是否禁用
        communityId: '', // 小区id
        status: 0, // 用户状态
        dataElement: '', // 数据元内部标识符
        determiners: '', // 限定词内部标识符
        dataItem: '', // 数据项标识符
        state: 1, // 信息状态
        token: '',
        userNumber: '', // 员工编号
        gender: 1, // 性别
        age: 0, // 年龄
        serviceType: '', // 服务类型
        address: '', // 居住地址
        communityName: ''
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
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          this.temp.username = this.temp.username.trim()
          addUser(this.temp).then(response => {
            this.FormLoading = false
            if (response.code === 20000) {
              this.dialogFormVisible = false
              this.getList()
              this.$notify({
                title: '提示',
                message: '添加成功',
                type: 'success',
                duration: 2000
              })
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
    // 打开修改对话框
    handleUpdate(row, id) {
      // 修改前页面初始化
      if (id == 1) this.dialogStatus = 'view'; else this.dialogStatus = 'update'
      this.dialogFormVisible = true
      this.resetTemp()

      const str = JSON.stringify(row)
      const data = JSON.parse(str)

      if (data.departmentJson) {
        this.departmentcodeTemp = JSON.parse(data.departmentJson)
      }

      this.orleSelect(row.roleId)
      this.temp = data
      // 清空验证
      this.$nextTick(() => {
        this.$refs['dataForm'].clearValidate()
      })
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          //   console.log('提交编辑：' + JSON.stringify(this.temp))
          this.temp.username = this.temp.username.trim()
          editUser(this.temp).then(res => {
            // console.log('提交编辑：' + JSON.stringify(res))
            this.FormLoading = false
            if (res.code === 20000) {
              this.dialogFormVisible = false
              this.getList()
              this.$notify({
                title: '提示',
                message: '添加成功',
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
        }
      })
    },
    // 根据本行ID删除数据
    handleDelete(row) {
      var _this = this
      if (row.username === '超级管理员') {
        this.$notify({
          title: '提示',
          message: '超级管理员不允许删除',
          type: 'error',
          duration: 2000
        })
        return
      } else if (row.id == this.id) {
        this.$notify({
          title: '提示',
          message: '用户不能删除自己',
          type: 'error',
          duration: 2000
        })
        return
      }
      this.$confirm('您确认要删除用户 ' + row.username + ' ?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          this.listLoading = true
          const tempData = Object.assign({}, row) // copy obj
          deleteUser(tempData.id).then(response => {
            if (response.code === 20000) {
              this.$notify({
                title: '提示',
                message: '删除成功',
                type: 'success',
                duration: 2000
              })
              _this.getList()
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
    // 打开查看详情对话框
    handleCheck(row) {
      const tempData = Object.assign({}, row) // copy obj
      this.templook = tempData
      // 打开查看对话框
      this.dialogFormShowVisible = true
    },
    // 重置密码
    HandleResetPass(row) {
      var _this = this
      this.$confirm(
        '您确认要用户 ' + row.username + '的密码为【1q2w3e4r】?',
        '确认重置',
        { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }
      )
        .then(() => {
          this.listLoading = true
          resetUserPass({ ids: row.id }).then(res => {
            this.listLoading = false
            // console.log('重置返回：' + JSON.stringify(res))
            if (res.success) {
              _this.getList()
              this.$notify({
                title: '提示',
                message: '密码重置成功',
                type: 'success',
                duration: 2000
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
.chulibox {
  margin: 20px 0;
  border-bottom: 1px solid #eee;
  padding: 10px;
}
.chuli {
  font-size: 18px;
  text-align: center;
}
.dialog-footerb {
  margin: 20px 0;
}
</style>

