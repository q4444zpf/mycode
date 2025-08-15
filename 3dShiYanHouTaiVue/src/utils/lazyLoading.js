// export default (url) => () => import(`@/views/${url}.vue`)
export const loadView = (view) => {
  return (resolve) => require([`@/views/${view}.vue`], resolve)
}

