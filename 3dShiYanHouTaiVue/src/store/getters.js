const getters = {
  sidebar: state => state.app.sidebar,
  size: state => state.app.size,
  device: state => state.app.device,
  visitedViews: state => state.tagsView.visitedViews,
  cachedViews: state => state.tagsView.cachedViews,
  // token
  token: state => state.user.token,
  // 头像
  avatar: state => state.user.avatar,
  // 用户id
  id: state => state.user.id,
  // 用户名称
  name: state => state.user.name,
  // 单位名称
  department: state => state.user.department,
  // 单位完整名称
  departmentFullTitle: state => state.user.departmentFullTitle,
  // 单位编号
  departmentCode: state => state.user.departmentCode,
  // 单位id
  departmentId: state => state.user.departmentId,
  // 部门节点等级
  departmentLevel: state => state.user.departmentLevel,
  // 部门类型
  departmentType: state => state.user.departmentType,
  // 描述
  introduction: state => state.user.introduction,
  // 当前用户角色
  roles: state => state.user.roles,
  // 角色名称
  roleName: state => state.user.roleName,
  // 菜单权限（暂不在此使用）
  permission_routes: state => state.permission.routes,
  errorLogs: state => state.errorLog.logs,
  // 当前用户所属机构
  organizationId: state => state.user.organizationId

}
export default getters
