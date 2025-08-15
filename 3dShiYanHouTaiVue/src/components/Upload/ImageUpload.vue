<template>
  <div>
    <el-upload class="avatar-uploader" :headers="accessToken" :action="uploadFile" :data="{bucketName:bucketName}" :accept="accept"  :show-file-list="false" :on-success="uploadImgSuccess_FuJian">
      <img v-if="imageUrl" :src="imageUrl" class="avatar" />
      <i v-else class="el-icon-plus avatar-uploader-icon"></i>
    </el-upload>
  </div>
</template>

<script>
import { uploadFile, fileUrl } from '@/api/sys/index'
import { mapGetters } from 'vuex'
export default {
  model: {
    prop: 'files',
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
    accept: {
      type: String,
      default: '.jpg,.jpeg,.png,.bmp,.JPG,.JPEG,.BMP'
    },
    // 图片路径
    files: {
      type: String,
      default: ''
    },
    bucketName: {
      type: String,
      default: 'man'
    }
  },
  data() {
    return {
      accessToken: {},
      fileUrl: fileUrl,
      imageUrl: '',
      uploadFile: uploadFile,
      option: {
        bucketName: this.bucketName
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
      //   console.log('传入：' + files)
      if (files !== null && files !== '' && files != undefined) {
        this.imageUrl = this.fileUrl + files
        // console.log('传入2：' + this.imageUrl)
      } else {
        this.imageUrl = ''
      }
    },
    // 上传方案--成功后执行
    uploadImgSuccess_FuJian(response, file, fileList) {
      // console.log('您选择的file：' + JSON.stringify(file))
      if (file.response.code === 20000) {
        // 返显图片
        this.imageUrl = this.fileUrl + file.response.data
        this.$emit('selectItem', file.response.data)
        this.$emit('change', file.response.data)
      }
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
  width: 200px;
  // height: 200px;
  line-height: 200px;
  text-align: center;
}
.avatar {
  width: 200px;
  // height: 200px;
  display: block;
}
</style>
