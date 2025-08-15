
<script>
export default {
  name: 'MenuItem',
  functional: true,
  props: {
    icon: {
      type: String,
      default: ''
    },
    title: {
      type: String,
      default: ''
    }
  },
  render(h, context) {
    // console.log('context:' + JSON.stringify(context.props))
    const { icon, title } = context.props
    const vnodes = []

    // if (icon) {
    //   vnodes.push(<svg-icon icon-class={icon} />)
    // }

    if (title) {
      vnodes.push(
        <span title={title} slot="title">
          {title}
        </span>
      )
    }
    return vnodes
  }
}
</script>
