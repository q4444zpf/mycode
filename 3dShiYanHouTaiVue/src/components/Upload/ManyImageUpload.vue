<template>
  <div>
    <div>
      <el-upload v-loading="loadding" ref="imgUpload" class="avatar-uploader" :headers="accessToken" :action="uploadFile" accept=".jpg,.jpeg,.png,.bmp,.pdf,.JPG,.JPEG,.BMP" list-type="picture-card" :file-list="files" :on-remove="removeImage" :on-preview="handlePictureCardPreview" :on-progress="uploadProgrees" :on-error="uploadError" :on-success="uploadImgSuccess_FuJian">
        <i class="el-icon-plus avatar-uploader-icon"></i>
      </el-upload>
    </div>
    <el-dialog :visible.sync="showpicture" :append-to-body="true" title="查看图片">
      <img width="100%" :src="dialogImageUrl" alt="">
    </el-dialog>
  </div>
</template>

<script>
import { uploadFile, fileUrl } from '@/api/sys/index'
import { mapGetters } from 'vuex'
export default {
  model: {
    prop: 'imageFileList',
    event: 'fileListChange'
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
    // 图片路径
    imageFileList: {
      type: Array,
      required: []
    }
  },
  data() {
    return {
      dialogImageUrl: '',
      accessToken: {},
      fileUrl: fileUrl,
      uploadFile: uploadFile,
      files: [],
      showpicture: false,
      loadding: false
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
    imageFileList: {
      deep: true,
      handler(newVal, oldVal) {
        console.log('刷新')
        this.files = newVal
      }
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.Init()
    })
  },
  created() {
    if (this.imageFileList !== undefined) {
      //   console.log('this.imageFileList:' + this.imageFileList)
      this.files = this.imageFileList
    }
  },
  methods: {
    // 页面第一次加载
    Init() {
      //
      // 1. 文件上传用token
      this.accessToken = {
        accessToken: this.token
      }
    }, // 上传方案--成功后执行
    uploadImgSuccess_FuJian(response, file, ImageFileList) {
      this.loadding = false
      if (file.response.code === 20000) {
        // 返显图片
        var imageUrl = this.fileUrl + file.response.data
        var uid = file.response.data
        this.files.push({ name: file.name, url: imageUrl, id: uid })
        this.$emit('fileListChange', this.files)
      }
    },
    removeImage(file, ImageFileList) {
      this.files.splice(this.files.indexOf(file), 1)
      this.$emit('fileListChange', this.files)
    },
    handlePictureCardPreview(file) {
      this.dialogImageUrl = file.url
      this.showpicture = true
    },
    // 上传失败
    uploadError() {
      this.loadding = false
    },
    uploadProgrees(event, file, fileList) {
      if (Number(event.percent) > 0) {
        this.loadding = true
      }
      //   console.log('event:', event)
    }
  }
}
</script>

<style lang="scss" scoped>
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.avatar-uploader .el-upload:hover {
  border-color: #409eff;
}
.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 250px;
  line-height: 100px;
  text-align: center;
}
.avatar {
  width: 200px;
  height: 200px;
  display: block;
  //   float: left;
}
</style>
