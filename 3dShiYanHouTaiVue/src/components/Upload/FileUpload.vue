<template>
  <div>
    <el-upload class="upload-demo" :limit="limit" :headers="accessToken" :action="uploadFile" :accept="accept" :data="{bucketName:bucket}" :on-success="uploadImgSuccess_FuJian" :on-remove="handleRemove" :file-list="fileList_FuJian">
      <el-button size="small" type="primary">点击上传</el-button>
      <el-button size="small" type="primary" v-show="isview" @click="view()">查看</el-button>
      <!-- <div slot="tip" class="el-upload__tip">单个文件大小不允许超过100M,支持上传文件类型：{{ accept }}</div> -->
    </el-upload>
  </div>
</template>

<script>
import { uploadFile, fileUrl } from '@/api/sys/index'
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
    bucket: {
      type: String,
      default: 'abc'
    },
    // 长度
    width: {
      type: String,
      default: '270px'
    },
    limit: {
      type: Number,
      default: 1
    },
    accept: {
      type: String,
      default:
        '.jpg,.jpeg,.png,.bmp,.pdf,.JPG,.JPEG,.BMP,.PDF,.xls,.docx,.xlsx,.ppt,.pptx,.mp3,.mp4'
    },
    // 文件列表
    files: {
      type: String,
      default: ''
    },
    // 文件名称
    name: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      accessToken: {},
      uploadFile: uploadFile,
      fileList_FuJian: [],
      enclosure: '',
      file_add: '',
      file_catch: '',
      files_list: [],
      filedUrl: '',
      fileUrl: fileUrl,
      isview: false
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
    files: {
      deep: true,
      handler(val) {
        debugger

        this.pageLoad(val, '')
      }
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.Init()
    })
  },
  methods: {
    view() {
      window.open(this.filedUrl)
    },
    // 页面第一次加载
    Init() {
      // 1. 文件上传用token
      this.accessToken = {
        accessToken: this.token
      }
      this.pageLoad(this.files)
    },

    // 传入数据并绑定
    pageLoad(files) {
      this.fileList_FuJian = []
      if (files != undefined && files !== null && files !== '') {
        var filename = ''
        if (Array.isArray(files)) {
          filename = files[0].name
          this.filedUrl = this.fileUrl + files[0].url
          var body = {
            name: files[0].name,
            url: this.filedUrl,
            status: 'finished'
          }
          this.fileList_FuJian.push(body)
        } else {
          this.filedUrl = this.fileUrl + files
          var body = {
            name: files,
            url: this.filedUrl,
            status: 'finished'
          }
          this.fileList_FuJian.push(body)
        }
        this.isview = true
        // console.log('传入2：' + this.imageUrl)
      } else {
        this.filedUrl = ''
        this.isview = false
        this.fileList_FuJian = []
      }
    },
    // 上传方案--成功后执行
    uploadImgSuccess_FuJian(response, file, fileList) {
      // console.log('您选择的file：' + JSON.stringify(file))
      if (file.response.code === 20000) {
        // 返显图片
        this.filedUrl = this.fileUrl + file.response.data
        this.isview = true
        // this.$emit('selectItem', file.response.data)
        console.log('返回：' + file.response.data)
        this.$emit('change', file.response.data)
      }
    },

    handleRemove(file, fileList) {
      // console.log('file:' + JSON.stringify(file))
      // console.log('fileList:' + JSON.stringify(fileList))
      this.enclosure = ''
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

<style lang="scss" scoped></style>
