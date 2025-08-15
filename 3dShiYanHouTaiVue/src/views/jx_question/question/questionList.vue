<template>
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-row>
        <!-- <el-col :span="4">
          <el-input v-model="listQuery.name" clearable class="filter-item" placeholder="关键字"></el-input>
        </el-col>
        <el-col :span="3" v-show="isorgYuanId">
          <el-select v-model="listQuery.orgYuanId" placeholder="请选择院" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)">
            <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
          </el-select>
        </el-col>
        <el-co -->
        <el-col :span="6">
          <!-- <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button> -->
          <!-- <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button> -->
          <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-upload" @click="handleUpload">上传题目</el-button>
          <el-button type="danger" @click="handleRemove" icon="el-icon-delete" class="btnmg">删除</el-button>
        </el-col>
      </el-row>
    </div>

    <!-- 导入 -->
    <el-dialog title="导入" :visible.sync="importFormVisible" width="50%">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="110px">
        <el-row>
          <el-col :span="24">
            <el-form-item>
              <span slot="label">选择文件：</span>
              <button type="button" @click="downLoad" class="el-button el-button--text el-button--mini el-icon-download">下载模板</button>
              <FileImport :upload-file="ImportExcel" @Success="fileSuccess" :accept="accept" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>

    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" @selection-change="handleSelectionChange">
      <el-table-column type="selection" align="center" label="序号" width="55"></el-table-column>
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="subType" align="center" label="题型" :formatter="formatterSubType"></el-table-column>
      <el-table-column prop="subjectContent" align="center" label="题干"></el-table-column>
      <el-table-column prop="createTime" align="center" label="创建时间"></el-table-column>
      <el-table-column prop="state" align="center" label="是否对学员开放" :formatter="formatterState"></el-table-column>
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
          <el-form-item prop="subjectName">
            <span slot="label">题干：</span>
            <el-col :span="16">
              <el-input v-model="temp.subjectContent" placeholder="题目内容" class="addinputwidth" style="width: 450px" clearable />
            </el-col>
          </el-form-item>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="subjectContent">
              <span slot="label">题型：</span>
              <el-select v-model="temp.subType" placeholder="请选择题目类型" clearable class="filter-item" style="width: 450px">
                <el-option v-for="item in subjectType" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="state">
              <span slot="label">是否开放：</span>
              <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 450px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <table cellpadding="0" cellspacing="0" width="100%" class="table-diy table-print" style="text-align: center;    border: 5px" v-show="temp.subType!='3'">
          <tbody>
            <tr class="thead" style="height:50px">
              <td style="width:150px">选项编号</td>
              <td style="width:350px">选项内容</td>
              <td style="width:100px">操作</td>
            </tr>
            <tr v-for="item in soptions" :key="item.uuid">
              <td>
                <el-input v-model="item.optionNo" style="width: 150px"></el-input>
              </td>
              <td>
                <el-input v-model="item.optionItem" style="width: 350px"></el-input>
              </td>
              <td style="width: 100px">
                <el-button icon="el-icon-minus" style="padding:6px" size="mini" circle @click.prevent="removeDomain(item,1)"></el-button>
              </td>
            </tr>
            <tr>
              <td colspan="2"></td>
              <td>
                <el-button icon="el-icon-plus" style="padding:6px" size="mini" circle @click="addDomain(1)"></el-button>
              </td>
            </tr>
          </tbody>
        </table>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="answer">
              <span slot="label">答案：</span>
              <el-input v-model="temp.answer" placeholder="答案" maxlength="125" class="addinputwidth" clearable style="width: 500px" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="analysis">
              <span slot="label">解析：</span>
              <el-input v-model="temp.analysis" placeholder="解析" type="textarea" :rows="4" maxlength="125" class="addinputwidth" clearable style="width: 500px" />
            </el-form-item>
          </el-col>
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
  addSubject,
  getSubject,
  editSubject,
  delSubject,
  ImportExcel,
  removeMore
} from '@/api/shiyan/subject'
import FileImport from '@/components/Upload/FileImport'
import { ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Xitiguanli',
  components: { Pagination, FileImport },
  data() {
    return {
      accept: 'xlsx,xls',
      importFormVisible: false, // 导入对话框
      soptions: [],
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
      ImportExcel: ImportExcel,
      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20,
        state: 1,
      },
      temp: {
        subType: '1'
      }, // 添加和修改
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
        subjectContent: [{ required: true, message: '请选择类型', trigger: 'change' }],
        state: [{ required: true, message: '请选择状态', trigger: 'change' }],
        answer: [{ required: true, message: '请填写答案', trigger: 'change' }],
        analysis: [{ required: true, message: '请填写解析', trigger: 'change' }],
      },
      states: [
        {
          value: 1,
          label: '是'
        },
        {
          value: 0,
          label: '否'
        }
      ],
      multipleSelection: [],
      subjectType: [{
        value: 1,
        label: '单选'
      }, {
        value: 2,
        label: '多选'
      }, {
        value: 3,
        label: '填空'
      }]
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
  },
  methods: {
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
    addDomain() {
      this.soptions.push({
        optionNo: '',
        optionItem: ''
      })
    },
    removeDomain(item) {
      var index = this.soptions.indexOf(item)
      if (index !== -1) {
        this.soptions.splice(index, 1)
      }
    },
    formatterSubType(row) {
      // 类型1:单选 2：多选 3：填空 4：解答
      if (row.subType == 1) {
        return '单选题'
      } else if (row.subType == 2) {
        return '多选题'
      } else if (row.subType == 3) {
        return '填空题'
      } else if (row.subType == 4) {
        return '解答题'
      }
    },
    formatterState(row) {
      // 0否1是
      if (row.state == 1) {
        return '是'
      } else if (row.state == 0) {
        return '否'
      }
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
      this.soptions = []
      this.resetTemp()
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
    },
    handleUpload() {
      this.importFormVisible = true
    },
    // 文件导入成功后执行
    fileSuccess(e) {
      // console.log('导入结果' + JSON.stringify(e))
    },
    downLoad() {
      window.open('/home/question.xlsx')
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
            removeMore({ ids: ids }).then(res => {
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
    // 提交添加数据
    createData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.temp.option = this.soptions
          this.FormLoading = true
          addSubject(this.temp).then(response => {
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
      this.soptions = []
      getSubject(row.id).then((response) => {
        if (response.code === 20000) {
          if (id == 1) this.dialogStatus = 'view'; else this.dialogStatus = 'update'
          this.dialogFormVisible = true
          if (response.data.option != null) { this.soptions = response.data.option }
        }
      })
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.temp.option = this.soptions
          this.FormLoading = true
          delete this.temp.fileList
          editSubject(this.temp).then(response => {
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
      getSubject(tempData.id).then(response => {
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
          delSubject(tempData.id).then(response => {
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
  }
}
</script>
<style scoped>
.app-container {
  margin-top: 20px;
}
.el-table thead th {
  background-color: #f8f8f8;
}
.el-table tr:hover {
  background: #f6faff;
}
.el-table th {
  font-size: 14px;
}
.el-table__row {
  display: inline-table;
  height: 30px;
}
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
