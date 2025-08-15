<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-input v-model="listQuery.seachcode" clearable style="width: 200px" class="filter-item" placeholder="关键字">
      </el-input>
      <el-select v-model="listQuery.orgType" clearable placeholder="请选择机构类型" filterable style="width: 300px">
        <el-option v-for="item in guorgtype" :key="item.value" :label="item.label" :value="item.value"></el-option>
      </el-select>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <!-- <el-button type="info" @click="clearTable"  class="btnmg">清空</el-button> -->
      <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="orgName" align="center" label="部门名称"></el-table-column>
      <el-table-column prop="orgType" align="center" label="机构类型" :formatter="formatter"></el-table-column>
      <el-table-column prop="orgpname" align="center" label="父机构"></el-table-column>
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{ row }">
          <el-button v-if="menuState.view" size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button  v-if="menuState.edit" size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination
v-show="total > 0"
:total="total"
:page.sync="listQuery.pageNumber"
:limit.sync="listQuery.pageSize"
      @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog
:title="textMap[dialogStatus]"
:visible.sync="dialogFormVisible"
width="600px"
      :close-on-click-modal="false">
      <el-form
ref="dataForm"
:model="temp"
v-loading="FormLoading"
label-position="right"
label-width="150px"
        :rules="rules"
class="data-formline"
:disabled="dialogStatus=='view'">
        <el-row>
          <el-col>
            <el-form-item prop="orgType">
              <span slot="label">机构类型：</span>
              <el-select
v-model="temp.orgType"
placeholder="请选择机构类型"
filterable
@change="typechange(temp.orgType)"
                style="width: 300px">
                <el-option v-for="item in guorgtype" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col>
            <el-form-item prop="orgPid" v-show="temp.orgType != 1">
              <span slot="label">父机构：</span>
              <el-select v-model="temp.orgPid" placeholder="请选择父机构">
                <el-option
v-for="item in orgPidtype"
:key="item.id"
filterable
:label="item.orgName"
:value="item.id"
                  style="width: 300px"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col>
            <el-form-item prop="orgName">
              <span slot="label">机构名称：</span>
              <el-input
v-model="temp.orgName"
placeholder="机构名称"
maxlength="125"
class="addinputwidth"
clearable
                style="width: 300px" />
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
              <span slot="label">机构说明：</span>
              <el-input
v-model="temp.orgDes"
type="textarea"
rows="5"
placeholder="机构说明"
maxlength="125"
                class="addinputwidth"
clearable
style="width: 300px" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
        <el-button @click="dialogFormVisible = false" v-if="dialogStatus!='view'">取消</el-button>
        <el-button
type="primary"
@click="dialogStatus === 'create' ? createData() : updateData()"
          v-if="dialogStatus!='view'">确定</el-button>
        <el-button @click="dialogFormVisible = false" v-if="dialogStatus=='view'">关闭</el-button>
      </div>
    </el-dialog>
    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="600px">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="150px">
        <el-row>
          <el-col :span="13">
            <el-form-item prop="orgName">
              <span slot="label">机构名称：</span>
              {{ templook.orgName }}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="orgDes">
              <span slot="label">机构说明：</span>
              {{ templook.orgDes }}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="orgType">
              <span slot="label">机构类型：</span>
              {{ templook.orgType }}
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="orgPid">
              <span slot="label">父机构：</span>
              {{ templook.orgPid }}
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
  getList,
  addOrganization,
  getOrganization,
  editOrganization,
  delOrganization,
  GetYuanById,
  Getxis
} from '@/api/shiyan/organization'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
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
  directives: {
    drag: {
      // 指令的定义
      bind: function(el) {
        const odiv = el // 获取当前元素
        el.onmousedown = (e) => {
          // 算出鼠标相对元素的位置
          const disX = e.clientX - odiv.offsetLeft
          const disY = e.clientY - odiv.offsetTop
          let left = ''
          let top = ''
          document.onmousemove = (e) => {
            // 用鼠标的位置减去鼠标相对元素的位置，得到元素的位置
            left = e.clientX - disX
            top = e.clientY - disY
            // 绑定元素位置到positionX和positionY上面
            // 移动当前元素
            odiv.style.left = left + 'px'
            odiv.style.top = top + 'px'
          }
          document.onmouseup = (e) => {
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
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
        orgType: [{ required: true, message: '请选择机构类型', trigger: 'change' }],
        orgName: [{ required: true, message: '请填写机构名称', trigger: 'change' }]
        // orgDes: [{ required: true, message: '请填写机构说明', trigger: 'change' }],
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
      guorgtype: [{
        value: 1,
        label: '集团'
      },
      {
        value: 2,
        label: '单位'
      },
      {
        value: 3,
        label: '部门'
      }
      ],
      orgPidtype: []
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
    this.getList()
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
      // 绑定文章类型
      // this.bindAcType()
    },
    // 院
    getYuan() {
      GetYuanById().then((response) => {
        console.log(response, '123213')
        if (response.code === 20000) {
          this.orgPidtype = response.data
        } else {
          this.orgPidtype = []
        }
      })
    },
    // 系
    getXI() {
      Getxis(0).then((response) => {
        console.log(response, '456456')
        if (response.code === 20000) {
          this.orgPidtype = response.data
        } else {
          this.orgPidtype = []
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

    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        orgType: 1,
        state: 1
        // title: '',
        // subTitle: '',
        // shequ: '1',
        // content: '',
        // author: ''
        // // isYongYouSheBei: '0',
        // // imageUrl: '',
        // // FileLoadList: '',
        // // videoUrl: ''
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
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          // if (this.temp.content.indexOf('data:image') !== -1) {
          //   this.$notify({
          //     title: '提示',
          //     message:
          //       '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
          //     type: 'error',
          //     duration: 2000
          //   })
          //   return
          // }
          this.FormLoading = true
          console.log('数据聚聚聚' + JSON.stringify(this.temp))
          addOrganization(this.temp).then((response) => {
            console.log('数据聚聚聚' + JSON.stringify(response))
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
      if (id == 1) {
        this.dialogStatus = 'view'
      } else {
        this.dialogStatus = 'update'
      }
      this.dialogFormVisible = true
      this.temp = row
      this.typechange(row.orgType)
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))
          delete this.temp.fileList
          editOrganization(this.temp).then((response) => {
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
      getOrganization(tempData.id).then((response) => {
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
          delOrganization(tempData.id).then((response) => {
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
    },
    formatter(row, column, cellValue, index) {
      var guarantype = ''
      switch (row.orgType) {
        case 1:
          guarantype = '集团'
          break
        case 2:
          guarantype = '单位'
          break
        case 3:
          guarantype = '部门'
          break
      }
      return guarantype
    },
    typechange(type) {
      if (type == 2) {
        this.getYuan()
      } else if (type == 3) {
        this.getXI()
      }
    }
  }
}
</script>
<style scoped>
</style>
