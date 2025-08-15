<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-input v-model="listQuery.arTitle" clearable style="width: 200px;" class="filter-item" placeholder="关键字"></el-input>
      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <!-- <el-button type="info" @click="clearTable"  class="btnmg">清空</el-button> -->
      <el-button class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="arTitle" align="center" label="标题"></el-table-column>
      <el-table-column prop="isRecom" align="center" label="推荐" :formatter="formattype"></el-table-column>
      <el-table-column prop="state" align="center" label="状态" :formatter="formatstate"></el-table-column>
      <el-table-column prop="createTime" align="center" label="时间"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleUpdate(row,1)">查看</el-button>
          <el-button size="mini" type="success" @click="handleUpdate(row,2)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(row)">删除</el-button>

        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="750px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" :rules="rules" class="data-formline" :disabled="dialogStatus=='view'">
        <el-form-item prop="arTitle">
          <span slot="label">标题：</span>
          <el-input v-model="temp.arTitle" placeholder="标题" maxlength="125" class="addinputwidth" clearable style=" width:500px" />
        </el-form-item>
        <el-form-item prop="arCenten">
          <span slot="label">内容：</span>
          <Tinymce v-model="temp.arCenten" bucket="map" :height="230" :width="500" />
        </el-form-item>
        <el-form-item prop="state">
          <span slot="label">状态：</span>
          <el-select v-model="temp.state" placeholder="请选择状态" clearable style=" width:500px">
            <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item prop="isRecom">
          <span slot="label">推荐：</span>
          <el-select v-model="temp.isRecom" placeholder="请选择是否推荐" style=" width:500px">
            <el-option v-for="item in guarantype" :key="item.value" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </el-form-item>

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
  addArticle,
  getArticle,
  editArticle,
  delArticle
} from '@/api/shiyan/alticle'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
// import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import Tinymce from '@/components/Tinymce'
export default {
  name: 'Wenzhangguanli',
  components: { Pagination, Tinymce },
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
      list: [
        {
          xm: '杨光霞',
          lxdh: '19832698522',
          dz: '园林四期',
          szsq: '园林社区',
          cjr: '',
          cjsj: '2019-11-19 14:58:42',
          glxm: '杨光霞',
          glhm: '19832698522'
        }
      ],
      total: 1,
      FormLoading: false,
      listLoading: false,
      listQuery: {
        pageNumber: 1,
        pageSize: 20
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
      selectDate: undefined,
      temp: {
        arTitle: '',
        arCenten: ''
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
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
      },
      // ------------------------------------
      // FangWuLeiBie: [], //
      // 时间
      pickerOptionsStart: {
        disabledDate(time) {
          return (
            time.getTime() > new Date(new Date().toLocaleDateString()).getTime()
          )
        }
      },
      guarantype: [
        {
          value: 1,
          label: '推荐'
        },
        {
          value: 0,
          label: '非推荐'
        }
      ]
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
      //  findButtonByUserId(this.$route.path).then(response => {
      // if (
      //   response.code === 20000 &&
      //   response.data &&
      //   response.data.length > 0
      // ) {
      //   this.menuState = ConvertMenuState(response.data) // 处理各按钮显示状态
      // }
      //  })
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

    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.temp = {
        arTitle: '',
        arCenten: '',
        state: '',
        isRecom: ''
      }
    },
    // 打开添加对话框
    handleCreate() {
      this.resetTemp()
      console.log('打开添加：' + JSON.stringify(this.temp))
      this.dialogStatus = 'create'
      this.dialogFormVisible = true
      // 清空验证
      this.$nextTick(() => {
        this.$refs['dataForm'].resetFields()
      })
    },
    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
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
          // console.log('123123' + JSON.stringify(this.temp))
          addArticle(this.temp).then(response => {
            console.log('数据聚聚聚' + response)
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
      if (id == 1) this.dialogStatus = 'view'
      else this.dialogStatus = 'update'

      this.dialogFormVisible = true

      this.FormLoading = false
      const tempData = Object.assign({}, row)
      this.temp = tempData
    },
    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))
          delete this.temp.fileList
          editArticle(this.temp).then(response => {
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
    // // 打开查看对话框
    handleCheck(row) {
      // this.dialogFormShowVisible = true
      // const tempData = Object.assign({}, row) // copy obj
      // getArticle(tempData.id).then(response => {
      //   if (response.code === 20000) {
      //     // 1. 回显查看对话框
      //     this.templook = response.data
      //     this.templook.categoryName = tempData.categoryName
      //     this.templook.isTopName = tempData.isTopName
      //     this.templook.xqxxbzName = tempData.xqxxbzName
      //     // 2. 打开查看对话框
      //     this.dialogFormShowVisible = true
      //   }
      // })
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
          delArticle(tempData.id).then(response => {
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
    // 是否 改成需要的数据
    formattype(row, column, cellValue, index) {
      var guarantype = ''
      switch (row.isRecom) {
        case 1:
          guarantype = '推荐'
          break
        case 0:
          guarantype = '非推荐'
          break
      }
      return guarantype
    },
    handleDelete(row) {
      var _this = this

      this.$confirm('您确认要删除科普文章 【' + row.arTitle + '】 ?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
        .then(() => {
          this.listLoading = true
          const tempData = Object.assign({}, row) // copy obj
          delArticle(tempData.id).then(response => {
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
    }
  }
}
</script>
<style scoped>
</style>
