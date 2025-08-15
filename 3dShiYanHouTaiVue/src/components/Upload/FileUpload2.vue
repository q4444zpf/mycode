<template>
  <div>
    <el-upload class="upload-demo" :limit="limit" :headers="accessToken" :action="uploadFile" :accept="accept" :on-success="uploadImgSuccess_FuJian" :on-remove="handleRemove" :file-list="fileList_FuJian">
      <el-button size="small" type="primary">点击上传</el-button>
      <!-- <div slot="tip" class="el-upload__tip">单个文件大小不允许超过100M,支持上传文件类型：{{ accept }}</div> -->
    </el-upload>
  </div>
</template>

<script>
import { uploadFile } from '@/api/sys/index'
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
    limit: {
      type: Number,
      default: 1
    },
    accept: {

      type: String,
      default:
        '.jpg,.jpeg,.png,.bmp,.pdf,.JPG,.JPEG,.BMP,.PDF,.xls,.docx,.xlsx,.ppt,.pptx'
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
      accessToken: {},
      uploadFile: uploadFile,
      fileList_FuJian: [],
      enclosure: '',
      file_add: '',
      file_catch: '',
      files_list: []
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
    }
  },
  mounted() {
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
    // 传入数据并绑定
    pageLoad(files) {
      // console.log('传入：' + files)
      if (files !== null && files !== '' && files != undefined) {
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
      // console.log('file:' + JSON.stringify(file))
      // console.log('fileList:' + JSON.stringify(fileList))

      this.enclosure = ''
      // 1. 保存新增文件id(this.file_add)
      this.getNewFileId(fileList)
      // 2. 保存并拼接id
      this.getFileId()
      // console.log('4. 返回拼接：' + this.enclosure)
      // 3. 返回拼接id
      this.$emit('change', this.enclosure)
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
