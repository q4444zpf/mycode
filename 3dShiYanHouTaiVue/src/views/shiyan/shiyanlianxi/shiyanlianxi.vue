<template>
  <!-- -->
  <div class="app-container">
    <!-- 查询条件 -->
    <div class="filter-container">
      <el-col :span="4">
        <el-input v-model="listQuery.name" clearable class="filter-item" placeholder="真实名"></el-input>
      </el-col>
      <!-- <el-col :span="3" v-show="isorgYuanId">
        <el-select
v-model="listQuery.orgYuanId"
placeholder="请选择院"
clearable
class="filter-item"
          @change="getXi(listQuery.orgYuanId)">
          <el-option v-for="item in orgYuanIdName" :key="item.id" :label="item.orgName" :value="item.id" />
        </el-select>
      </el-col>
      <el-col :span="3" v-show="isorgXiId">
        <el-select
v-model="listQuery.orgXiId"
placeholder="请选择系"
clearable
class="filter-item"
          @change="getZhuanYe(listQuery.orgXiId)">
          <el-option v-for="item in orgXiIdName" :key="item.id" :label="item.orgName" :value="item.id" />
        </el-select>
      </el-col>
      <el-col :span="3" v-show="isorgId">
        <el-select
v-model="listQuery.orgId"
placeholder="请选择专业"
clearable
class="filter-item"
          @change="getKeCheng(listQuery)">
          <el-option v-for="item in orgIdName" :key="item.id" :label="item.orgName" :value="item.id" />
        </el-select>
      </el-col> -->
      <!-- <el-col :span="3" v-show="isclassId">
        <el-select v-model="listQuery.classId" placeholder="请选年级" clearable class="filter-item" @change="getKeCheng(listQuery)">
          <el-option v-for="item in classIdName" :key="item.id" :label="item.className" :value="item.id" />
        </el-select>
      </el-col> -->
      <!-- <el-col :span="3" v-show="istermId">
        <el-select
v-model="listQuery.termId"
placeholder="请选择学期"
clearable
class="filter-item"
          @change="getKeCheng(listQuery)">
          <el-option v-for="item in termIdNme" :key="item.id" :label="item.termname" :value="item.id" />
        </el-select>
      </el-col>
      <el-col :span="3">
        <el-select
v-model="listQuery.currId"
placeholder="请选择课程"
clearable
class="filter-item"
          @change="getJiaoCai(listQuery)">
          <el-option v-for="item in currIdNmae" :key="item.id" :label="item.currName" :value="item.id" />
        </el-select>
      </el-col> -->

      <el-col :span="10">
        <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
        <!-- <el-button class="btnmg" type="success" icon="el-icon-edit" @click="exporBaoGao">导出报告</el-button> -->
        <el-button class="btnmg" type="success" icon="el-icon-edit" @click="exportExcel">导出Excel</el-button>
      </el-col>
    </div>
    <!-- 表 -->
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;" @selection-change="handleSelectionChange">
      <el-table-column type="selection" align="center" label="序号" width="55"></el-table-column>
      <el-table-column type="index" align="center" label="序号" width="80" :index="indexMethod"></el-table-column>
      <el-table-column prop="realname" align="center" label="用户名"></el-table-column>
      <el-table-column prop="title" align="center" label="实训"></el-table-column>
      <el-table-column prop="timeUsed" align="center" label="用时(秒)"></el-table-column>
       <el-table-column prop="score" align="center" label="评分"></el-table-column>

      <!-- <el-table-column prop="isTest" align="center" label="考核状态" :formatter="formatterstate"></el-table-column> -->
      <el-table-column prop="createTime" align="center" label="考核时间"></el-table-column>
      <el-table-column label="操作" align="center" width="150px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleCheck(row)">查看</el-button>
          <!-- <el-button size="mini" type="primary" @click="setTest(row)">批改</el-button> -->

        </template>
      </el-table-column>
    </el-table>
    <!-- 翻页 -->
    <pagination v-show="total > 0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />

    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormVisible" width="800px">
      <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" class="data-formline" >
        <el-row>
          <el-col :span="12">
            <el-form-item prop="subjectContent">
              <span slot="label">姓名</span>
              <el-input v-model="temp.realname" placeholder="姓名" class="addinputwidth" style="width: 250px" clearable disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="subjectContent">
              <span slot="label">考核时间</span>
              <el-input v-model="temp.startTime" placeholder="考核时间" class="addinputwidth" style="width: 250px" clearable  disabled/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="sno">
              <span slot="label">时长(秒)：</span>
              <el-input v-model="temp.timeUsed" placeholder="时长" class="addinputwidth" style="width: 250px" clearable disabled ></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="sno">
              <span slot="label">分数：</span>
              <el-input v-model="temp.score" placeholder="分数" class="addinputwidth" style="width: 250px" clearable disabled />
            </el-form-item>
          </el-col>
        </el-row>

        <table cellpadding="0" cellspacing="0" width="100%" class="table-diy table-print" style="text-align: center;    border: 5px" disabled>
          <tbody>
            <tr class="thead" style="height:50px">
              <td style="width:350px">名称</td>
              <td style="width:350px">步骤</td>
              <td style="width:350px">是否正确</td>
              <td style="width:350px">时间</td>
             </tr>
            <tr v-for="item in temp.experexercChildSteps" :key="item.id">
              <td>
                {{ temp.title }}
              </td>
              <td>
                {{ item.scoringModel }}
              </td>
              <td>
                <el-checkbox :checked="item.isRight">正确</el-checkbox>

              </td>
              <td>
                {{ item.createTime }}
              </td>

            </tr>
          </tbody>
        </table>
        <table cellpadding="0" cellspacing="0" width="100%" class="table-diy table-print" style="text-align: center;    border: 5px" disabled>
          <tbody>
            <tr class="thead" style="height:50px">
              <td style="width:350px">选择题目</td>
              <td style="width:350px">选项</td>
              <td style="width:350px">用户答案</td>
              <td style="width:350px">是否正确</td>
              <td style="width:350px">时间</td>
             </tr>
            <tr v-for="item in temp.experexercChildAnsws" :key="item.id">
              <td>
                {{ item.title }}
              </td>
              <td>
                {{ item.options }}
              </td>
              <td>
                {{ item.userAnswer}}
              </td>
              <td>
                <el-checkbox :checked="item.isRight">正确</el-checkbox>

              </td>
              <td>
                {{ item.createTime }}
              </td>

            </tr>
          </tbody>
        </table>
      </el-form>

      <div slot="footer" class="dialog-footer">
         <!-- <el-button type="primary" @click="setCorrect">批改</el-button> -->
        <el-button @click="dialogFormVisible = false">关闭</el-button>
      </div>
    </el-dialog>

  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  // 院系专业
  GetYuanById,
  Getxis,
  Getzhuanyes
} from '@/api/shiyan/organization'
import {
  // 课程
  getCurrforPro
} from '@/api/shiyan/procourses'
// 下拉教材
import { getTeachMatherials } from '@/api/shiyan/teachmaterial'
import {
  getChapters // 章节
} from '@/api/shiyan/chapter'
import {
  // 知识点
  getknowPoints
} from '@/api/shiyan/zhishidian'
import {
  // 年级
  getClasses
} from '@/api/shiyan/class'
import {
  // 学期
  getTerms
} from '@/api/shiyan/term'
import {
  // 学期
  getList,
  getexperexerc,
  setCorrect,
  getExerexercs,
  outInfoById
} from '@/api/shiyan/experexerc'
import { getuser } from '@/utils/auth'
import { export_json_to_excel } from '@/utils/Export2Excel'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import { getFileType, parseDate, parseTime, ConvertMenuState } from '@/utils'
import Checkbox from '../../my-components/tree-table/Checkbox/Checkbox.vue'
// import { findButtonByUserId } from '@/api/sys/permission'
export default {
  name: 'Shiyanlianxi',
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
      multipleSelection: [],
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
        pageSize: 20,
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        state: 1,
        currId: '',
        tmId: '',
        cid: '',
        chapterPid: '',
        kpId: ''
      },
      selectDate: undefined,
      temp: {
        thumbnail:''

      }, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建'
      },
      // 院
      orgYuanIdName: [],
      // 系
      orgXiIdName: [],
      // 专业
      orgIdName: [],
      // 课程
      currIdNmae: [],
      // 教材
      tmIdName: [],
      // 章
      cIdName: [],
      // 节
      cpIdName: [],
      // 知识点
      kpIdName: [],
      // 学期
      termIdNme: [],
      // 年级
      classIdName: [],
      // 开启与禁用
      isorgYuanId: true,
      isorgXiId: true,
      isorgId: true,
      istermId: true,
      isclassId: true,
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
      dialogFormVisible: false
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    var user = getuser()
    // if (user.orgYuanId) {
    //   this.listQuery.orgYuanId = user.orgYuanId
    //   this.isorgYuanId = false
    // }
    // if (user.orgXiId) {
    //   this.listQuery.orgXiId = user.orgXiId
    //   this.isorgXiId = false
    // }
    // if (user.orgId) {
    //   this.listQuery.orgId = user.orgId
    //   this.isorgId = false
    // }
    // if (user.termId) {
    //   this.listQuery.termId = user.termId
    //   this.istermId = false
    // }
    // if (user.classId) {
    //   this.listQuery.classId = user.classId
    //   this.isclassId = false
    // }
    // 初始化变量
    this.init()
    // 加载列表
    this.getList()
    // // 学期
    // this.getXueqi()
    // // 年级
    this.getNianJi()
    // // 院
    // this.getyuan()
    // if (this.listQuery.orgYuanId) {
    //   this.getXi(this.listQuery.orgYuanId)
    //   if (this.listQuery.orgId) {
    //     this.getZhuanYe(this.listQuery.orgXiId)
    //   }
    //   this.getKeCheng(this.listQuery)
    //   this.getJiaoCai(this.listQuery)
    //   this.getZhang(this.listQuery)
    //   this.getJie(this.listQuery)
    //   this.getzhiShiDian(this.listQuery)
    // }
  },
  methods: {
    exportWord() {
      if (this.multipleSelection.length > 0) {
        outInfoById(this.multipleSelection).then(res => {
          if (res.code === 20000 && res.data) {
            var url = process.env.VUE_APP_BASE_FILE + '/doc/' + res.data
            console.log(url)

            window.open(url)
          }
        })
      } else {
        this.$Message('请选择要导出的报吿')
      }
    },
    handleSelectionChange(val) {
      this.multipleSelection = val
    },
    formatterOrg(row, column, cellValue, index) {
      return row.orgYuanName + '/' + row.orgXiName + '/' + row.orgName
    },

    // formatterstate(row, column, cellValue, index) {
    //   var isTest = ''
    //   switch (row.isTest) {
    //     case 1:
    //       isTest = '考试'
    //       break
    //     case 0:
    //       isTest = '练习'
    //       break
    //   }
    //   return isTest
    // },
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
        orgId: '',
        orgXiId: '',
        orgYuanId: '',
        classId: '',
        termId: '',
        state: 1,
        currId: '',
        tmId: '',
        cid: '',
        chapterPid: '',
        kpId: ''
      }
    },
    // 查询院
    // getyuan() {
    //   GetYuanById().then((response) => {
    //     // console.log('11' +JSON.stringify(response))
    //     if (response.code === 20000) {
    //       this.orgYuanIdName = response.data
    //     } else {
    //       this.orgYuanIdName = []
    //     }
    //   })
    // },
    // // 查询系
    // getXi(id) {
    //   // console.log(id)
    //   // 获取接口
    //   if (id) {
    //     Getxis(id).then((response) => {
    //       // console.log('11' + JSON.stringify(response))
    //       if (response.code === 20000) {
    //         this.orgXiIdName = response.data
    //       } else {
    //         this.orgXiIdName = []
    //       }
    //     })
    //   } else {
    //     this.orgXiIdName = []
    //   }
    // },
    // // 专业
    // getZhuanYe(id) {
    //   if (id) {
    //     Getzhuanyes(id).then((response) => {
    //       if (response.code === 20000) {
    //         this.orgIdName = response.data
    //       } else {
    //         this.orgIdName = []
    //       }
    //     })
    //   } else {
    //     this.orgIdName = []
    //   }
    // },
    // // 查询下拉课程
    // getKeCheng(temp) {
    //   getCurrforPro(temp).then((response) => {
    //     if (response.code === 20000) {
    //       this.currIdNmae = response.data
    //     } else {
    //       this.currIdNmae = []
    //     }
    //   })
    // },
    // // 下拉教材
    // getJiaoCai(obj) {
    //   var tmp = {
    //     orgId: obj.orgId,
    //     orgYuanId: obj.orgYuanId,
    //     orgXiId: obj.orgXiId,
    //     classId: obj.classId,
    //     termId: obj.termId,
    //     currId: obj.currId
    //   }
    //   // console.log('123' + JSON.stringify(obj))
    //   getTeachMatherials(tmp).then((response) => {
    //     // console.log('123' + JSON.stringify(response))
    //     if (response.code === 20000) {
    //       this.tmIdName = response.data
    //     } else {
    //       this.tmIdName = []
    //     }
    //   })
    // },
    // // 章
    // getZhang(obj) {
    //   var tmp = {
    //     tmId: obj.tmId,
    //     chapterType: 1
    //   }
    //   getChapters(tmp).then((response) => {
    //     if (response.code === 20000) {
    //       this.cIdName = response.data
    //     } else {
    //       this.cIdName = []
    //     }
    //   })
    // },
    // // 节
    // getJie(obj) {
    //   var tmp = {
    //     tmId: obj.tmId,
    //     chapterType: 2,
    //     chapterPid: obj.chapterPid
    //   }
    //   console.log('123', JSON.stringify(tmp))
    //   getChapters(tmp).then((response) => {
    //     if (response.code === 20000) {
    //       this.cpIdName = response.data
    //       console.log(this.cpIdName)
    //     } else {
    //       this.cpIdName = []
    //     }
    //   })
    // },
    // // 知识点
    // getzhiShiDian(obj) {
    //   var tmp = {
    //     cid: obj.cid
    //   }
    //   getknowPoints(tmp).then((response) => {
    //     console.log('789' + JSON.stringify(response))
    //     if (response.code === 20000) {
    //       this.kpIdName = response.data
    //     } else {
    //       this.kpIdName = []
    //     }
    //   })
    // },
    setCorrect() {
      setCorrect(this.temp).then(response => {
        if (response.code === 20000) {
          this.dialogFormVisible = false
          this.getList()
        } else {
          this.$Message('批改失败')
        }
      })
    },

    // // 年级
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
    // // 学期
    // getXueqi() {
    //   getTerms().then((response) => {
    //     if (response.code === 20000) {
    //       this.termIdNme = response.data
    //     } else {
    //       this.termIdNme = []
    //     }
    //   })
    // },
    // 打开修改对话框
    handleCheck(row) {
      this.resetTemp()
      this.temp = row
      // this.getXi(row.orgYuanId)
      // this.getZhuanYe(row.orgXiId)
      // this.getKeCheng(row)
      // this.getJiaoCai(row)
      // this.getZhang(row)
      // this.getJie(row)
      // this.getzhiShiDian(row)

      getexperexerc(row.id).then(response => {
        if (response.code === 20000) {
          this.dialogFormVisible = true
          this.temp.experexercChildren = response.data.experexercChildren
        } else {
          this.termIdNme = []
        }
      })
    },
    exporBaoGao() {
      this.$confirm('确定要导出当前数据？', '提示', {
        dangerouslyUseHTMLString: true,
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      })
        .then(() => {
          // this.getExpportData()
          this.exportWord()
        })
        .catch(() => {})
    }, // 导出数据

    exportExcel() {
      this.$confirm('确定要导出当前数据？', '提示', {
        dangerouslyUseHTMLString: true,
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      })
        .then(() => {
          this.getExpportData()
          //  this.exportWord()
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
      getExerexercs(self.listQuery)
        .then(
          res => {
            // --查询完成
            if (res.data.length > 0) {
              require.ensure([], () => {
                const tHeader = [
                  '序号',
                  '学员',
                  '职工员',
                  '院',
                  '系',
                  '专业',
                  '学期',
                  '年级',
                  '实训',
                  '体测评分',
                  '操作流程评分',
                  '创建时间'
                ]
                const filterVal = [
                  'index',
                  'realname',
                  'sno',
                  'orgYuanName',
                  'orgXiName',
                  'orgName',
                  'termname',
                  'className',
                  'title',
                  'ticeScore',
                  'optScore',
                  'createTime'
                ]
                var templist = res.data
                var i = 1
                templist.forEach(element => {
                  element.index = i++
                })
                const data = self.formatJson(filterVal, templist)
                export_json_to_excel(tHeader, data, '实训考核列表')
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
<style scoped>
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
