<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-input v-model="listQuery.termname" clearable style="width: 200px;" class="filter-item" placeholder="关键字"></el-input>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <!-- <el-button type="info" @click="clearTable"  class="btnmg">清空</el-button> -->
      <el-button v-if="menuState.add" class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="termname" align="center" label="学期名称"></el-table-column>
      <el-table-column prop="selectTime" align="center" label="选课时间" :formatter="formselectTime"></el-table-column>
      <el-table-column prop="classTime" align="center" label="上课时间" :formatter="formclassTime"></el-table-column>
      <el-table-column prop="termTime" align="center" label="学期时间" :formatter="formtermTime"></el-table-column>
       <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <!-- <el-table-column prop="termRemark" align="center" label="学期说明"></el-table-column> -->
       <el-table-column prop="createTime" align="center" label="创建时间"></el-table-column>
      <!-- <el-table-column prop="remark" align="center" label="备注"></el-table-column> -->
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
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="600px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="150px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-row>
          <el-col>
            <el-form-item prop="termname">
              <span slot="label">学期名称：</span>
              <el-input v-model="temp.termname" placeholder="学期名称" maxlength="125" class="addinputwidth" clearable  style="width:300px" :disabled="dialogStatus=='view'"/>
            </el-form-item>
          </el-col>
          <el-col >
            <el-form-item prop="selectTime">
              <span slot="label">选课时间：</span>
              <el-date-picker v-model="temp.selectTime" type="date" placeholder="选课时间" format="MM-dd" style="width:300px" value-format="yyyy-MM-dd HH:mm:ss" :disabled="dialogStatus=='view'"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col >
            <el-form-item prop="classTime">
              <span slot="label">上课时间：</span>
              <el-date-picker v-model="temp.classTime" type="date" placeholder="上课时间" format="MM-dd" style="width:300px" value-format="yyyy-MM-dd HH:mm:ss" :disabled="dialogStatus=='view'"></el-date-picker>
            </el-form-item>
          </el-col>
          <el-col>
            <el-form-item prop="termTime">
              <span slot="label">学期时间：</span>
              <el-date-picker v-model="temp.termTime" type="date" placeholder="学期时间" format="MM-dd" style="width:300px" value-format="yyyy-MM-dd HH:mm:ss" :disabled="dialogStatus=='view'"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
       <el-row>
          <el-col >
            <el-form-item prop="state">
              <span slot="label">状态：</span>
              <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 200px">
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
       </el-row>

        <el-row>
          <el-col >
            <el-form-item prop="termRemark">
              <span slot="label">学期说明：</span>
              <el-input v-model="temp.termRemark" type="textarea" :rows="5" placeholder="学期说明" maxlength="125" class="addinputwidth" clearable style="width:300px" :disabled="dialogStatus=='view'"/>
            </el-form-item>
          </el-col>
          <el-col >

          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
        <el-button @click="dialogFormVisible = false" v-show="dialogStatus!='view'">取消</el-button>
        <el-button type="primary" @click="dialogStatus==='create'?createData():updateData()" v-show="dialogStatus!='view'">确定</el-button>
        <el-button type="primary" @click="dialogFormVisible = false" v-show="dialogStatus=='view'" >关闭</el-button>

      </div>
    </el-dialog>

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import { getList, addTerm, getTerm, editTerm, delTerm } from '@/api/shiyan/term'
import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Xueqiguanli',
  components: { Pagination },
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
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [
        {
          state: 1
        }
      ],
      //
      value1: '',
      //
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

      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
        termname: [{ required: true, message: '请填写学期名称', trigger: 'change' }],
        selectTime: [{ required: true, message: '请选择选课时间', trigger: 'change' }],
        classTime: [{ required: true, message: '请选择上课时间', trigger: 'change' }],
        termTime: [{ required: true, message: '请选择学期时间', trigger: 'change' }],
      },
      // ------------------------------------
      FangWuLeiBie: [{ id: '', value: '' }], //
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
    ...mapGetters([
      'id',
      'roles',
      'rolesIds',
      'departmentId',
      'departmentCode',
      'token'
    ])
  },
  created() {
    console.log('token:' + this.token)
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
  },
  methods: {

    formselectTime(row, column, cellValue, index) {
      var date = new Date(row.selectTime)
      var month = (date.getMonth() + 1)
      if (month <= 10) { month = '0' + month }
      return month + '-' + date.getDate()
    },

    formclassTime(row, column, cellValue, index) {
      var date = new Date(row.classTime)
      var month = (date.getMonth() + 1)
      if (month <= 10) { month = '0' + month }
      return month + '-' + date.getDate()
    },
    formtermTime(row, column, cellValue, index) {
      var date = new Date(row.termTime)
      var month = (date.getMonth() + 1)
      if (month <= 10) { month = '0' + month }
      return month + '-' + date.getDate()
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
      this.listLoading = false
      // 查询前时间条件

      //   if (this.termname !== undefined && this.termname !== null) {
      //     this.listQuery.termname = this.termname
      //     //   this.listQuery.endDate = this.selectDate[1]
      //   }

      console.log('查询tername：' + this.listQuery.termname)
      getList(this.listQuery).then((response) => {
        console.log('查询数据' + JSON.stringify(response))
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
        state: 1
        // termname: '',
        // selectTime: '',
        // shequ: '1',
        // content: '',
        // author: '',
        // isYongYouSheBei: '0',
        // imageUrl: '',
        // FileLoadList: '',
        // videoUrl: ''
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
      // console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          //   if (this.temp.content.indexOf('data:image') !== -1) {
          //     this.$notify({
          //       title: '提示',
          //       message:
          //         '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
          //       type: 'error',
          //       duration: 2000,
          //     })
          //     return
          //   }

          this.FormLoading = true
          console.log(JSON.stringify(this.temp), '1123')

          addTerm(this.temp).then((response) => {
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
      this.dialogFormVisible = true
      this.resetTemp()
      const tempData = Object.assign({}, row) // copy obj
      this.FormLoading = true

      getTerm(tempData.id).then((response) => {
        console.log('修改打开:' + JSON.stringify(response.data))
        this.FormLoading = false
        if (response.code === 20000) {
          this.temp = response.data
          // 视频文件
          // if (response.data.fileList != undefined) {
          //   this.temp.FileLoadList = JSON.stringify(response.data.fileList)
          // }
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
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))
          // delete this.temp.fileList
          editTerm(this.temp).then((response) => {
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
      getTerm(tempData.id).then((response) => {
        console.log('打开查看对话框' + tempData.id)

        if (response.code === 20000) {
          // 1. 回显查看对话框
          console.log('返回数据' + JSON.stringify(response.data))
          this.templook = response.data
          this.templook.termname = tempData.termname
          this.templook.selectTime = tempData.selectTime
          this.templook.classTime = tempData.classTime
          this.templook.termTime = tempData.termTime
          this.templook.termRemark = tempData.termRemark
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
          console.log('测试删除ID' + JSON.stringify(tempData.id))
          delTerm(tempData.id).then((response) => {
            if (response.code === 20000) {
              console.log('123测试删除' + JSON.stringify(response))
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
