<template>
  <div>
    <!-- 头部 -->
    <div :class="{'top-menu':TopMenu}" class="topmenu">
      <TopMenu />
      <!-- <tags-view v-if="TopMenu" /> -->
    </div>
    <!-- 中间 -->
    <div :class="classObj" class="app-wrapper">

      <!-- 左侧菜单 -->
      <sidebar class="sidebar-container" />
      <!-- 右侧内容 -->
      <div v-if="device==='mobile'&&sidebar.opened" class="drawer-bg" @click="handleClickOutside" />
      <div :class="{hasTagsView:needTagsView}" class="main-container">
        <!-- 顶部页签 -->
        <div :class="{'fixed-header':fixedHeader}">
          <!-- 页面 -->
          <tags-view v-if="needTagsView" />
        </div>
        <app-main />
      </div>

    </div>
    <!-- 底部 -->
    <!-- <div class="foot">
      <Footer />
    </div> -->
  </div>
</template>

<script>
import { AppMain, TagsView, TopMenu, Sidebar, Footer } from './components'
// import { Sidebar } from './components/Sidebar/SidebarItem'
import ResizeMixin from './mixin/ResizeHandler'
import { mapState } from 'vuex'
export default {
  name: 'Layout',
  components: {
    Footer,
    TagsView,
    TopMenu,
    Sidebar,
    AppMain
  },
  mixins: [ResizeMixin],
  computed: {
    ...mapState({
      sidebar: state => state.app.sidebar,
      device: state => state.app.device,
      showSettings: state => state.settings.showSettings,
      needTagsView: state => state.settings.tagsView,
      fixedHeader: state => state.settings.fixedHeader,
      TopMenu: state => state.app.TopMenu
    }),
    classObj() {
      return {
        // hideSidebar: !this.sidebar.opened,
        openSidebar: this.sidebar.opened,
        withoutAnimation: this.sidebar.withoutAnimation,
        mobile: this.device === 'mobile'
      }
    }
  },
  methods: {
    data() {
      return {}
    },
    handleClickOutside() {
      this.$store.dispatch('app/closeSideBar', { withoutAnimation: false })
    }
  }
}
</script>

<style lang="scss" scoped>
@import '~@/styles/mixin.scss';
@import '~@/styles/variables.scss';
.topmenu{width: 100%;z-index: 700;position: fixed;top: 0px;}
.foot {
  width: 100%;
  z-index: 100;
  // padding: 0 0 0 100px;
  box-sizing: border-box;
  text-align: center;
  margin: 0;
  // background-color: #1c324f;
  color: #fff;
}
.app-wrapper {
  @include clearfix;
  position: relative;
  height: 100%;
  width: 100%;
  text-align: left;
  padding: 95px 0 0 5px;
  // background-color: #f0f2f5;
}

.drawer-bg {
  box-sizing: border-box;
  opacity: 0.3;
  width: 100%;
  top: 0;
  height: 100%;
  z-index: 999;
}

.fixed-header {
  z-index: 9;
  width: calc(100% - 215px) !important;
  transition: width 0.28s;
}

.hideSidebar .fixed-header {
  width: calc(100% - 54px);
}

.mobile .fixed-header {
  width: 100%;
}
.sidebar-container {
  box-sizing: border-box;
  //   float: left;
  position: fixed;
  left: 0px;
  top: 60px;
  //margin: 2px 0 2px 2px;
  width: 210px !important;
  height: calc(100% - 0px) !important;
}

.main-container {
  float: left;
  //float: right;
  width: calc(100% - 205px) !important;
  margin-left: 205px;
  // background-color: #f0f2f5;
}

//   .tags-view-container {
// width: calc(100% - 285px) !important;
// }
/*@media screen and (max-width: 1500px) {
  .app-wrapper {
    top: 40px;
  }
  &.mobile.openSidebar {
    position: fixed;
    top: 40px;
  }
}*/
</style>
