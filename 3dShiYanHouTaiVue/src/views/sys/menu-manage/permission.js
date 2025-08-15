export function get_Permission(code) {
  var body = [
    { 'id': '1', 'title': '查看操作(view)', 'value': 'view', 'sortOrder': 0, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'view', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '2', 'title': '添加操作(add)', 'value': 'add', 'sortOrder': 1, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'add', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '3', 'title': '编辑操作(edit)', 'value': 'edit', 'sortOrder': 2, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'edit', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '4', 'title': '删除操作(delete)', 'value': 'delete', 'sortOrder': 3, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'delete', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '5', 'title': '清空操作(clear)', 'value': 'clear', 'sortOrder': 4, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'clear', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '6', 'title': '启用操作(enable)', 'value': 'enable', 'sortOrder': 5, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'enable', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '7', 'title': '禁用操作(disable)', 'value': 'disable', 'sortOrder': 6, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'disable', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '8', 'title': '搜索操作(search)', 'value': 'search', 'sortOrder': 7, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'search', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '9', 'title': '上传文件(upload)', 'value': 'upload', 'sortOrder': 8, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'upload', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '10', 'title': '导出操作(output)', 'value': 'output', 'sortOrder': 9, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'output', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '11', 'title': '导入操作(input)', 'value': 'input', 'sortOrder': 10, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'input', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '12', 'title': '分配权限(editPerm)', 'value': 'editPerm', 'sortOrder': 11, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'editPerm', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '13', 'title': '设为默认(setDefault)', 'value': 'setDefault', 'sortOrder': 12, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'setDefault', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '14', 'title': '其他操作(other)', 'value': 'other', 'sortOrder': 13, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'other', 'dictLevel': 1, 'parentViewId': '["_"]' },
    { 'id': '15', 'title': '审核（audit）', 'value': 'audit', 'sortOrder': 14, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'shenhe', 'dictLevel': 1, 'parentId': '', 'parentCode': '', 'parentViewId': '["_"]' },
    { 'id': '16', 'title': '撤销审核（cancelAudit）', 'value': 'cancelAudit', 'sortOrder': 15, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'cheshen', 'dictLevel': 1, 'parentId': '', 'parentCode': '', 'parentViewId': '["_"]' },
    { 'id': '17', 'title': '文件下发（release）', 'value': 'release', 'sortOrder': 16, 'status': 0, 'description': '严禁删除', 'dictId': '75388696739713024', 'code': 'xiafa', 'dictLevel': 1, 'parentId': '', 'parentCode': '', 'parentViewId': '["_"]' }]
  return body
}
