<template>
  <!--  <div :class="{'has-logo':showLogo}" style="position: fixed;top:60px;left: 0px;width: 100%;z-index: 10;height: 100%;"> -->
  <div :class="{ 'has-logo': showLogo }" class="logo_container">
    <logo v-if="showLogo" />
    <el-scrollbar
      wrap-class="scrollbar-wrapper"
      style="width: 100%; height: 100%; padding: 0 0 120px 0"
    >
      <el-menu
        :default-active="activeMenu"
        :background-color="variables.menuBg"
        :text-color="variables.menuText"
        :unique-opened="true"
        :active-text-color="variables.menuActiveText"
        :collapse-transition="false"
        mode="vertical"
      >
        <sidebar-item
          v-for="route in proute.children"
          :key="route.path"
          :item="route"
          v-show="!route.hidden"
          :base-path="proute.path + '/' + route.path"
        />
      </el-menu>
    </el-scrollbar>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Logo from './Logo'
import SidebarItem from './SidebarItem'
import variables from '@/styles/variables.scss'

export default {
  components: { SidebarItem, Logo },
  computed: {
    ...mapGetters(['permission_routes']),
    proute() {
      //   console.log('当前路由：' + JSON.stringify(this.permission_routes))
      const parentName = this.$route.matched[0].name
      //   console.log('当前parentName：' + parentName)

      var parent = []
      for (var i = 0; i < this.permission_routes.length; i++) {
        if (this.permission_routes[i].name === parentName) {
          if (!this.permission_routes[i].hidden) {
            parent = this.permission_routes[i]
            break
          }
          //   console.log('相同')
        }
      }

      //   const parent = this.permission_routes.filter(o => o.name === parentName)
      //   console.log('当前主路由:' + JSON.stringify(parent))
      return parent
    },
    activeMenu() {
      const route = this.$route
      const { meta, path } = route
      // if set path, the sidebar will highlight the path you set
      if (meta.activeMenu) {
        return meta.activeMenu
      }
      return path
    },
    showLogo() {
      //   return true
      return this.$store.state.settings.sidebarLogo
    },
    variables() {
      return variables
    }
  }
}
</script>
<style lang="scss" scoped>
.logo_container {
  position: fixed;
  top: 90px;
  left: 0px;
  width: 100%;
  z-index: 10;
  height: 94%;
}
@media screen and (max-width: 1500px) {
  .logo_container {
    //top:40px;
    top: 90px;
    height: 94%;
  }
}
</style>
