const hasPermission = {
  install(Vue, options) {
    Vue.directive('has', {
      inserted(el, binding, vnode) {
        const permTypes = vnode.context.$route.meta.permTypes
        if (permTypes !== undefined) {
          if (!permTypes.includes(binding.value)) {
            el.parentNode.removeChild(el)
          }
        }
      }
    })
  }
}

export default hasPermission
