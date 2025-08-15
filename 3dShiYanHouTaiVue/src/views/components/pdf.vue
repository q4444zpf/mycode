<template>
  <div>
    <div style="height: 0.8rem;"></div>
    <pdf style="width: 90%" :src="Data" :page="currentPage" @num-pages="pageCount=$event" @page-loaded="currentPage=$event" @loaded="loadPdfHandler"></pdf>
    <p class="arrow" style="font-size: 18px">
      <!-- // 上一页 -->
      <span class="turn" style="cursor: pointer;margin-left: 1rem;" :class="{grey: currentPage==1}" @click="changePdfPage(0)">上一页</span>
      {{ currentPage }} / {{ pageCount }}
      <!-- // 下一页 -->
      <span class="turn" :class="{grey: currentPage===pageCount}" style="cursor: pointer;" @click="changePdfPage(1)">下一页</span>
    </p>
  </div>
</template>

<script>
import pdf from 'vue-pdf'
// const animationDuration = 6000
export default {
  components: { pdf },
  props: {
    title: {
      type: String,
      default: ''
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      // default: '768px'
      default: '100%'
    },
    data: {
      type: String,
      required: true
    }
  },

  data() {
    return {
      Data: null,
      currentPage: 1,
      pageCount: 0
    }
  },
  watch: {
    data: {
      deep: true,
      handler(val) {
        this.pageLoad(val)
      }
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.Init()
    })
  },
  methods: {
    // pdf加载时
    loadPdfHandler(e) {
      this.currentPage = 1 // 加载的时候先加载第一页
    },
    // 页面第一次加载
    Init() {
      this.pageLoad(this.data)
    },
    // // 预览pdf
    pageLoad(data) {
      this.Data = pdf.createLoadingTask(data)
    },
    // 改变PDF页码,val传过来区分上一页下一页的值,0上一页,1下一页
    changePdfPage(val) {
      // console.log(val)
      if (val === 0 && this.currentPage > 1) {
        this.currentPage = this.currentPage - 1
        // console.log(this.currentPage)
      }
      if (val === 1 && this.currentPage < this.pageCount) {
        this.currentPage++
        // console.log(this.currentPage)
      }
    }
  }
}
</script>
<style scoped>
.el-form {
  width: 100%;
  padding: 10px 10px 10px 20px;
}
.el-form--label-left .el-form-item__label {
  text-align: right;
}
</style>
