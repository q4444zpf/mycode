<template>
  <div class="app-container">
    <div class="filter-container">
      <el-input v-model="listQuery.seachcode" clearable style="width: 200px" class="filter-item" placeholder="关键字">
      </el-input>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="orgName" align="center" label="单位名称"></el-table-column>
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{ row }">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total > 0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getOrganizationList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="600px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="150px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col>
            <el-form-item prop="orgName">
              <span slot="label">单位名称：</span>
              <el-input v-model="temp.orgName" placeholder="单位名称" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col>
            <el-form-item prop="classId">
              <span slot="label">状态：</span>
              <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 200px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col>
            <el-form-item prop="orgDes">
              <span slot="label">单位说明：</span>
              <el-input v-model="temp.orgDes" type="textarea" rows="5" placeholder="单位说明" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false" v-if="dialogStatus!='view'">取消</el-button>
        <el-button type="primary" @click="dialogStatus === 'create' ? createData() : updateData()" v-if="dialogStatus!='view'">确定</el-button>
        <el-button @click="dialogFormVisible = false" v-if="dialogStatus=='view'">关闭</el-button>
      </div>
    </el-dialog>
    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="600px">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="150px">
        <el-row>
          <el-col :span="13">
            <el-form-item prop="orgName">
              <span slot="label">单位名称：</span>
              {{ templook.orgName }}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="orgDes">
              <span slot="label">单位说明：</span>
              {{ templook.orgDes }}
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
import {
  mapGetters
} from 'vuex'
import {
  getOrganizationList,
  addOrganization,
  getOrganizationById,
  editOrganization,
  delOrganization,
} from '@/api/shiyan/organization'
import {
  getFileType,
  parseDate,
  parseTime,
  ConvertMenuState
} from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Jigouguanli',
  components: {
    Pagination
  },
  data() {
    return {
      // --按钮菜单-------
      menuState: {
        add: false, // 添加
        edit: false, // 编辑
      },
      tableKey: 0,
      list: [],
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
        create: '创建',
        view: '查看'
      },
      states: [{
        value: 1,
        label: '开启'
      },
      {
        value: 0,
        label: '禁用'
      }
      ],
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        orgName: [{ required: true, message: '请填写单位名称', trigger: 'change' }]
      },
      FangWuLeiBie: [], //
      // 时间
      pickerOptionsStart: {
        disabledDate(time) {
          return (
            time.getTime() > new Date(new Date().toLocaleDateString()).getTime()
          )
        }
      },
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
    // 初始化变量
    this.init()
    // 加载列表
    this.selfGetList()
  },
  methods: {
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
    },
    // 序号
    indexMethod(index) {
      var pagestart = (this.listQuery.pageNumber - 1) * this.listQuery.pageSize
      var pageindex = index + 1 + pagestart
      return pageindex
    },
    // 查询列表信息
    selfGetList() {
      this.listLoading = true
      getOrganizationList(this.listQuery).then((response) => {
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
        orgType: 1,
        state: 1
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
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.FormLoading = true
          addOrganization(this.temp).then((response) => {
            this.FormLoading = false
            if (response.code === 20000) {
              this.dialogFormVisible = false
              this.$notify({
                title: '提示',
                message: '添加成功',
                type: 'success',
                duration: 2000
              })
              this.selfGetList()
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
      if (id == 1) {
        this.dialogStatus = 'view'
      } else {
        this.dialogStatus = 'update'
      }
      this.dialogFormVisible = true
      this.temp = row
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.FormLoading = true
          delete this.temp.fileList
          editOrganization(this.temp).then((response) => {
            this.FormLoading = false
            if (response.code === 20000) {
              this.selfGetList()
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
      getOrganizationById(tempData.id).then((response) => {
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
          delOrganization(tempData.id).then((response) => {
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
    formatter(row, column, cellValue, index) {
      var guarantype = ''
      switch (row.orgType) {
        case 1:
          guarantype = '院'
          break
        case 2:
          guarantype = '系'
          break
        case 3:
          guarantype = '专业'
          break
      }
      return guarantype
    },
  }
}
</script>
<style scoped>
</style>
