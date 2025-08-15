<template>
  <div>
    <el-upload class="upload-demo" v-loading="flieLoading" :headers="accessToken" :action="ShiPinuploadFile" :accept="accept" :on-remove="removeFile" :data="codes" :on-success="uploadImgSuccess_FuJian" :on-error="uploadError" :on-progress="uploadProgrees" :file-list="fileList_FuJian">
      <el-button v-if="files_list.length===0" size="small" type="primary">点击上传</el-button>
      <!-- <div v-if="files_list.length>0">{{files_list[0].name}}</div> -->
      <div slot="tip" class="el-upload__tip">单个文件大小不允许超过1000M,支持上传文件类型：{{ accept }}</div>
    </el-upload>
  </div>
</template>

<script>
import { uploadFile, ShiPinuploadFile } from '@/api/sys/index'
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
    // 主表id
    pid: {
      type: String,
      default: ''
    },
    // 长度
    width: {
      type: String,
      default: '270px'
    },
    accept: {
      type: String,
      default: '.mp4'
    },
    // 文件列表
    files: {
      type: String,
      required: true
    },
    // 文件名称
    name: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      codes: {},
      //   files: {},
      accessToken: {},
      uploadFile: uploadFile,
      ShiPinuploadFile: ShiPinuploadFile,
      fileList_FuJian: [],
      enclosure: '',
      file_add: '',
      file_catch: '',
      files_list: [],
      flieLoading: false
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
        this.pageLoad(val, '')
      }
    },
    pid: {
      deep: true,
      handler(val) {
        this.pageLoad(val, '')
        if (val !== '') {
          this.codes = { bucketName: val }
        }
        // console.log('code:' + this.code + ',pid:' + val)
      }
    }
  },
  mounted() {
    if (this.pid !== '') {
      this.codes = { bucketName: this.pid }
    }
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
      this.pageLoad(this.files)
    },
    // 删除文件
    removeFile() {
      this.files_list = []
    },
    // 传入数据并绑定
    pageLoad(files) {
      if (files !== undefined && files !== null && files !== '') {
        this.files_list = JSON.parse(files)
        var ids = ''
        this.fileList_FuJian = []

        // 1. 回显页面
        for (var i = 0; i < this.files_list.length; i++) {
          var body = {
            name: this.files_list[i].name,
            url: '',
            status: 'finished'
          }
          this.fileList_FuJian.push(body)
          ids = ids + this.files_list[i].id + ','
        }
        // 2. 回存文件id
        if (ids !== '') {
          ids = ids.substring(0, ids.length - 1)
        }
        this.enclosure = ids
        this.file_catch = ids
      } else {
        this.file_add = ''
        this.file_catch = ''
        this.enclosure = ''
        this.files_list = []
        this.fileList_FuJian = []
      }
    },
    // 上传方案--成功后执行
    uploadImgSuccess_FuJian(response, file, fileList) {
      this.flieLoading = false
      console.log('结束加载')

      this.enclosure = ''
      this.files_list = []
      this.files_list.push(file)
      //   console.log('file', file)
      //   console.log('fileList', fileList)
      this.enclosure = fileList[fileList.length - 1].response.data
      console.log('4. 返回拼接：' + this.enclosure)
      // 3. 返回拼接id
      //   console.log('enclosure', this.enclosure)

      this.$emit('change', this.enclosure)
    },
    handleRemove(file, fileList) {
      // console.log('file:' + JSON.stringify(file))
      // console.log('fileList:' + JSON.stringify(fileList))
      this.enclosure = ''
      this.files_list = []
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
    },
    // 上传失败
    uploadError() {
      this.flieLoading = false
      this.$emit('change', '')
    },
    uploadProgrees(event, file, fileList) {
      if (Number(event.percent) > 0) {
        this.flieLoading = true
      }
      console.log('event:', event)
    }
  }
}
</script>

<style lang="scss" scoped></style>
