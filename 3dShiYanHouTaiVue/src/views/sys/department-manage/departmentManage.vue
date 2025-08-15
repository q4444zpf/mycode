<template>
  <!-- 系统设置 机构管理 -->
  <div class="app-container">
    <div class="filter-container">
      <el-input v-model="listQuery.title" clearable style="width: 200px;" class="filter-item" placeholder="单位名称"></el-input>
      <el-select v-model="listQuery.type" clearable placeholder="单位类型">
        <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value">
        </el-option>
      </el-select>

      <el-button class="filter-item" type="primary" icon="el-icon-search" @click="handleFilter">查询</el-button>
      <el-button class="filter-item" style="margin-left: 10px;" type="primary" icon="el-icon-edit" @click="handleCreate">添加</el-button>
    </div>
    <el-table :key="tableKey" v-loading="listLoading" :data="list" border fit highlight-current-row style="width: 100%;">
      <el-table-column type="index" :index="indexMethod" align="center" />
      <el-table-column label="单位名称" align="center">
        <template slot-scope="scope">
          <span style="float:left">{{ scope.row.title }}</span>
        </template>
      </el-table-column>
      <el-table-column label="单位类型" align="center" width="100px">
        <template slot-scope="scope">
          <span>{{ scope.row.departmentType==='1'?'公司':'政府机构' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="负责人" align="center" width="100px">
        <template slot-scope="scope">
          <span>{{ scope.row.name }}</span>
        </template>
      </el-table-column>
      <el-table-column label="负责电话" align="center" width="120px">
        <template slot-scope="scope">
          <span>{{ scope.row.phone }}</span>
        </template>
      </el-table-column>
      <el-table-column label="地区" align="center">
        <template slot-scope="scope">
          <span style="float:left">{{ scope.row.provinceName }}{{ scope.row.cityName }}{{ scope.row.countyName }}{{ scope.row.townName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="详细地址" align="center">
        <template slot-scope="scope">
          <span style="float:left">{{ scope.row.address }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" width="160px">
        <template slot-scope="scope">
          <span>{{ scope.row.createTime }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="230px" class-name="small-padding fixed-width">
        <template slot-scope="{row}">
          <el-button size="mini" type="primary" @click="handleCheck(row)">查看</el-button>
          <el-button size="mini" type="primary" @click="handleUpdate(row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 翻页 -->
    <pagination v-show="total>0" :total="total" :page.sync="listQuery.pageNumber" :limit.sync="listQuery.pageSize" @pagination="getList" />

    <!-- 添加和修改 -->
    <el-dialog :title="textMap[dialogStatus]" :visible.sync="dialogFormVisible" width="1000px" :close-on-click-modal="false">
      <el-form ref="dataForm" :model="temp" label-position="right" label-width="120px" class="data-formline" :rules="rules">
        <el-row>
          <el-col :span="12">
            <el-form-item prop="title">
              <span slot="label">单位名称：</span>
              <el-input v-model="temp.title" maxlength="25" placeholder="" style="width:300px;" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="departmentType">
              <span slot="label">单位类型：</span>
              <el-select v-model="temp.departmentType" style="width:300px;" placeholder="单位类型">
                <el-option v-for="item in typeOptions" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item prop="mainHeader">
              <span slot="label">负责人：</span>
              <el-select
v-model="temp.mainHeader"
placeholder="负责人姓名"
style="width:300px;"
:popper-append-to-body="false"
clearable
filterable
remote
reserve-keyword
:remote-method="remoteMethod_syr"
@change="xuanRen"
v-loading="rycxloading">
                <el-option v-for="item in syrList" :key="item.userId" :label="item.name" :value="item.userId">
                  <span>
                    姓名：<span style="color: red">{{ item.name }}</span>
                  </span>
                  <span style="margin-left: 20px">
                    联系电话：<span style="color: red"> {{ item.phone }}</span></span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="isMap">
              <span slot="label">地图显示：</span>
              <el-select v-model="temp.isMap" placeholder="地图显示" style="width:300px;">
                <el-option v-for="item in tureArry" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item prop="longitude">
              <span slot="label">经度：</span>
              <el-input v-model="temp.longitude" maxlength="25" placeholder="" style="width:300px;" clearable />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="latitude">
              <span slot="label">纬度：</span>
              <el-input v-model="temp.latitude" maxlength="25" placeholder="" style="width:300px;" clearable />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item prop="province">
              <span slot="label">所属省份：</span>
              <el-select v-model="temp.province" style="width:300px;" placeholder="所属省份" @change="selectProvince">
                <el-option v-for="item in provinceOptions" :key="item.id" :label="item.name" :value="item.id">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="departmentJson">
              <span slot="label"><span style="color:red;margin-right:5px">*</span>所属地区：</span>
              <el-cascader v-loading="cityLoding" placeholder="请选择地区" v-model="departmentJson" :options="departmentList" @change="handleChangeFrom" clearable filterable style="width:300px" :props="props"></el-cascader>
            </el-form-item>
          </el-col>
        </el-row>
        <!-- <el-row>
          <el-col :span="24">
            <el-form-item prop="departmentJson">
              <span slot="label"><span style="color:red;margin-right:5px"></span>绑定社区：</span>
              <el-cascader placeholder="请选择地区" v-model="communityJson" :options="SheQuOption" @change="handleCommunityFrom" clearable filterable style="width:765px" :props="propsSheQu"></el-cascader>
            </el-form-item>
          </el-col>
        </el-row> -->
        <el-row>
          <el-col :span="12">
            <el-form-item prop="address">
              <span slot="label">详细地址：</span>
              <el-input v-model="temp.address" maxlength="120" placeholder="" style="width:765px;" clearable />
            </el-form-item>
          </el-col>
        </el-row>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" @click="dialogStatus==='create'?createData():updateData()">确定</el-button>
      </div>
    </el-dialog>

    <!-- 查看 -->
    <el-dialog v-drag title="查看" :visible.sync="dialogFormShowVisible" width="800px">
      <el-form ref="check" :model="templook" class="data-formline" label-position="right" label-width="150px">
        <el-row>
          <el-col :span="12">
            <el-form-item prop="title">
              <span slot="label">单位名称：</span>
              {{templook.title}}

            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="departmentType">
              <span slot="label">单位类型：</span>
              {{ templook.departmentType==='1'?'公司':'政府机构'}}

            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item prop="mainHeader">
              <span slot="label">负责人：</span>
              {{templook.name}}

            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="is_map">
              <span slot="label">地图显示：</span>
              {{templook.isMap==1?'显示':'不显示' }}

            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item prop="longitude">
              <span slot="label">经度：</span>
              {{templook.longitude}}

            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="latitude">
              <span slot="label">纬度：</span>
              {{templook.latitude}}

            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item prop="departmentJson">
              <span slot="label">所属地区：</span>
              <span>{{ templook.provinceName }}{{ templook.cityName }}{{templook.countyName }}{{ templook.townName }}</span>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <el-form-item prop="address">
              <span slot="label">详细地址：</span>
              {{templook.address}}
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item prop="address">
              <span slot="label">相关社区：</span>
              <span :style="index!==0? 'margin-left:10px':''" v-for="(item,index) in this.temp.communityList" :key="index" :label="item.sqmc" :value="item.id">
                {{item.sqmc}}
              </span>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </el-dialog>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import {
  getDepartmentPageList,
  getDepartment,
  showDepartment,
  addDepartment,
  editDepartment,
  delDepartmentByIds,
  Departmentexist
} from '@/api/sys/department'

import { fileUrl } from '@/api/sys/index'
import { searchByKenAndDepartment } from '@/api/sys/user'
// import {
//   getCommunityByDepartmentCode,
//   getCommunitygetByIds
// } from '@/api/yanglao/community'
import { parseDate, getFileType, parseTime } from '@/utils'

import { getProvince } from '@/api/sys/area'
import { getAllArea } from '@/api/sys/department'

import Pagination from '@/components/Pagination' // secondary package based on el-pagination
export default {
  name: 'Departmentmanage',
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
      tableKey: 0,
      list: null,
      total: 0,
      listLoading: true,
      listQuery: {
        pageNumber: 1,
        pageSize: 20,
        department: '', // 单位code
        startDate: '', // 撰写时间
        endDate: '',
        title: '',
        level: 1
      },
      props: {
        value: 'id',
        label: 'name',
        children: 'children',
        checkStrictly: true
      },
      propsSheQu: {
        value: 'id',
        label: 'sqmc',
        children: 'children',
        checkStrictly: true,
        multiple: true
      },
      departmentList: [],
      selectDate: undefined,
      temp: {}, // 添加和修改
      templook: {}, // 查看实体
      departmentJson: [],
      communityJson: [],
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      cityLoding: false,
      dialogStatus: '', // 对话框状态
      textMap: {
        update: '编辑',
        create: '创建'
      },
      // 时间
      pickerOptionsStart: {
        disabledDate(time) {
          return (
            time.getTime() > new Date(new Date().toLocaleDateString()).getTime()
          )
        }
      },
      fileUrl: fileUrl, // 图片查看地址
      typeOptions: [
        {
          value: '1',
          label: '公司'
        },
        {
          value: '2',
          label: '政府机构'
        }
      ],
      tureArry: [
        {
          value: 1,
          label: '是'
        },
        {
          value: 0,
          label: '否'
        }
      ],
      AreaOptions: [],
      provinceOptions: [],
      paichusuoOptions: [],
      SheQuOption: [],
      communityList: [],
      typeIndex: '1',
      lastName: '',
      rycxloading: false,
      syrList: [],
      rules: {
        title: [{ required: true, message: '请填写单位', trigger: 'blur' }],
        departmentType: [
          { required: true, message: '请选择单位类型', trigger: 'change' }
        ],
        isMap: [
          { required: true, message: '请选择地图显示', trigger: 'change' }
        ],
        province: [
          { required: true, message: '请选择省份', trigger: 'change' }
        ],
        address: [
          { required: true, message: '请填写详细地址', trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    ...mapGetters([
      'id',
      'departmentCode',
      'departmentLevel',
      'departmentType',
      'token'
    ])
  },
  created() {
    this.init()
    // 执行查询
    this.getList()
  },
  methods: {
    init() {
      this.bindProvince()
      this.bindSheQu()
    },
    // 绑定省
    bindProvince() {
      getProvince().then(response => {
        // console.log('查询省：' + JSON.stringify(response))
        if (
          response.code === 20000 &&
          response.data &&
          response.data.length > 0
        ) {
          this.provinceOptions = response.data
        }
      })
    },
    // 绑定社区
    bindSheQu() {
      //   console.log('查看社区：')
      getCommunityByDepartmentCode().then(response => {
        if (
          response.code === 20000 &&
          response.data &&
          response.data.length > 0
        ) {
          //   console.log('查看社区：' + JSON.stringify(response))
          this.SheQuOption = response.data
        } else {
          this.SheQuOption = []
        }
      })
    },
    // 修改查询
    bindPerson(id) {
      this.syrList = []
      var query = { key: '', departmentId: id }
      searchByKenAndDepartment(query).then(response => {
        this.rycxloading = false
        if (response.code === 20000 && response.data.length > 0) {
          this.syrList = response.data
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
    // 查询列表信息
    getList() {
      this.listLoading = true
      // 查询前时间条件
      if (this.selectDate !== undefined && this.selectDate !== null) {
        this.listQuery.startDate = this.selectDate[0]
        this.listQuery.endDate = this.selectDate[1]
      }
      getDepartmentPageList(this.listQuery).then(response => {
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
    // 查询按钮
    handleFilter() {
      this.listQuery.pageNumber = 1
      this.getList()
    },
    // 模糊查询人
    remoteMethod_syr(key) {
      return new Promise((resolve, reject) => {
        if (key !== '') {
          this.syrList = []
          this.rycxloading = true
          var query = { key: key, departmentId: this.temp.id }
          searchByKenAndDepartment(query).then(response => {
            this.rycxloading = false
            if (response.code === 20000 && response.data.length > 0) {
              this.syrList = response.data
              resolve(response.data)
            }
          })
        } else {
          this.syrList = []
          resolve()
        }
      })
    },
    // 选择人
    xuanRen(e) {
      var body = null
      for (var i = 0; i < this.syrList.length; i++) {
        if (this.syrList[i].userId === e) {
          body = this.syrList[i]
          break
        }
      }
      console.log('人员信息' + JSON.stringify(body))
      // --
      if (body !== null) {
        this.temp.mainHeader = body.userId
      }
    },
    // 选择省份
    selectProvince(e) {
      //   console.log('选择省：' + e)
      //   this.getAllArea({ departmentCode: e })
      this.cityLoding = true
      getAllArea({ departmentCode: e }).then(response => {
        this.cityLoding = false
        // console.log('查看地区：' + JSON.stringify(response))
        if (response.code === 20000 && response.data) {
          this.departmentList = response.data
        } else {
          this.departmentList = []
        }
      })
    },
    // 选择市区
    handleChangeFrom(e) {
      this.temp.departmentJson = JSON.stringify(e)
      this.temp.city = e[0]
      if (e.length > 1) {
        this.temp.county = e[1]
        if (e.length > 2) {
          this.temp.town = e[2]
        } else {
          this.temp.town = ''
        }
      } else {
        this.temp.county = ''
        this.temp.town = ''
      }

      this.temp.departmentCode = e[e.length - 1]
    },
    // 选择社区
    handleCommunityFrom(e) {
      this.temp.communityJson = JSON.stringify(e)
    },
    // ----------------------------------方法--------------------
    // 添加前数据初始化
    resetTemp() {
      this.departmentJson = []
      this.communityJson = []
      this.temp = {
        title: '',
        departmentType: '1',
        departmentCode: '',
        departmentLevel: '1',
        parentId: '0',
        departmentCategory: '',
        isMap: 0,
        mapIcon: '',
        longitude: '',
        latitude: '',
        mainHeader: '',
        status: 1,
        province: '',
        city: '',
        county: '',
        town: '',
        departmentJson: '',
        address: '',
        isParent: true,
        sortOrder: 0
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
      console.log('提交：' + JSON.stringify(this.temp))

      if (
        this.temp.departmentJson === null ||
        this.temp.departmentJson === ''
      ) {
        this.$notify({
          title: '提示',
          message: '请选择所属地区',
          type: 'error',
          duration: 2000
        })
        return
      }

      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          console.log('temp:' + JSON.stringify(this.temp))
          this.FormLoading = true
          Departmentexist(this.temp).then(res => {
            this.FormLoading = false
            if (res.code === 20000) {
              if (res.data === 1) {
                this.$notify({
                  title: '提示',
                  message: '单位名称已存在，不允许重复添加',
                  type: 'error',
                  duration: 2000
                })
              } else {
                // 判断
                this.FormLoading = true
                addDepartment(this.temp).then(response => {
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
            }
          })
        }
      })
    },
    // 打开修改对话框
    handleUpdate(row) {
      // 修改前页面初始化
      this.resetTemp()
      const tempData = Object.assign({}, row) // copy obj
      // 查询省市县
      this.selectProvince(tempData.province)
      // 绑定社区
      this.bindSheQu()
      // 查询人员
      this.bindPerson(tempData.id)

      // 查询并绑定
      this.timer = setTimeout(this.openEdit(tempData), 200)
    },
    // 修改
    openEdit(tempData) {
      this.listLoading = true
      getDepartment(tempData.id).then(response => {
        // console.log('查询部门：' + JSON.stringify(response))
        this.listLoading = false
        if (response.code === 20000) {
          this.temp = response.data
          // 机构
          if (this.temp.departmentJson) {
            this.departmentJson = JSON.parse(this.temp.departmentJson)
          }
          // 社区
          if (this.temp.departmentJson) {
            this.communityJson = JSON.parse(this.temp.communityJson)
          }

          this.lastName = this.temp.title
          this.dialogStatus = 'update'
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
        console.log('验证：' + this.typeIndex)
        if (valid) {
          if (this.lastName !== this.temp.title) {
            this.FormLoading = true
            Departmentexist(this.temp).then(res => {
              this.FormLoading = false
              if (res.code === 20000) {
                if (res.data === 1) {
                  this.$notify({
                    title: '提示',
                    message: '单位名称已存在，请重新选择或填写其他名称',
                    type: 'error',
                    duration: 2000
                  })
                } else {
                  // 转换撰写时间类型
                  this.FormLoading = true
                  this.temp.departmentJson = JSON.stringify(this.departmentJson)
                  console.log('提交信息：' + JSON.stringify(this.temp))
                  editDepartment(this.temp).then(response => {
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
              }
            })
          } else {
            this.FormLoading = true
            console.log('提交信息：' + JSON.stringify(this.temp))
            editDepartment(this.temp).then(response => {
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
        }
      })
    },
    // 打开查看对话框
    handleCheck(row) {
      const tempData = Object.assign({}, row) // copy obj
      showDepartment({ id: tempData.id }).then(response => {
        if (response.code === 20000) {
          // 1. 回显查看对话框
          this.templook = response.data
          this.templook.title = row.title
          this.templook.name = row.name

          this.templook.provinceName = row.provinceName
          this.templook.cityName = row.cityName
          this.templook.countyName = row.countyName
          this.templook.townName = row.townName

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
          delDepartmentByIds(tempData.id).then(response => {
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
.filebox {
  display: block;
  margin: 10px 10px 0 10px;
}
.filebox .svg {
  font-size: 200px;
  width: 50px;
  height: 50px;
  fill: currentColor;
  fill: #6e6e6e !important;
}
.filebox .dot {
  margin: 0px 10px 0 10px;
  display: inline-table;
  text-align: center;
}
.filebox .zi {
  padding: 0 0 0 0;
  margin: -1px 0 0 0px;
  text-align: center;
}
</style>
