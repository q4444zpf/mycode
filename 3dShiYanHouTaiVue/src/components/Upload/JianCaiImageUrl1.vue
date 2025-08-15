<template>
  <div class="footerBtn">
    <div>
      <img v-if="isShow" :src="attach.laterUrl" @click="againUpload" class="preview" style="width:200px;height:200px" />
      <el-button v-if="isShow===false" @click="dialogVisible=true">点击上传</el-button>
    </div>
    <!-- 弹出层-裁剪 -->
    <el-dialog title="编辑头像" :visible.sync="dialogVisible" :modal-append-to-body="false" :append-to-body="true" :before-close="handleClose">
      <span>
        <el-row>
          <input type="file" id="uploads" accept="image/png, image/jpeg, image/gif, image/jpg" @change="uploadImg($event,1)" class="el-button" style="margin-bottom:15px">
        </el-row>
        <el-row>
          <el-col :span="16">
            <!-- 裁剪 -->
            <vueCropper style="width:100%;height:300px" ref="cropper" :img="attach.customaryUrl" :outputType="options.outputType" :info="true" :full="options.full" :canMove="options.canMove" :canMoveBox="options.canMoveBox" :original="options.original" :autoCrop="options.autoCrop" :fixed="options.fixed" :fixedNumber="options.fixedNumber" :centerBox="options.centerBox" :infoTrue="options.infoTrue" :fixedBox="options.fixedBox" @realTime="realTime">
            </vueCropper>
          </el-col>
          <el-col :span="8">
            <h2 align="center">头像预览</h2>
            <div class="show-preview">
              <div :style="previews.div" class="preview">
                <img :src="previews.url" :style="previews.img">
              </div>
            </div>
          </el-col>
        </el-row>
        <el-row class="footerBtn" align="center">
          <el-button type="primary" size="small" round="" @click="cut('blob')">确认</el-button>
          <el-button type="primary" size="small" round="" @click="handleClose">取消</el-button>
        </el-row>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { fileUrl, uploadFileJianCai } from '@/api/sys/index'
// 数据库里需要存两份图片地址，一张为原图地址，一张为裁剪后的头像地址
export default {
  model: {
    prop: 'pid',
    event: 'change'
  },
  props: {
    // 主表id
    pid: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      imageUrl: '',
      fileinfo: {},
      dialogVisible: false,
      options: {
        info: true, // 裁剪框的大小信息
        outputSize: 0.8, // 裁剪生成图片的质量
        outputType: 'jpeg', // 裁剪生成图片的格式
        canScale: false, // 图片是否允许滚轮缩放
        autoCrop: true, // 是否默认生成截图框
        autoCropWidth: 200, // 默认生成截图框宽度
        autoCropHeight: 200, // 默认生成截图框高度
        fixedBox: false, // 固定截图框大小 不允许改变
        fixed: true, // 是否开启截图框宽高固定比例
        // fixedNumber: [7, 5], // 截图框的宽高比例
        full: true, // 是否输出原图比例的截图
        canMoveBox: false, // 截图框能否拖动
        original: false, // 上传图片按照原始比例渲染
        centerBox: false, // 截图框是否被限制在图片里面.
        infoTrue: false // true 为展示真实输出图片宽高 false 展示看到的截图框宽高
      },
      previews: {}, // 实时预览图数据
      isShow: false,
      attach: {
        // 后端附件表
        id: '',
        userId: '',
        customaryUrl: '', // 原图片路径
        laterUrl: '', // 裁剪后图片路径  /static/logo.png
        attachType: 'photo' // 附件类型
      },
      fileName: '', // 本机文件地址
      uploadImgRelaPath: '' // 上传后图片地址
    }
  },
  watch: {
    pid: {
      handler(val) {
        if (this.pid !== '') {
          this.$nextTick(() => {
            this.attach.laterUrl = fileUrl + this.pid
          })
          this.isShow = true
        } else {
          this.$nextTick(() => {
            this.attach.laterUr = ''
          })
          this.isShow = false
        }
      }
    }
  },
  mounted() {},
  created() {
    if (this.pid !== '') {
      //   console.log('ddasd' + this.pid)
      this.attach.laterUrl = fileUrl + this.pid
      this.isShow = true
    } else {
      this.attach.laterUr = ''
      this.isShow = false
    }
  },
  methods: {
    // 控制弹出层关闭
    handleClose() {
      this.dialogVisible = false
    },
    // 实时预览
    realTime(data) {
      this.previews = data
    },
    // 加载头像信息
    find() {
      this.attach.userId = sessionStorage.getItem('userId')
      this.$axios.post('/api/attach/find', this.attach).then(res => {
        console.log(res)
      })
    },
    // 选择本地图片
    uploadImg(e, num) {
      var file = e.target.files[0]
      this.fileinfo = file
      console.log(e.target.result)
      // fileReader 接口，用于异步读取文件数据
      var reader = new FileReader()
      reader.readAsDataURL(file) // 重要 以dataURL形式读取文件
      reader.onload = e => {
        // data = window.URL.createObjectURL(new Blob([e.target.result])) 转化为blob格式

        const data = e.target.result

        this.attach.customaryUrl = data
        // 转化为base64
        // reader.readAsDataURL(file)
        // 转化为blob
      }
    },
    againUpload() {
      this.attach.laterUrl = ''
      this.imageUrl = ''
      this.dialogVisible = true
      this.attach.customaryUrl = ''
    },
    // 确认截图,上传
    cut(type) {
      var formData = new FormData()
      this.$refs.cropper.getCropBlob(res => {
        // var fileName = 'goods' + this.fileinfo.uid
        // res是裁剪后图片的bolb对象
        formData.append('file', res)
        formData.append('bucketName', 'shiyan')
        // console.log('formData', formData.get('file'))
        // var data = {
        //   file: res,
        //   bucketName: 'abc',
        // }
        uploadFileJianCai(formData)
          .then(response => {
            if (response.code === 20000) {
              //   console.log('返回图片路径：' + response.data)
              var url = fileUrl + response.data

              //   console.log('文件拼接后路径：' + url)

              this.attach.laterUrl = url
              this.imageUrl = url
              this.dialogVisible = false
              //   this.$emit('selectItem', url)
              this.$emit('change', response.data)
            }
          })
          .catch(err => {
            // failure('出现未知问题，刷新页面，或者联系程序员')
            console.log(err)
          })
        // this.$axios
        //   .put('/api/attach/upload', formData, {
        //     contentType: false,
        //     processData: false,
        //     headers: { 'Content-Type': 'multipart/form-data' },
        //   })
        //   .then((res) => {})
      })
    }
  }
}
</script>

<style scoped>
/* 弹性布局 水平居中 */
.show-preview {
  display: flex;
  justify-content: center;
}

.preview {
  border-radius: 50%;
  overflow: hidden;
  border: 1px solid #cccccc;
  background: #cccccc;
}
.footerBtn {
  display: flex;
  justify-content: center;
  margin-top: 15px;
}
</style>
