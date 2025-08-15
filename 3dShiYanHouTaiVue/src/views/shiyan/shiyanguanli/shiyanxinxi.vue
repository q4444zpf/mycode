<template>
  <div class="app-container">
    <el-form ref="dataForm" :model="temp" v-loading="FormLoading" label-position="right" label-width="120px" :rules="rules" class="data-formline" :disabled="dialogStatus == 'view'">
      <el-tabs v-model="activeName" type="card" @tab-click="handleTabClick">
        <el-tab-pane label="实训详情" name="first">
          <template v-if="currentTab == 'first'">
            <el-row>
              <el-col :span="8">
                <el-form-item prop="experName">
                  <span slot="label">实训名称：</span>
                  <el-input v-model="temp.experName" placeholder="实训名称" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="ecId">
                  <span slot="label">实训类别：</span>
                  <el-select v-model="temp.ecId" placeholder="请选择实训类别" clearable class="filter-item" style="width: 300px">
                    <el-option v-for="item in ecIdName" :key="item.id" :label="item.ecName" :value="item.id" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="classHour">
                  <span slot="label">实训学时：</span>
                  <el-input v-model="temp.classHour" placeholder="实训学时" type="number" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row>
              <el-col :span="8">
                <el-form-item prop="phone">
                  <span slot="label">联系电话：</span>
                  <el-input v-model="temp.phone" placeholder="联系电话" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="operStep">
                  <span slot="label">操作步数：</span>
                  <el-input v-model="temp.operStep" placeholder="实训操作步数" type="number" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="mbps">
                  <span slot="label">带宽限制：</span>
                  <el-input v-model="temp.mbps" placeholder="带宽限制" type="number" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="8">
                <el-form-item prop="experlink">
                  <span slot="label">实训链接：</span>
                  <el-input v-model="temp.experlink" placeholder="实训链接" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="upperlimit">
                  <span slot="label">在线上限人数：</span>
                  <el-input v-model="temp.upperlimit" placeholder="同时在线上限人数" type="number" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="state" label-width="100px">
                  <span slot="label">状态：</span>
                  <el-select v-model="temp.state" placeholder="请选择状态" clearable class="filter-item" style="width: 300px">
                    <el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="8">
                <el-form-item prop="issuerId">
                  <span slot="label">issuerId</span>
                  <el-input v-model="temp.issuerId" placeholder="请输入issuerId" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="secretKey">
                  <span slot="label">Secret_Key：</span>
                  <el-input v-model="temp.secretKey" placeholder="Secret_Key：" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item prop="sesKey">
                  <span slot="label">Aes_Key</span>
                  <el-input v-model="temp.sesKey" placeholder="Aes_Key" maxlength="125" class="addinputwidth" clearable style="width: 300px" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row>
              <el-col :span="6">
                <el-form-item prop="thumbnail">
                  <span slot="label">缩略图：</span>
                  <ImageUpload v-model="temp.thumbnail" :files="temp.filethumb" :limit="1" bucketName="map" style="
                      float: left;
                      height: 200px;
                      border: 1px #000000 solid;
                    " />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="singleImage">
                  <span slot="label">单图上传：</span>
                  <ImageUpload v-model="temp.singleImage" :files="temp.filesingle" :limit="1" bucketName="map" style="
                      float: left;
                      height: 200px;
                      border: 1px #000000 solid;
                    " />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="introvideocover">
                  <span slot="label">简介视频封面：</span>
                  <ImageUpload v-model="temp.introvideocover" :files="temp.filecover" :limit="1" bucketName="map" style="
                      float: left;
                      height: 200px;
                      border: 1px #000000 solid;
                    " />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="guidedvideoimage">
                  <span slot="label">引导视频封面：</span>
                  <ImageUpload v-model="temp.guidedvideoimage" :files="temp.fileguided" :limit="1" bucketName="map" style="
                      float: left;
                      height: 200px;
                      border: 1px #000000 solid;
                    " />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="6">
                <el-form-item prop="introvideo">
                  <span slot="label">简介视频：</span>
                  <FileUpload v-model="temp.introvideo" :files="temp.fileintro" :limit="1" bucket="map" style="width: 200px; height: 200px" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="guidedvideo">
                  <span slot="label">引导视频：</span>
                  <FileUpload v-model="temp.guidedvideo" :files="temp.fileguide" :limit="1" bucket="map" style="width: 200px; height: 200px" />
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="experattach">
                  <span slot="label">实训附件：</span>
                  <FileUpload v-model="temp.experattach" :files="temp.fileattach" :limit="1" bucket="map" style="width: 200px; height: 200px"></FileUpload>
                </el-form-item>
              </el-col>
              <el-col :span="6">
                <el-form-item prop="virtualfile">
                  <span slot="label">虚仿文件上传：</span>
                  <ZifFileUpload v-model="temp.virtualfile" :files="temp.filevirtual" :limit="1" bucket="map" style="width: 200px; height: 200px"></ZifFileUpload>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="24">
                <el-form-item prop="remark">
                  <span slot="label">实训简介：</span>
                  <el-input v-model="temp.remark" placeholder="实训简介" type="textarea" rows="5" class="addinputwidth" clearable style="width: 1100px" />
                </el-form-item>
              </el-col>
            </el-row>
          </template>
        </el-tab-pane>
        <el-tab-pane label="项目相关信息" name="second">
          <template v-if="currentTab == 'second'">
            <Tinymce v-model="temp.expInfo" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="网络相关要求" name="third">
          <template v-if="currentTab == 'third'">
            <Tinymce v-model="temp.arNet" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="项目架构及研发技术" name="fourth">
          <template v-if="currentTab == 'fourth'">
            <Tinymce v-model="temp.arFrwork" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="持续建设及服务计划" name="five">
          <template v-if="currentTab == 'five'">
            <Tinymce v-model="temp.arServer" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="实训教学服务团队" name="seven">
          <template v-if="currentTab == 'seven'">
            <Tinymce v-model="temp.arTeam" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="实训项目申报书" name="eight">
          <template v-if="currentTab == 'eight'">
            <Tinymce v-model="temp.arBook" bucket="map" :height="600" />
          </template>
        </el-tab-pane>
        <el-tab-pane label="实训教学项目特色" name="nine">
          <template v-if="currentTab == 'nine'">
            <Tinymce v-model="temp.arCharacter" bucket="map" :height="600" />
          </template>

          <!-- <tinyme v-model="temp.arCharacter" /> -->
        </el-tab-pane>
      </el-tabs>
    </el-form>
    <div slot="footer" class="dialog-footer" v-loading="FormLoading">
      <el-button @click="onclose">关闭</el-button>
      <el-button type="primary" v-show="dialogStatus != 'view'" @click="dialogStatus === 'create' ? createData() : updateData()">确定</el-button>
    </div>
  </div>
</template>
<script>
import { mapGetters } from 'vuex'
import {
  addExperiment,
  getExperiment,
  editExperiment
} from '@/api/shiyan/experiment'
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
import {
  // 年级
  getClasses
} from '@/api/shiyan/class'
import {
  // 学期
  getteachers
} from '@/api/sys/user'
import {
  // 学期
  getTerms
} from '@/api/shiyan/term'
import {
  // 实训类别
  Expercategory
} from '@/api/shiyan/expercategory'
import {
  // 文件
  getFileByPath
} from '@/api/shiyan/file'
import { getinfo } from '@/utils/auth'
// import Tinymce from '@/components/Tinymce'
import Pagination from '@/components/Pagination' // secondary package based on el-pagination
import ShiPinUpload from '@/components/Upload/ShiPinTwoUpload'
import FileUpload from '@/components/Upload/FileUpload'
import ImageUpload from '@/components/Upload/ImageUpload'
import ZifFileUpload from '@/components/Upload/ZifFileUpload'
import tinyme from './components/tinyme.vue'
export default {
  name: 'Xitilianxi',
  components: {
    Pagination,
    ShiPinUpload,
    FileUpload,
    ImageUpload,
    ZifFileUpload,
    tinyme
  },
  data() {
    return {
      currentTab: null,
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
      activeName: null,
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
      temp: {
        currId: '1',
        orgId: '3',
        userId: '1',
        orgXiId: '2',
        orgYuanId: '1',
        FileLoadList: '',
        virtualfile: '',
        experattach: '',
        guidedvideoimage: '',
        thumbnail: '',
        singleImage: '',
        introvideo: '',
        introvideocover: '',
        guidedvideo: '',
        filethumb: '',
        filesingle: '',
        filecover: '',
        fileguided: '',
        fileintro: null,
        fileguide: null,
        fileattach: null,
        filevirtual: ''
      }, // 添加和修改
      templook: {}, // 查看实体
      textMap: {
        update: '编辑',
        create: '创建'
      },
      accept: '',
      dialogFormVisible: false, // 添加修改对话框状态
      dialogFormShowVisible: false, // 查看对话框默认关闭状态
      dialogStatus: '', // 对话框状态
      rules: {
        experName: [
          { required: true, message: '实训名称不能为空', trigger: 'blur' }
        ],
        ecId: [
          { required: true, message: '实训类别不能为空', trigger: 'change' }
        ],
        pubTime: [
          { required: true, message: '发布时间不能为空', trigger: 'change' }
        ],
        operStep: [
          { required: true, message: '操作步骤不能为空', trigger: 'blur' }
        ],
        classHour: [
          { required: true, message: '实训学时不能为空', trigger: 'blur' }
        ],
        chartperson: [
          { required: true, message: '负责人不能为空', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '联系电话不能为空', trigger: 'blur' }
        ],
        currId: [
          { required: true, message: '课程不能为空', trigger: 'change' }
        ],
        termId: [
          { required: true, message: '学期不能为空', trigger: 'change' }
        ],
        remark: [
          { required: true, message: '实训说明不能为空', trigger: 'change' }
        ],
        classId: [
          { required: true, message: '年级不能为空', trigger: 'change' }
        ]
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
      recomstate: [
        {
          value: 1,
          label: '推荐'
        },
        {
          value: 0,
          label: '不推荐'
        }
      ],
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
      orgYuanIdName: [],
      orgXiIdName: [],
      orgIdName: [],
      currIdName: [],
      termIdNme: [],
      classIdName: [],
      ecIdName: [],
      teachers: []
    }
  },
  computed: {
    ...mapGetters(['id', 'roles', 'rolesIds', 'departmentId', 'departmentCode'])
  },
  created() {
    this.resetTemp()
    this.dialogStatus = this.$route.query.dialogStatus
    // 初始化变量
    this.init()

    // 加载列表
    var uinfo = getinfo()
    if (uinfo) {
      const mergedObj = Object.assign({}, this.temp, uinfo)
      this.temp = mergedObj
    }
    this.getShiYanLeiBie()
    if (this.temp.thumbnail) {
      this.getthumbFile()
    }
    if (this.temp.singleImage) {
      this.getsingleFile()
    }
    if (this.temp.introvideocover) {
      this.getcoverFile()
    }
    if (this.temp.guidedvideoimage) {
      this.getguidedFile()
    }
    if (this.temp.introvideo) {
      this.getintroFile()
    }
    if (this.temp.guidedvideo) {
      this.getguideFile()
    }
    if (this.temp.experattach) {
      this.getexperaFile()
    }
    if (this.temp.virtualfile) {
      this.getvirtualFile()
    }

    // this.getYuan()
    // //
    // this.getNianJi()

    // if (this.temp.orgYuanId) {
    //   this.getXi(this.temp.orgYuanId)
    //   if (this.temp.orgId) {
    //     this.getZhuanYe(this.temp.orgXiId)
    //   }
    //   this.getKeCheng(this.temp)
    //   this.getTeachers(this.temp)
    // }
    //

    this.$nextTick(() => {
      this.$refs['dataForm'].clearValidate()
      this.currentTab = 'first'
      this.activeName = 'first'
    })
  },
  methods: {
    handleTabClick(tab, event) {
      this.currentTab = tab.name
    },
    onclose() {
      this.$router.push('/manager/shiyan/shiyanguanli')
    },
    getthumbFile() {
      var obj = {
        url: this.temp.thumbnail
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.filethumb = response.data[0].url
        }
      })
    },
    getsingleFile() {
      var obj = {
        url: this.temp.singleImage
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.filesingle = response.data[0].url
        }
      })
    },
    getcoverFile() {
      var obj = {
        url: this.temp.introvideocover
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.filecover = response.data[0].url
        }
      })
    },
    getguidedFile() {
      var obj = {
        url: this.temp.guidedvideoimage
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.fileguided = response.data[0].url
        }
      })
    },
    getintroFile() {
      var obj = {
        url: this.temp.introvideo
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.fileintro = response.data
          this.$nextTick(() => {
            this.$refs['dataForm'].clearValidate()
          })
        }
      })
    },
    getguideFile() {
      var obj = {
        url: this.temp.guidedvideo
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.fileguide = response.data
          this.$nextTick(() => {
            this.$refs['dataForm'].clearValidate()
          })
        }
      })
    },
    getexperaFile() {
      var obj = {
        url: this.temp.experattach
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.fileattach = response.data

          this.$nextTick(() => {
            this.$refs['dataForm'].clearValidate()
          })
        }
      })
    },
    getvirtualFile() {
      var obj = {
        url: this.temp.virtualfile
      }
      getFileByPath(obj).then(response => {
        if (response.code === 20000) {
          this.temp.filevirtual = response.data
          this.$nextTick(() => {
            this.$refs['dataForm'].clearValidate()
          })
        }
      })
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
        currId: '1',
        orgId: '3',
        userId: '1',
        orgXiId: '2',
        orgYuanId: '1',
        FileLoadList: '',
        virtualfile: '',
        experattach: '',
        guidedvideoimage: '',
        thumbnail: '',
        singleImage: '',
        introvideo: '',
        introvideocover: '',
        guidedvideo: '',
        filethumb: '',
        filesingle: '',
        filecover: '',
        fileguided: '',
        fileintro: null,
        fileguide: null,
        fileattach: null,
        filevirtual: ''
        // title: '',
        // subTitle: '',
        // shequ: '1',
        // content: '',
        // author: ''
        // isYongYouSheBei: '0',
        // imageUrl: '',
        // FileLoadList: '',
        // videoUrl: ''
      }
    },

    // 下拉选院
    getYuan() {
      GetYuanById().then(response => {
        // console.log('院123' + JSON.stringify(response.data))
        if (response.code === 20000) {
          this.orgYuanIdName = response.data
        } else {
          this.orgYuanIdName = []
        }
      })
    },
    // 系
    getXi(id) {
      if (id != null) {
        Getxis(id).then(response => {
          // console.log('系123' + JSON.stringify(response.data))
          if (response.code === 20000) {
            this.orgXiIdName = response.data
          } else {
            this.orgXiIdName = []
          }
        })
      } else {
        this.orgXiIdName = []
      }
    },
    // 专业
    getZhuanYe(id) {
      if (id != null) {
        Getzhuanyes(id).then(response => {
          //  console.log('专业123' + JSON.stringify(response.data))
          if (response.code === 20000) {
            this.orgIdName = response.data
          } else {
            this.orgIdName = []
          }
        })
      } else {
        this.orgIdName = []
      }
    },

    getTeachers(obj) {
      var tmp = {
        orgId: obj.orgId,
        classId: obj.classId,
        termId: obj.termId
      }
      getteachers(tmp).then(response => {
        if (response.code === 20000) {
          this.teachers = response.data
        } else {
          this.teachers = []
        }
      })
    },

    // 查询下拉课程
    getKeCheng(temp) {
      this.currIdNmae = []
      var obj = {
        classId: temp.classId,
        currId: temp.currId,
        orgId: temp.orgId
      }
      getCurrforPro(obj).then(response => {
        if (response.code === 20000) {
          this.currIdName = response.data
        } else {
          this.currIdNmae = []
        }
      })
    },
    // 年级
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
    // 学期
    getXueqi() {
      getTerms().then(response => {
        if (response.code === 20000) {
          this.termIdNme = response.data
        } else {
          this.termIdNme = []
        }
      })
    },
    // 实训类别
    getShiYanLeiBie() {
      Expercategory().then(response => {
        // console.log('123' + JSON.stringify(response))
        if (response.code === 20000) {
          this.ecIdName = response.data
        } else {
          this.ecIdName = []
        }
      })
    },

    // 提交添加数据
    createData() {
      //   console.log('提交：' + JSON.stringify(this.temp))
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          this.FormLoading = true
          console.log('数据聚聚聚' + JSON.stringify(this.temp))
          addExperiment(this.temp).then(response => {
            // console.log('数据聚聚聚' + JSON.stringify(response))
            this.FormLoading = false
            if (response.code === 20000) {
              this.$router.push('/manager/shiyan/shiyanguanli')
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

    // 提交修改数据
    updateData() {
      this.$refs['dataForm'].validate(valid => {
        if (valid) {
          // 转换撰写时间类型
          this.FormLoading = true
          //   console.log('提交信息：' + JSON.stringify(this.temp))
          delete this.temp.fileList
          editExperiment(this.temp).then(response => {
            this.FormLoading = false
            if (response.code === 20000) {
              this.$router.push('/manager/shiyan/shiyanguanli')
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
    }
  }
}
</script>
<style scoped>
.dialog-footer {
  text-align: center;
  padding: 30px 0;
}

::v-deep .el-upload img {
  height: 200px !important;
}
</style>
