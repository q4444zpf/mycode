<template>
  <!-- -->
  <div class="app-container">
         <!-- 查询条件 -->
    <div class="filter-container">
     <el-row>
      <el-col :span="4">
      <el-input v-model="listQuery.name" clearable  class="filter-item" placeholder="关键字"></el-input>
      </el-col>
          <el-col :span="3">
              <el-select v-model="listQuery.orgYuanId" placeholder="请选择院" clearable class="filter-item" @change="getXi(listQuery.orgYuanId)">
                <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
              </el-col>
            <el-col :span="3">
             <el-select v-model="listQuery.orgXiId" placeholder="请选择系" clearable class="filter-item" @change="getZhuanYe(listQuery.orgXiId)">
                <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
          <el-col :span="3">
            <el-select v-model="listQuery.orgId" placeholder="请选择专业" clearable class="filter-item"  @change="getKeCheng(listQuery)">
                <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
              </el-select>
            </el-col>
            <el-col :span="3">
             <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id"  />
              </el-select>
            </el-col>
             <el-col :span="3">
            <el-select v-model="listQuery.termId" placeholder="请选择学期" clearable class="filter-item" @change="getKeCheng(listQuery)">
                <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id"  />
              </el-select>
            </el-col>
              <el-col :span="3">
               <el-select v-model="listQuery.currId" placeholder="请选择课程" clearable class="filter-item" @change="getJiaoCai(listQuery)">
              <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
            </el-select>
            </el-col>
    </el-row>
    <el-row>
              <el-col :span="3">
            <el-select v-model="listQuery.tmId" placeholder="请选择教材" clearable class="filter-item" @change="getZhang(listQuery)">
                <el-option v-for="item in tmIdName" :key="item.id" :label="item.tmName" :value="item.id" />
              </el-select>
            </el-col>
              <el-col :span="3">
            <el-select v-model="listQuery.chapterPid" placeholder="请选择章" clearable class="filter-item" @change="getJie(listQuery)">
                <el-option v-for="item in cIdName" :key="item.id" :label="item.chapterName" :value="item.id" />
              </el-select>
            </el-col>
              <el-col :span="3">
            <el-select v-model="listQuery.cid" placeholder="请选择节" clearable class="filter-item" @change="getzhiShiDian(listQuery)" >
                <el-option v-for="item in cpIdName" :key="item.id" :label="item.chapterName" :value="item.id" />
              </el-select>
             </el-col>
               <el-col :span="3">
            <el-select v-model="listQuery.pointId" placeholder="请选择知识点" clearable class="filter-item">
                <el-option v-for="item in kpIdName" :key="item.id" :label="item.koName" :value="item.id" />
              </el-select>
             </el-col>
              <el-col :span="3">
            <el-select v-model="listQuery.state" placeholder="请选择状态" clearable class="filter-item" >
                <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-col>
            <el-col  :span="6">
    <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
    <el-button  class="btnmg" type="success" icon="el-icon-edit" @click="handleCreate">创建</el-button>
            </el-col>
    </el-row>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="subjectId"  align="center" label="题目"></el-table-column>
      <el-table-column prop="stuId"  align="center" label="学员" ></el-table-column>
      <el-table-column prop="answer" align="center" label="答案" ></el-table-column>
      <el-table-column prop="isYes" align="center" label="是否正确"></el-table-column>
     <el-table-column prop="orgName" align="center" label="专业" :formatter="formatterOrg"></el-table-column>
    <el-table-column prop="termname" align="center"  label="学期" ></el-table-column>
     <el-table-column prop="className" align="center" label="年级" ></el-table-column>
    <el-table-column prop="currName" align="center" label="课程"></el-table-column>
    <el-table-column prop="tmName" align="center" label="教材"></el-table-column>
    <el-table-column prop="cid" align="center" label="章节" :formatter="formatterc"></el-table-column>
     <el-table-column prop="kpName" align="center" label="知识点名称"></el-table-column>
      <el-table-column label="操作" align="center" width="250px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleCheck(row)">查看</el-button>
          <!-- <el-button size="mini" type="success" @click="handleUpdate(row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(row)">删除</el-button> -->
        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />
    <!-- 添加和修改 -->
    <!-- <el-dialog  :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="900px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="150px" :rules="rules" class="data-formline">
        <el-row>
          <el-col :span="13">
            <el-form-item  prop="subjectId">
              <span slot="label">题目：</span>
              <el-select v-model="temp.subjectId" placeholder="请选择题目" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item  prop="stuId">
              <span slot="label">学员：</span>
              <el-select v-model="temp.stuId" placeholder="请选择学员" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item  prop="answer">
              <span slot="label">答案：</span>
              <el-upload
                class="upload-demo"
                action="https://jsonplaceholder.typicode.com/posts/"
                :on-preview="handlePreview"
                :on-remove="handleRemove"
                :before-remove="beforeRemove"
                multiple
                :limit="3"
                :on-exceed="handleExceed"
                :file-list="fileList">
                <el-button size="small" type="primary">点击上传</el-button>
              </el-upload>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item  prop="isYes">
              <span slot="label">是否正确：</span>
              <el-select v-model="temp.isYes" placeholder="请选择学期" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item  prop="termId">
              <span slot="label">学期：</span>
              <el-select v-model="temp.termId" placeholder="请选择学期" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item  prop="stuYear">
              <span slot="label">学年：</span>
              <el-select v-model="temp.stuYear" placeholder="请选择学年" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item  prop="classId">
              <span slot="label">年级：</span>
              <el-select v-model="temp.classId" placeholder="请选择年级" clearable class="filter-item" style="width: 220px">
                <el-option v-for="item in FangWuLeiBie" :key="item.value" :label="item.title" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item  prop="remark">
              <span slot="label">备注：</span>
              <el-input v-model="temp.remark" placeholder="备注" maxlength="125" class="addinputwidth" clearable />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer" v-loading="FormLoading">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" @click="dialogStatus==='create'?createData():updateData()">确定</el-button>
      </div>
    </el-dialog> -->
    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="500px">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="150px">
        <el-row>
          <el-col :span="13">
            <el-form-item prop="subjectId">
              <span slot="label">题目：</span>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="stuId">
              <span slot="label">学员：</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="answer">
              <span slot="label">答案：</span>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="isYes">
              <span slot="label">是否正确：</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="termId">
              <span slot="label">学期：</span>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="stuYear">
              <span slot="label">学年：</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="13">
            <el-form-item prop="classId">
              <span slot="label">年纪：</span>
            </el-form-item>
          </el-col>
          <el-col :span="13">
            <el-form-item prop="remark">
              <span slot="label">备注：</span>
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
import { mapGetters } from 'vuex'
// import {
//   getList,
//   addArticle,
//   getArticle,
//   editArticle,
//   delArticle
// } from '@/api/yanglao/article'
// import { fileUrl } from '@/api/sys/index'
// import { getDictDataByType } from '@/api/yanglao/dict'
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
// import { findButtonByUserId } from '@/api/sys/permission'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Xitilianxi',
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
      // 查询 -----------
      tableKey: 0,
      // list: null,
      list: [{
        xm: '杨光霞',
        lxdh: '19832698522', dz: '园林四期',
        szsq: '园林社区', cjr: '',
        cjsj: '2019-11-19 14:58:42', glxm: '杨光霞',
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
      selectDate: undefined,
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建'
      },

      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        // title: [{ required: true, message: '请填写标题', trigger: 'change' }],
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
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
  },
  methods: {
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
      // this.listLoading = true
      // 查询前时间条件
      // if (this.selectDate !== undefined && this.selectDate !== null) {
      //   this.listQuery.startDate = this.selectDate[0]
      //   this.listQuery.endDate = this.selectDate[1]
      // }

      // getList(this.listQuery).then(response => {
      //   this.listLoading = false
      //   if (response.code === 20000) {
      //     this.list = response.data.records
      //     this.total = response.data.total
      //   } else {
      //     this.list = []
      //     this.total = 0
      //   }
      // })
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
        title: '',
        subTitle: '',
        shequ: '1',
        content: '',
        author: ''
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
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          if (this.temp.content.indexOf('data:image') !== -1) {
            this.$notify({
              title: '提示',
              message:
                '您填写的内容中，有图片还未上传，请右击未上传的图片，选择并上传成功后，在进行提交！',
              type: 'error',
              duration: 2000
            })
            return
          }
          this.FormLoading = true
          addArticle(this.temp).then(response => {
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
    handleUpdate(row) {
      this.dialogStatus = 'update'
      this.dialogFormVisible = true
      // this.resetTemp()
      // const tempData = Object.assign({}, row) // copy obj
      // this.FormLoading = true

      // getArticle(tempData.id).then(response => {
      //   // console.log('修改打开:' + JSON.stringify(response.data))
      //   this.FormLoading = false
      //   if (response.code === 20000) {
      //     this.temp = response.data
      //     // 视频文件
      //     // if (response.data.fileList != undefined) {
      //     //   this.temp.FileLoadList = JSON.stringify(response.data.fileList)
      //     // }
      //     this.dialogStatus = 'update'
      //     this.dialogFormVisible = true
      //     this.$nextTick(() => {
      //       this.$refs['dataForm'].clearValidate()
      //     })
      //   } else {
      //     this.$notify({
      //       title: '失败',
      //       message: '修改失败',
      //       type: 'error'
      //     })
      //   }
      // })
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
    // 打开查看对话框
    handleCheck(row) {
      this.dialogFormShowVisible = true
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
    }

  }
}
</script>
<style scoped>

</style>
