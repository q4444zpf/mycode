<template>
  <div>
    <div :class="{'top-menu':TopMenu}" style="width: 100%;z-index: 10;">
      <TopMenu />
      <tags-view v-if="TopMenu" />
    </div>
    <div :class="classObj" class="app-wrapper">
      <app-main />
    </div>
      <div class="foot">
         <Footer />
      </div>
  </div>
</template>

<script>
import { AppMain, TagsView, TopMenu, Sidebar, Footer } from './components'
import ResizeMixin from './mixin/ResizeHandler'
import { mapState } from 'vuex'
export default {
  name: 'MainIndex',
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
        hideSidebar: !this.sidebar.opened,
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
.foot{ width: 100%;z-index: 10000;background-color: #1c324f;color: #fff;
}
// .foot{ width: 100%;z-index: 10000;padding: 0px;box-sizing: border-box;text-align: center;margin: 0;
//   height: 60px;background-color: #1c324f;color: #fff;
// }
.app-wrapper {
  @include clearfix;
  // position: relative;
  height: 100%;
  width: 100%;
    padding: 5px 0 0 0;
  // top: 185px;
// bottom: 70px;
  &.mobile.openSidebar {
    position: fixed;
    top: 185px;
  }
}

.drawer-bg {
  background: #000;
  opacity: 0.3;
  width: 100%;
  top: 0;
  height: 100%;
  position: absolute;
  z-index: 999;
}

.fixed-header {
  position: fixed;
  top: 185px;
  right: 0;
  z-index: 9;
  width: calc(100% - #{$sideBarWidth});
  transition: width 0.28s;
}

.hideSidebar .fixed-header {
  width: calc(100% - 54px);
  position: fixed;
  top: 185px;
}

.mobile .fixed-header {
  width: 100%;
  position: fixed;
  top: 185px;
}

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
