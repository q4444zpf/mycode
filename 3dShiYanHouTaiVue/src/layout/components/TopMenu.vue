<template>
  <div>
    <el-row class="container">
      <el-col :span="24" class="header">
        <el-col :span="7">
          <img src="/home/logo.png" class="logo">
        </el-col>
        <el-col class="hamburger">
        </el-col>
        <el-col :span="11" class="nav">
        </el-col>
        <el-col :span="4" class="userinfo">
          <el-dropdown style="cursor:pointer" class="avatar-container right-menu-item hover-effect" trigger="click">
            <div class="avatar-wrapper">
              <span style="margin-right:20px">{{ departmentFullTitle }}</span>
              <span>{{ name }}</span>
              <i class="el-icon-caret-bottom" />
            </div>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item>
                <span style="display:block;" @click="dialogVisible = true">修改密码</span>
              </el-dropdown-item>
              <el-dropdown-item>
                <span style="display:block;" @click="logout">退出</span>
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </el-col>
      </el-col>
    </el-row>
    <el-dialog title="修改密码" :visible.sync="dialogVisible" width="440px" append-to-body="true"
      :before-close="handleClose">
      <el-form ref="pwdform" :model="pwdform" label-width="95px" :rules="rules">
        <el-form-item label="原密码" prop="password" style="margin-bottom: 30px;">
          <el-input class="inputbox" v-model="pwdform.password" type="password" placeholder="请输入原密码"></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPass" style="margin-bottom: 30px;">
          <el-input class="inputbox" v-model="pwdform.newPass" type="password" placeholder="请输入新密码"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="newPwdRe">
          <el-input class="inputbox" v-model="pwdform.newPwdRe" type="password" placeholder="请再次输入确认密码"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="telonSubmit" :loading="FormLoading">确 定</el-button>
      </span>
    </el-dialog>
  </div>

</template>

<script>
import { mapGetters } from 'vuex'
import { isExternal } from '@/utils/validate'
import { changePass } from '@/api/sys/index'
import { getuser } from '@/utils/auth' // get token from cookie
import { ws, getMessageSendData } from '@/api/sys/index'
import router from '../../router/index'
import variables from '@/styles/variables.scss'
import logobg from '@/assets/logobg.jpg'
import logo from '@/assets/logo.png'
import path from 'path'

export default {
  components: {},
  data() {
    return {
      logobg: logobg,
      logo: logo,
      /* 导航*/
      activeIndex: '1',
      collapsed: false,
      sysUserName: '',
      sysUserAvatar: '',
      basePath: '/',
      userId: '',
      isAdmin: false,
      select_index: 0,
      routesTop: [],
      menuIndex: 0,
      dialogVisible: false,
      pwdform: {
        passStrength: 1
      },
      FormLoading: false,
      icontu: [
        'iconfont icon-shebeiguanli4',
        'iconfont icon-ren',
        'iconfont icon-shebeiguanli2',
        'iconfont icon-shezhi'
      ],
      rules: {
        password: [{ required: true, message: '请填写原密码', trigger: 'blur' }],
        newPass: [
          { required: true, message: '请填写新密码', trigger: 'blur' },
          {
            pattern: /^(?![a-zA-Z]+$)(?![A-Z0-9]+$)(?![A-Z\W_]+$)(?![a-z0-9]+$)(?![a-z\W_]+$)(?![0-9\W_]+$)[a-zA-Z0-9\W_]{6,16}$/,
            message: '长度为6-16个字符，支持字母、数字及符号组成，不能使用空格'
          }
        ],
        newPwdRe: [
          { required: true, message: '请填写确认密码', trigger: 'blur' },
          {
            pattern: /^(?![a-zA-Z]+$)(?![A-Z0-9]+$)(?![A-Z\W_]+$)(?![a-z0-9]+$)(?![a-z\W_]+$)(?![0-9\W_]+$)[a-zA-Z0-9\W_]{6,16}$/,
            message: '长度为6-16个字符，支持字母、数字及符号组成，不能使用空格'
          }
        ]

      }
    }
  },
  watch: {
    $route: {
      handler: function (route) {
        // console.log('传入：' + JSON.stringify(route.path))
        var patharry = route.path.split('/')
        // console.log('传入：' + patharry[1])
        // return patharry[1];
        //        is-active
        // switch (patharry[1]) {
        //   case 'manager':
        //     this.menuIndex = 0
        //     break
        //   case 'yonghufuwu':
        //     this.menuIndex = 1
        //     break
        //   case 'hujiao':
        //     this.menuIndex = 2
        //     break
        //   case 'jifen':
        //     this.menuIndex = 3
        //     break
        //   case 'xitong':
        //     this.menuIndex = 4
        //     break
        // }

        // }
        // if (this.routes.length > 0) {
        //   for (var i = 0; i < this.routes.length; i++) {
        //     if (this.routes[i].path.indexOf(patharry[1]) > 0) {
        //       console.log('找到当前单元：' + JSON.stringify(this.routes[i]))
        //       break
        //     }
        //   }
        // }
      },
      immediate: true
    }
  },
  computed: {
    ...mapGetters([
      'permission_routes',
      'sidebar',
      'avatar',
      'device',
      'name',
      'department',
      'departmentFullTitle',
      'organizationId'
    ]),
    routes: {
      get() {
        // 加载角色路由
        const routes = this.permission_routes.filter(o => {
          if (o === undefined || o.hidden === undefined) {
            return true
          }
          return !o.hidden
        })
        // 加载第一级路由
        const routes2 = []
        for (var i = 0; i < routes.length; i++) {
          //   console.log('i:' + routes[i].children)
          if (routes[i] !== undefined && routes[i].children !== undefined) {
            routes2.push(routes[i])
          }
        }
        // console.log('返回:' + JSON.stringify(routes2))
        return routes2
      }
    },

    mesCount() {
      return this.$store.state.app.messageCount
    },
    variables() {
      return variables
    }
  },
  stompClient: {
    monitorIntervalTime: 100,
    stompReconnect: true,
    timeout(orgCmd) { }
  },
  mounted() {
    console.log(
      'organizationId:' +
      this.organizationId +
      ',departmentFullTitle:' +
      this.departmentFullTitle
    )
    this.init()
  },
  methods: {
    telonSubmit() {
      this.$refs['pwdform'].validate(valid => {
        if (valid) {
          if (this.pwdform.newPass == this.pwdform.newPwdRe) {
            this.FormLoading = true
            changePass(this.pwdform).then(res => {
              this.FormLoading = false
              if (res.code === 20000) {
                this.$notify({
                  title: '提示',
                  message: '重置密码成功',
                  type: 'success',
                  duration: 2000
                })
                this.dialogVisible = false
              } else {
                this.$notify({
                  title: '提示',
                  message: res.msg,
                  type: 'error',
                  duration: 2000
                })
              }
            })
          } else {
            this.$notify({
              title: '提示',
              message: '两次密码输入不正确',
              type: 'error',
              duration: 2000
            })
          }
        }
      }
      )
    },
    handleClose() {
      this.dialogVisible = false
    },
    // 退出按钮事件
    logout() {
      this.$confirm('您确定要重新登录吗？').then(() => {
        this.logout_router()
      })
    },
    // 执行退出操作
    async logout_router() {
      await this.$store.dispatch('user/logout')
      this.$router.push(`/login?redirect=${this.$route.fullPath}`)
    },
    // 是否当前路由
    resolvePath(route) {
      if (!route) {
        // console.log('path111:' + JSON.stringify(route))
        return ''
      }

      const routePath = route.path
      // console.log('routePath:' + routePath)
      if (isExternal(routePath)) {
        return routePath
      }
      if (isExternal(this.basePath)) {
        return this.basePath
      }
      return path.resolve(this.basePath, routePath)
    },
    init() {
      const userInfo = getuser()
      this.userId = userInfo.id
      // 判断是否管理员
      this.isAdmin =
        userInfo.roles.filter(o => o.name === 'super_admin').length > 0

      //   // 读取未读消息数
      //   getMessageSendData({
      //     userId: this.userId,
      //     status: 0
      //   }).then(res => {
      //     if (res.success) {
      //       this.$store.dispatch('app/setMessageCount', res.data.totalElements)
      //     }
      //   })
      //   // 打开webScoket
      //   this.connectSrv()
    },

    // ----------------------webScoket 开始 -------------------------------------
    onConnected(frame) {
      console.log('连接ws成功: ' + frame)
      // 订阅广播系统通知
      this.$stompClient.subscribe(
        '/topic/subscribe',
        this.responseCallback,
        this.onFailed
      )
      // 订阅点对点 通过用户id指定用户
      this.$stompClient.subscribe(
        '/user/' + this.userId + '/queue/subscribe',
        this.responseCallback,
        this.onFailed
      )
    },
    onFailed(frame) {
      console.log('连接ws失败： ' + JSON.stringify(frame))
    },
    connectSrv() {
      var headers = {}
      this.connetWM(ws, headers, this.onConnected, this.onFailed)
    },
    responseCallback(frame) {
      console.log('收到消息：' + frame.body)
      this.$notify.info({
        title: '消息',
        message: frame.body
      })
      this.$store.dispatch('app/setMessageCount', this.mesCount + 1)
    },
    disconnect() {
      this.disconnetWM()
    },
    // ----------------------webScoket 结束 -------------------------------------

    // -- 查看消息
    ShowMessage(mesCount) {
      router.push({
        path: '/oa',
        query: {}
      })
    },
    // --修改密码
    changePass() {
      router.push({
        path: '/xitong/chongzhimima',
        query: {}
      })
    },
    SelectThis(e) { }
  }
}
</script>

<style scoped>
.logobg {
  width: 100%;
  height: 140px;
  padding: 0px 0 0 75px;
  background-position: top left;
  background-size: 100% 100%;
  background-repeat: no-repeat;
}

.svg-icon {
  width: 35px;
  height: 35px;
  fill: currentColor;
}

.container {
  /* position: absolute;
  top: 140px; */

  width: 100%;
  height: 60px;
}

.container .header {
  height: 60px;
  line-height: 30px;
  color: #fff;
  background-color: #0a2461;
}

.container .header .logo {
  width: 500px;
  height: 60px;
  padding: 0;
}

.container .header .logo img {
  height: 100%;
  float: left;
}


.container .header .nav {
  background-color: transparent;
  text-align: center !important;
  color: #fff;
  margin-left: 30px;
  overflow: hidden;
}

/* .bartu {width: 100%;
  height: 50px;text-align: center;
  line-height: 60px;
}
.bartu span {
  color: fff;
  font-size: 38px;
}
.bartext {
  color: fff;
  text-align: center;
  height: 40px;
  line-height: 40px;
  font-size: 16px;
} */
.el-menu-item {
  width: 140px;
  height: 60px;
  text-align: center;
  color: #ffffff;
  border-right: 1px solid #025446;
}

.el-menu-item:last-of-type {
  border-right: 0px solid #025446;
}

.el-menu--horizontal>.el-menu-item {
  color: #ffffff;
  line-height: 60px;
}

.active-menu {
  background: url(/home/topbarbg.jpg) repeat top left;
  background-position: 0 0px;
  background-size: 100% 100%;
  /* border-bottom: 2px solid #02376b; */
  line-height: 60px;
  /* background-color: #0866c4; */
  color: #fff;
}

.el-menu--horizontal>.el-menu-item:not(.is-disabled):hover {
  background-color: #03513a;
  color: #fff;
  line-height: 60px;
}

.el-menu--horizontal>.el-menu-item:not(.is-disabled):focus {
  background-color: #059e7d;
  line-height: 60px;
  color: #fff;
}

.el-menu--horizontal>.el-menu-item.is-active {
  background: url(/home/topbarbg.jpg) repeat top left;
  background-position: 0 0px;
  background-size: 100% 100%;
  line-height: 60px;
  /* border-bottom: 2px solid #02376b;
  background-color: #0866c4; */
  color: #fff;
}

.container .header .userinfo {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 300px;
  text-align: right;
  padding-right: 20px;
}

.container .header .userinfo .userinfo-inner {
  cursor: pointer;
  color: #fff;
}

.container .header .userinfo .userinfo-inner img {
  width: 40px;
  height: 40px;
  border-radius: 20px;
  margin: 5px 0px 5px 10px;
  float: right;
}

.container .header .logo-collapse-width {
  width: 60px;
}

.container .header .tools {
  padding: 0px 23px;
  width: 14px;
  height: 40px;
  line-height: 40px;
  cursor: pointer;
}

.container .main {
  display: flex;
  /* position: absolute;
  top: 185px; */
  /* bottom: 0px; */
  bottom: 70px;
  overflow: hidden;
}

.container .main aside {
  flex: 0 0 230px;
  width: 230px;
}

.container .main aside .el-menu {
  height: 100%;
}

.container .main aside .collapsed {
  width: 60px;
}

.container .main aside .collapsed .item {
  position: relative;
}

.container .main aside .collapsed .submenu {
  /* position: absolute;
  top: 0px;
  left: 60px; */
  z-index: 99999;
  height: auto;
  display: none;
}

.container .main .menu-collapsed {
  flex: 0 0 60px;
  width: 60px;
}

.container .main .menu-expanded {
  flex: 0 0 230px;
  width: 230px;
}

.container .main .content-container {
  flex: 1;
  overflow-y: scroll;
  padding: 20px;
}

.container .main .content-container .breadcrumb-container .title {
  width: 200px;
  float: left;
  color: #475669;
}

.container .main .content-container .breadcrumb-container .breadcrumb-inner {
  float: right;
}

.container .main .content-container .content-wrapper {
  background-color: #fff;
  box-sizing: border-box;
}

.hamburger {
  width: 30px;
  height: 50px;
  overflow: hidden;
  fill: #1d2b40;
  cursor: pointer;
}

.avatar-container {
  padding-top: 5px;
  color: #fff;
}

.dapingbtn {
  position: absolute;
  right: 150px;
  top: 5px;
  color: #fff;
  font-size: 14px;
  margin: 0;
  padding: 0;
  cursor: pointer;
}

@media screen and (max-width: 1500px) {
  .container .header .logo {
    width: 400px;
  }

  /* .container .header .logo-width {
    width: 300px;
  }
  .container .header .nav {
    line-height: 40px;
    height: 40px;
  }
  .el-menu--horizontal > .el-menu-item {
    font-size: 12px;
    padding: 2px 12px;
    line-height: 40px;
    height: 40px;
  }
  .hamburger {
    height: 40px;
  }
  .container .header {
    line-height: 40px;
    height: 40px;
  }
  .container {
    height: 40px;
  }
  .container .header .logo {
    line-height: 40px;
    height: 40px;
    width: auto;
  }
  .el-menu--horizontal >>> .el-submenu .el-submenu__title{
    height: 40px;
    line-height: 40px;
    font-size: 12px;
    padding: 2px 12px;
  }
  .el-menu--horizontal >>> .el-menu .el-menu-item, .el-menu--horizontal .el-menu .el-submenu__title {
      height: 30px;
    line-height: 30px;
    font-size: 12px;
  }
  .container >>>.header .logo img {
  width: auto;
  height: 40px;
  border-radius: 20px;
  float: right;
} */
}
</style>
