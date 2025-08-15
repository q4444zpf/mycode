// 统一请求路径前缀在libs/axios.js中修改
import { post, getRequest, postRequest, deleteRequest, importRequest, putRequest, uploadFileRequestJianCai } from '@/utils/axios'

// 统一请求路径前缀
const base = process.env.VUE_APP_BASE_API

// 文件上传接口
export const uploadFile = base + '/sys/upload/file'

export const zipuploadFile = base + '/st/experiment/inportReviewExcel'

// 音频上传接口
export const voiceFile = base + '/sys/upload/fileVice'

// 视频文件上传
export const ShiPinuploadFile = base + '/sys/upload/ShiPinfile'

export const fileUrl = process.env.VUE_APP_BASE_FILE

export const miniUrl = 'http://36.133.22.58:9001'

// 验证码渲染图片接口
export const drawCodeImage = base + '/sys/common/captcha/draw/'

// 获取菜单
export const getMenuList = base + '/sys/permission/getMenuList'

// 获取数据字典
export const getDictData = base + '/t/dict-data/getByType/'

// Websocket
export const ws = base + '/cpmis/ws'

export const getUserPageList = params => {
  return getRequest('/sys/user/getPage', params)
}

export const getDeliveryPage = params => {
  return getRequest('/sys/user/getDeliveryPage', params)
}

// 获取用户数据 多条件
export const getUserListData = params => {
  return getRequest('/sys/user/getByCondition', params)
}
// 通过用户名搜索
export const searchUserByName = (username, params) => {
  return getRequest('/sys/user/searchByName/' + username, params)
}
// 获取全部用户数据
export const getAllUserData = params => {
  return getRequest('/sys/user/getAll', params)
}
// 通过部门获取全部用户数据
export const getUserByDepartmentId = (id, params) => {
  return getRequest(`/sys/user/getByDepartmentId/${id}`, params)
}
// 添加用户
export const addUser = params => {
  return post('/sys/user/admin/add', params)
}
// 编辑用户
export const editUser = params => {
  return post('/sys/user/admin/edit', params)
}
// 启用用户
export const enableUser = (id, params) => {
  return postRequest(`/sys/user/admin/enable/${id}`, params)
}
// 禁用用户
export const disableUser = (id, params) => {
  return postRequest(`/sys/user/admin/disable/${id}`, params)
}
// 删除用户
export const deleteUser = (ids, params) => {
  return deleteRequest(`/sys/user/delByIds/${ids}`, params)
}
// 导入用户
export const importUserData = params => {
  return importRequest('/sys/user/importData', params)
}
// 重置用户密码
export const resetUserPass = params => {
  return postRequest('/sys/user/resetPass', params)
}

// ------------------------
// -----文件留存---------------------------------------------------------------------
// ---文件夹列表查询
export function FolderisExist(params) {
  return postRequest('/t/folder/isExist', params)
}
// --文件夹菜单
export function FolderShowListMenu(data) {
  // console.log('提交内容：' + JSON.stringify(data))
  return post('/t/folder/ShowListMenu', { name: data })
}
// --文件夹父菜单
export const FolderShowListParent = params => {
  return getRequest('/t/folder/ShowListParent', params)
}
// 添加文件夹
export const addFolder = params => {
  return postRequest('/t/folder/add', params)
}
// 添加文件夹
export function getFolder(id) {
  return getRequest(`/t/folder/get/${id}`, id)
}
// 修改文件夹
export const editFolder = params => {
  return postRequest('/t/folder/edit', params)
}

export const editListFolder = params => {
  return post('/t/folder/editList', params)
}

// 删除文件夹
export const deleteFolder = (ids, params) => {
  return deleteRequest(`/t/folder/delByIds/${ids}`, params)
}

// 文件列表查询
export function FoldergetPage(query) {
  return getRequest('/t/folder/getFilePage', query)
}

// 修改文件
export function FileEdit(query) {
  return post('/t/folder/editList', query)
}

// 获取文件
export function FileGet(ids) {
  return getRequest(`/t/folder/getFile/${ids}`, ids)
}

// ------------------------
// -----部门接口---------------------------------------------------------------------
// 获取一级部门
export const initDepartment = params => {
  return getRequest('/sys/department/getByParentId/0', params)
}
// 加载部门子级数据(根据id)
export const loadDepartment = (id, params) => {
  // console.log('加载部门子级数据:' + id + ',参数：' + params)
  return getRequest(`/sys/department/getByParentId/${id}`, params)
}
// 加载部门子级数据(根据id)
export const initDepartmentById = (id, params) => {
  // console.log('加载部门子级数据:' + id + ',参数：' + params)
  return getRequest(`/sys/department/initDepartmentById/${id}`, params)
}

// 加载部门子级数据（根据code）
export const GetChildCodeban = (code, params) => {
  return getRequest(`/sys/department/GetChildCodeban/${code}`, params)
}
// 加载部门子级数据（根据code）
export const GetChildCodepai = (code, params) => {
  return getRequest(`/sys/department/GetChildCodepai/${code}`, params)
}
// 根据code加载部门子级数据
export const loadDepartmentBycode = (id, params) => {
  return getRequest(`/sys/department/searchcode/${id}`, params)
}

// 根据code,获取精确的部门信息
export const getByCode = (code, params) => {
  return getRequest(`/sys/department/getByCode/${code}`, { code: code })
}

export const searchParentCode = (id, params) => {
  return getRequest(`/sys/department/searchParentCode/${id}`, params)
}
// 添加部门
export const addDepartment = params => {
  return postRequest('/sys/department/add', params)
}
// 编辑部门
export const editDepartment = params => {
  return postRequest('/sys/department/edit', params)
}
// 根据code,获取精确的部门大纲
export const getJstyExaminationOutlineIdByCode = () => {
  return getRequest(`/sys/department/getJstyExaminationOutlineIdByCode`)
}
// 删除部门
export const deleteDepartment = (ids, params) => {
  return deleteRequest(`/sys/department/delByIds/${ids}`, params)
}
// 搜索部门
export const searchDepartment = (departmentCode, params) => {
  return getRequest(`/sys/department/search/${departmentCode}`, params)
}
// 个人中心修改密码
export const changePass = params => {
  return postRequest('/sys/user/modifyPass', params)
}

// ------------------------
// -----角色接口---------------------------------------------------------------------
// 获取全部角色数据
export const getAllRoleList = params => {
  return getRequest('/sys/role/getAllList', params)
}
// 分页获取角色数据
export const getRoleList = params => {
  return getRequest('/sys/role/getAllByPage', params)
}
// 添加角色
export const addRole = params => {
  return postRequest('/sys/role/save', params)
}
// 编辑角色
export const editRole = params => {
  return postRequest('/sys/role/edit', params)
}
// 设为或取消注册角色
export const setDefaultRole = params => {
  return postRequest('/sys/role/setDefault', params)
}

// ------------------------
// -----配角色权限---------------------------------------------------------------------
// 分配角色权限
export const editRolePerm = params => {
  return postRequest('/sys/role/editRolePerm', params)
}
// 分配角色数据权限
export const editRoleDep = params => {
  return postRequest('/sys/role/editRoleDep', params)
}
// 删除角色
export const deleteRole = (ids, params) => {
  return deleteRequest(`/sys/role/delAllByIds/${ids}`, params)
}

// 获取全部权限数据
export const getAllPermissionList = params => {
  return getRequest('/sys/permission/getAllList', params)
}
// 添加权限
export const addPermission = params => {
  return postRequest('/sys/permission/add', params)
}
// 编辑权限
export const editPermission = params => {
  return postRequest('/sys/permission/edit', params)
}
// 删除权限
export const deletePermission = (ids, params) => {
  return deleteRequest(`/sys/permission/delByIds/${ids}`, params)
}
// 搜索权限
export const searchPermission = params => {
  return getRequest('/sys/permission/search', params)
}

// ------------------------
// -----字典---------------------------------------------------------------------
// 获取全部字典
export const getAllDictList = params => {
  return getRequest('/t/dict/getAll', params)
}
// 添加字典
export const addDict = params => {
  return postRequest('/t/dict/add', params)
}
// 编辑字典
export const editDict = params => {
  return postRequest('/t/dict/edit', params)
}
// 删除字典
export const deleteDict = (ids, params) => {
  return deleteRequest(`/t/dict/delByIds/${ids}`, params)
}
// 搜索字典
export const searchDict = params => {
  return getRequest('/t/dict/search', params)
}
// 获取全部字典数据
export const getAllDictDataList = params => {
  return getRequest('/t/dict-data/getByCondition', params)
}
// 添加字典数据
export const addDictData = params => {
  return postRequest('/t/dict-data/add', params)
}
// 编辑字典数据
export const editDictData = params => {
  return postRequest('/t/dict-data/edit', params)
}
// 删除字典数据
export const deleteData = (ids, params) => {
  return deleteRequest(`/t/dict-data/delByIds/${ids}`, params)
}
// 通过类型获取字典数据
export const getDictDataByType = (type, params) => {
  return getRequest(`/t/dict-data/getByType/${type}`, params)
}

// ------------------------
// -----日志---------------------------------------------------------------------
// 分页获取日志数据
export const getLogListData = params => {
  return getRequest('/sys/log/getAllByPage', params)
}
// 删除日志
export const deleteLog = (ids, params) => {
  return deleteRequest(`/sys/log/delByIds/${ids}`, params)
}
// 清空日志
export const deleteAllLog = params => {
  return deleteRequest('/sys/log/delAll', params)
}

// ------------------------
// -----Redis数据---------------------------------------------------------------------
// 分页获取Redis数据
export const getRedisData = params => {
  return getRequest('/sys/redis/getAllByPage', params)
}
// 通过key获取Redis信息
export const getRedisByKey = (key, params) => {
  return getRequest(`/sys/redis/getByKey/${key}`, params)
}
// 获取Redis键值数量
export const getRedisKeySize = params => {
  return getRequest('/sys/redis/getKeySize', params)
}
// 获取Redis内存
export const getRedisMemory = params => {
  return getRequest('/sys/redis/getMemory', params)
}
// 获取Redis信息
export const getRedisInfo = params => {
  return getRequest('/sys/redis/info', params)
}
// 添加编辑Redis
export const saveRedis = params => {
  return postRequest('/sys/redis/save', params)
}
// 删除Redis
export const deleteRedis = params => {
  return deleteRequest('/sys/redis/delByKeys', params)
}
// 清空Redis
export const deleteAllRedis = params => {
  return deleteRequest('/sys/redis/delAll', params)
}

// ------------------------
// -----定时任务---------------------------------------------------------------------

// 分页获取定时任务数据
export const getQuartzListData = params => {
  return getRequest('/sys/quartzJob/getAllByPage', params)
}
// 添加定时任务
export const addQuartz = params => {
  return postRequest('/sys/quartzJob/add', params)
}
// 编辑定时任务
export const editQuartz = params => {
  return postRequest('/sys/quartzJob/edit', params)
}
// 暂停定时任务
export const pauseQuartz = params => {
  return postRequest('/sys/quartzJob/pause', params)
}
// 恢复定时任务
export const resumeQuartz = params => {
  return postRequest('/sys/quartzJob/resume', params)
}
// 删除定时任务
export const deleteQuartz = (ids, params) => {
  return deleteRequest(`/sys/quartzJob/delByIds/${ids}`, params)
}

// ------------------------
// -----消息数据---------------------------------------------------------------------
// 获取个人消息
export const getMyMessage = params => {
  return getRequest('/sys/message/getPage', params)
}

// 分页获取消息数据
export const getMessageData = params => {
  return getRequest('/sys/message/getByCondition', params)
}
// 获取单个消息详情
export const getMessageDataById = (id, params) => {
  return getRequest(`/sys/message/get/${id}`, params)
}
// 添加消息
export const addMessage = params => {
  return postRequest('/sys/message/add', params)
}
// 编辑消息
export const editMessage = params => {
  return postRequest('/sys/message/edit', params)
}
// 删除消息
export const deleteMessage = (ids, params) => {
  return deleteRequest(`/sys/message/delByIds/${ids}`, params)
}
// 分页获取消息推送数据
export const getMessageSendData = params => {
  return getRequest('/sys/messageSend/getByCondition', params)
}
// 编辑发送消息
export const editMessageSend = params => {
  return putRequest('/sys/messageSend/update', params)
}
// 删除发送消息
export const deleteMessageSend = (ids, params) => {
  return deleteRequest(`/sys/messageSend/delByIds/${ids}`, params)
}
// 阅读发送消息
export function readMessageSend(id) {
  return getRequest(`/sys/messageSend/read/${id}`, id)
}

// ------------------------
// -----获取文件数据---------------------------------------------------------------------
// 分页获取文件数据
export const getFileListData = params => {
  return getRequest('/sys/file/getByCondition', params)
}
// 复制文件
export const copyFile = params => {
  return postRequest('/sys/file/copy', params)
}
// 重命名文件
export const renameFile = params => {
  return postRequest('/sys/file/rename', params)
}
// 删除文件
export const deleteFile = (ids, params) => {
  return deleteRequest(`/sys/file/delete/${ids}`, params)
}
// 下载文件
export const aliDownloadFile = (fKey, params) => {
  return getRequest(`/sys/file/ali/download/${fKey}`, params)
}
// 上传文件
export const upFile = params => {
  return postRequest('/sys/upload/fileImage', params)
}
// 用户空间
export const fileUsed = params => {
  return getRequest('/sys/file/fileUsed', params)
}

// 用户空间
export const getFileByPath = params => {
  return getRequest('/t/file/getFileByPath/' + params)
}
// ------------------------
// -----oss配置---------------------------------------------------------------------
// 检查oss配置
export const checkOssSet = params => {
  return getRequest('/sys/setting/oss/check', params)
}
// 获取oss配置
export const getOssSet = (serviceName, params) => {
  return getRequest(`/sys/setting/oss/${serviceName}`, params)
}
// 编辑oss配置
export const editOssSet = params => {
  return postRequest('/sys/setting/oss/set', params)
}

// ------------------------
// -----sms配置---------------------------------------------------------------------
// 获取sms配置
export const getSmsSet = (serviceName, params) => {
  return getRequest(`/sys/setting/sms/${serviceName}`, params)
}
// 获取sms模板code
export const getSmsTemplateCode = (type, params) => {
  return getRequest(`/sys/setting/sms/templateCode/${type}`, params)
}
// 编辑sms配置
export const editSmsSet = params => {
  return postRequest('/sys/setting/sms/set', params)
}

// ------------------------
// -----email配置---------------------------------------------------------------------
// 获取email配置
export const getEmailSet = (serviceName, params) => {
  return getRequest('/sys/setting/email', params)
}
// 编辑email配置
export const editEmailSet = params => {
  return postRequest('/sys/setting/email/set', params)
}
// 获取vaptcha配置
export const getVaptchaSet = params => {
  return getRequest('/sys/setting/vaptcha', params)
}
// 编辑vaptcha配置
export const editVaptchaSet = params => {
  return postRequest('/sys/setting/vaptcha/set', params)
}
// 获取vaptcha配置
export const getOtherSet = params => {
  return getRequest('/sys/setting/other', params)
}
// 编辑other配置
export const editOtherSet = params => {
  return postRequest('/sys/setting/other/set', params)
}
// 查看私密配置
export const seeSecretSet = (settingName, params) => {
  return getRequest(`/sys/setting/seeSecret/${settingName}`, params)
}

// 表格生成
export const generateTable = (name, rowNum, params) => {
  return importRequest(`/sys/generate/table/${name}/${rowNum}`, params)
}
// 树生成
export const generateTree = (name, rowNum, params) => {
  return importRequest(`/sys/generate/tree/${name}/${rowNum}`, params)
}
// 通过实体类生成Vue代码Json数据
export const getEntityData = (path, params) => {
  return getRequest(`/sys/generate/getEntityData/${path}`, params)
}

// base64上传
export const base64Upload = params => {
  return postRequest('/sys/upload/file', params)
}

export function uploadFileJianCai(params) {
  return uploadFileRequestJianCai('/sys/upload/base64JianCai', params)
}
export function uploadFilebase64(params) {
  return postRequest('/sys/upload/base64', params)
}
