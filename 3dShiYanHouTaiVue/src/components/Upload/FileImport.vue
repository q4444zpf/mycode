<template>
  <div>
    <el-upload v-loading="FormLoading" class="upload-demo" :limit="fileNumber" :headers="accessToken" :data="codes" :action="uploadFile" :accept="accept" :on-success="uploadImgSuccess_FuJian" :on-progress="progress" :on-remove="handleRemove" :file-list="fileList_FuJian">
      <!-- :on-error="error" -->
      <el-button size="small" type="primary">点击上传</el-button>
      <div slot="tip" class="el-upload__tip">单个文件大小不允许超过100M,支持上传文件类型：{{ accept }}</div>
    </el-upload>
    <div :class="[isActive?activeClass:errorClass]" v-html="ErrString">></div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
export default {
  model: {
    prop: 'name',
    event: 'change'
  },
  props: {
    placeholder: {
      type: String,
      default: ''
    },
    // 长度
    width: {
      type: String,
      default: '270px'
    },
    // 部门编号
    code: {
      type: String,
      default: ''
    },
    // 主表id
    pid: {
      type: String,
      default: ''
    },
    uploadFile: {
      type: String,
      default: ''
    },
    accept: {
      type: String,
      default: '.zip,.rar'
    },
    // 文件名称
    name: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      FormLoading: false,
      codes: {},
      accessToken: {},
      fileList_FuJian: [],
      fileNumber: 1,
      enclosure: '',
      file_add: '',
      file_catch: '',
      files_list: [],
      ErrString: '',
      isActive: false,
      activeClass: 'activeClass',
      errorClass: 'errorClass'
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
  watch: {
    pid: {
      deep: true,
      handler(val) {
        this.pageLoad(val, '')
        this.codes = { code: this.code + ',' + val }
        // console.log('code:' + this.code + ',pid:' + val)
      }
    }
  },
  mounted() {
    // console.log('code:' + this.code + ',pid:' + this.pid)
    this.codes = { code: this.code + ',' + this.pid }
    this.$nextTick(() => {
      this.Init()
    })
  },
  methods: {
    // 页面第一次加载
    Init() {
      // 1. 文件上传用token
      this.accessToken = {
        accessToken: this.token
      }
      this.pageLoad()
    },
    // 传入数据并绑定
    pageLoad() {
      // 刷新错误和上传状态
      this.ErrString = ''

      // 返显示数据
      this.file_add = ''
      this.file_catch = ''
      this.enclosure = ''
      this.files_list = []
      this.fileList_FuJian = []
    },
    // 上传方案--成功后执行
    uploadImgSuccess_FuJian(response, file, fileList) {
      this.FormLoading = false
      // console.log('file:' + JSON.stringify(file))
      // console.log('fileList:' + JSON.stringify(fileList))
      // console.log("上传结果:" + JSON.stringify(response));
      if (response.data !== 'ok') {
        this.isActive = false
        this.fileList_FuJian = []
        this.ErrString = response.data
        this.$emit('Success', false)
      } else {
        this.isActive = true
        this.ErrString = '上传成功！'
        this.enclosure = ''
        // 1. 保存新增文件id(this.file_add)
        this.getNewFileId(fileList)
        // 2. 保存并拼接id
        this.getFileId()
        // console.log('4. 返回拼接：' + this.enclosure)
        // 3. 返回拼接id
        this.$emit('change', this.enclosure)
        this.$emit('Success', true)
      }
    },
    // 选择文件后执行
    progress(event, file, fileList) {
      this.FormLoading = true
    },
    handleRemove(file, fileList) {
      this.ErrString = ''
      // console.log('file:' + JSON.stringify(file))
      // console.log('fileList:' + JSON.stringify(fileList))

      // 1. 保存新增文件id(this.file_add)
      this.getNewFileId(fileList)
      // 2. 保存数据库读取的已有文件id(this.file_catch)
      this.getCatchFileId(file)
      // 3. 保存并拼接id
      this.getFileId()
      // 4. 返回拼接id
      this.$emit('change', this.enclosure)
    },
    // 返回this.file_add(新上传文件的id拼接集合)
    getNewFileId(fileList) {
      this.file_add = ''
      for (var i = 0; i < fileList.length; i++) {
        if (fileList[i].response && fileList[i].response.code === 20000) {
          this.file_add = this.file_add + fileList[i].response.data + ','
        }
      }
      if (this.file_add !== '') {
        this.file_add = this.file_add.substring(0, this.file_add.length - 1)
      }
      // console.log('1. this.file_add: ' + this.file_add)
    },
    // 返回this.file_catch（数库一寸照的文件的id的拼接集合）
    getCatchFileId(file) {
      for (var i = 0; i < this.files_list.length; i++) {
        if (this.file_catch !== '') {
          // 1. 检查当前删除的文件是否是修改文件列表里面的，如果是，将修改列表里去除此id
          if (this.files_list[i].name === file.name) {
            // 2. 拆开file_catch到fils_arry
            var fils_arry = this.file_catch.split(',')
            // 3. 从fils_arry去除 this.files_list[i].id
            var arry = []
            fils_arry.forEach(element => {
              // 不加载文件里面的
              if (element !== this.files_list[i].id) {
                arry.push(element)
              }
            })
            // 4. 重新拼接成file_catch
            this.file_catch = arry.join(',')
          }
        }
      }
      // console.log('2. this.file_catch:' + this.file_catch)
    },
    // 保存并拼接id
    getFileId() {
      // console.log('3. this.file_catch:' + this.file_catch + ',this.file_add:' + this.file_add)
      if (this.file_catch !== '') {
        if (this.file_add !== '') {
          this.enclosure = this.file_catch + ',' + this.file_add
        } else {
          this.enclosure = this.file_catch
        }
      } else {
        this.enclosure = this.file_add
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.errorClass {
  color: red;
  overflow-y: auto;
  width: 100%;
  height: 200px;
}
.activeClass {
  color: green;
  overflow-y: auto;
  width: 100%;
  height: 200px;
}
</style>
