<template>
  <div class="message-con" @click="showMessage">
    <el-tooltip :value="value>0" :manual="true" effect="dark" :content="value > 0 ? '有' + value + '条未读消息' : '无未读消息'" placement="bottom">
      <el-badge class="item" :value="value">
        <span style="color:#fff"></span>
        <svg-icon icon-class="jingshi" style="font-size:24px" />
      </el-badge>
    </el-tooltip>
  </div>
</template>

<script>
export default {
  name: 'MessageTip',
  props: {
    value: {
      type: Number,
      default: 0
    }
  },
  methods: {
    showMessage() {
      this.$emit('showMessage', this.value)
    }
  }
}
</script>
<style lang="scss" scoped>
.message-con {
  display: inline-block;
  width: 30px;
  padding: 0px 0;
  text-align: center;
  cursor: pointer;
  ::v-deep .el-badge {
    height: 30px;
    line-height: 30px;
  }
}
</style>
