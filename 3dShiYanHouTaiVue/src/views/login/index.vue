<template>
  <div class="login-container" :style="note">
    <el-form ref="loginForm" :model="loginForm" class="login-form" autocomplete="on" label-position="left">
      <div class="title-container">
        <div class="title"></div>

      </div>
      <div style="border-radius:5px;">
        <el-form-item prop="username" class="tabitem" style="margin: 0 0 10px 0;">
          <span class="svg-container">
            <svg-icon icon-class="user" style="color: #fff;" />
          </span>
          <el-input ref="username" v-model="loginForm.username" placeholder="用户名" name="username" type="text" tabindex="1" autocomplete="on" />
        </el-form-item>

        <el-tooltip v-model="capsTooltip" content="Caps lock is On" placement="right" manual>
          <el-form-item prop="password" class="tabitem">
            <span class="svg-container">
              <svg-icon icon-class="password" style="color: #fff;" />
            </span>
            <el-input :key="passwordType" ref="password" v-model="loginForm.password" :type="passwordType" placeholder="密码" name="password" tabindex="2" autocomplete="on" @keyup.native="checkCapslock" @blur="capsTooltip = false" @keyup.enter.native="handleLogin" />
            <span class="show-pwd" @click="showPwd">
              <svg-icon :icon-class="passwordType === 'password' ? 'eye' : 'eye-open'" />
            </span>
          </el-form-item>
        </el-tooltip>
      </div>

      <div style="width: 380px; margin-top: -10px; width: 380px; margin-bottom: 15px;">
        <el-checkbox v-model="loginForm.saveLogin" label="自动登录"></el-checkbox>
      </div>

      <el-button :loading="loading" type="primary" style="width:100%;margin-bottom:30px;" @click.native.prevent="handleLogin">登录</el-button>
    </el-form>

  </div>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      note: {
        backgroundImage: 'url(' + require('../../assets/login_bg.jpg') + ')',
        backgroundRepeat: 'no-repeat',
        backgroundSize: '100% 100%',
        marginTop: '0px'
      },
      loginForm: {
        username: '',
        password: '',
        saveLogin: 1
      },
      passwordType: 'password',
      capsTooltip: false,
      loading: false,
      showDialog: false,
      redirect: undefined,
      otherQuery: {}
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        if (sessionStorage.getItem('isReload') === 'false') {
          sessionStorage.setItem('isReload', true)

          // 跳转页面
          //   this.$router.push({
          //     path: '/manager/kanbanguanli/kanban',
          //     query: ''
          //   })
          this.$router.push({
            path: '/manager/shiyan/shiyanguanli',
            query: ''
          })

          return
        }
        // console.log('监听')
        const query = route.query
        if (query) {
          this.redirect = query.redirect
          this.otherQuery = this.getOtherQuery(query)
        }
      },
      immediate: true
    }
  },
  created() {
    // console.log('创建')
  },
  mounted() {
    // console.log('mounted')
    if (this.loginForm.username === '') {
      this.$refs.username.focus()
    } else if (this.loginForm.password === '') {
      this.$refs.password.focus()
    }
  },
  destroyed() {
    // window.removeEventListener('storage', this.afterQRScan)
  },
  methods: {
    checkCapslock({ shiftKey, key } = {}) {
      if (key && key.length === 1) {
        if (
          (shiftKey && key >= 'a' && key <= 'z') ||
          (!shiftKey && key >= 'A' && key <= 'Z')
        ) {
          this.capsTooltip = true
        } else {
          this.capsTooltip = false
        }
      }
      if (key === 'CapsLock' && this.capsTooltip === true) {
        this.capsTooltip = false
      }
    },
    showPwd() {
      if (this.passwordType === 'password') {
        this.passwordType = ''
      } else {
        this.passwordType = 'password'
      }
      this.$nextTick(() => {
        this.$refs.password.focus()
      })
    },
    handleLogin() {
      if (
        this.loginForm.username.trim() === '' ||
        this.loginForm.password.trim() === ''
      ) {
        this.$message.error('用户名或密码不能为空！')
        return
      }
      //   console.log('开始登录！')
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          this.$store
            .dispatch('user/login', this.loginForm)
            .then(e => {
              this.loading = false
              //   console.log('登录成功！')

              sessionStorage.setItem('isReload', 'false')
              location.reload()

              //   // 跳转页面
              //   this.$router.push({
              //     path: '/manager/dashboard/kanbanguanli',
              //     query: ''
              //   })
            })
            .catch(e => {
              //   console.log('登录失败！' + e)
              this.$notify({
                title: '提示',
                message: e,
                type: 'error',
                duration: 2000
              })
              this.loading = false
            })
        } else {
          return false
        }
      })
    },
    getOtherQuery(query) {
      return Object.keys(query).reduce((acc, cur) => {
        if (cur !== 'redirect') {
          acc[cur] = query[cur]
        }
        return acc
      }, {})
    }
  }
}
</script>

<style lang="scss">
//$bg:#283443;
$bg: #072e7a;
$light_gray: #fff;
$cursor: #fff;
// $bg: #072e7a;
// $light_gray: #fff;
// $cursor: #fff;
@supports (-webkit-mask: none) and (not (cater-color: $cursor)) {
  .login-container .el-input input {
    color: $cursor;
  }
}

/* reset element-ui css */
.login-container {
  // background-image: url(/home/loginbg.jpg);
  // background-position: 0px 0px;
  // background-size: 100% 100%;
  // background-repeat: no-repeat;
  .el-input {
    display: inline-block;
    height: 47px;
    width: 85%;

    input {
      background: transparent;
      border: 0px;
      -webkit-appearance: none;
      border-radius: 0px;
      padding: 12px 5px 12px 15px;
      color: $light_gray;
      height: 47px;
      caret-color: $cursor;

      &:-webkit-autofill {
        // box-shadow: 0 0 0px 1000px $bg inset !important;
        box-shadow: 0 0 0px 1000px $bg inset !important;
        -webkit-text-fill-color: $cursor !important;
      }
    }
  }

  .el-form-item {
    border-bottom: 2px solid #2e6ee4;
    // border: 1px solid rgba(255, 255, 255, 0.1);
    // background: rgba(0, 0, 0, 0.1);
    // border-radius: 5px;
    color: #454545;
  }
}
</style>

<style lang="scss" scoped>
$bg: #2d3a4b;
$dark_gray: #889aa4;
$light_gray: #eee;
// $bg: #072e7a;
// $dark_gray: #889aa4;
// $light_gray: #eee;
.login-container {
  min-height: 100%;
  position: relative;
  width: 100%;
  background-color: $bg;
  overflow: hidden;
  padding: 0;

  .login-form {
    position: absolute;
    left: 50%;
    top: 50%;
    margin-left: -190px;
    margin-top: -220px;
    width: 380px;
    height: 440px;
    // border-radius: 35px;
    background-image: url(/home/loginbox.png);
    background-position: 0 0;
    background-size: 100% 100%;
    background-repeat: no-repeat;
    box-sizing: border-box;
    padding: 50px;
    // input {
    //   box-shadow: 0 0 0px 1000px #ccc inset !important;
    //   background-color: #cccccc;
    // }
    .el-input__inner {
      border-radius: 0;
      border: 0;
      padding-left: 0;
      padding-right: 0;
      box-shadow: none !important;
      // border-bottom: 1px solid #ff00ff;
      // vertical-align: middle;
      // background-color: #00ff00 !important;
      // color: #00ff00 !important;
    }
    .el-checkbox__inner {
      border: 1px solid #032349 !important;
    }
    .el-checkbox__input {
      border: 1px solid #032349 !important;
    }
    // .el-button--primary {
    //   color: #ffffff;
    //   background-color: #aaaaaa;
    //   border-color: #aaaaaa;
    // }
    .el-button--text {
      border-color: transparent;
      color: #072e7a;
      background: transparent;
      padding-left: 0;
      padding-right: 0;
    }
  }

  .tips {
    font-size: 14px;
    color: #fff;
    margin-bottom: 10px;

    span {
      &:first-of-type {
        margin-right: 16px;
      }
    }
  }

  .svg-container {
    padding: 6px 5px 6px 15px;
    color: $dark_gray;
    vertical-align: middle;
    width: 30px;
    display: inline-block;
  }

  .title-container {
    position: relative;

    .title {
      font-size: 26px;
      color: #081166;
      margin: 30px auto 40px auto;
      text-align: center;
      font-weight: bold;
    }
  }

  .show-pwd {
    position: absolute;
    right: 10px;
    top: 7px;
    font-size: 16px;
    color: $dark_gray;
    cursor: pointer;
    user-select: none;
  }

  .thirdparty-button {
    position: absolute;
    right: 0;
    bottom: 6px;
  }
  // .tabitem{background-color: #072e7a;}
  .tabitem {
    background-color: rgba($color: #072e7a, $alpha: 0.1);
  }
  @media only screen and (max-width: 470px) {
    .thirdparty-button {
      display: none;
    }
  }
}
@media screen and (max-width: 1500px) {
  // .login-container .login-form {
  //   position: relative;
  //   width: 520px;
  //   max-width: 100%;
  //   padding: 50px 20px 0 120px;
  //   margin: 0 auto;
  //   overflow: hidden;
  // }
}
</style>
