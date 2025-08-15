import { post, getRequest,  deleteRequest} from '@/utils/axios'
//创建
export function addChuangJian(query){
	return  post('/st/achievement-pro/add',query)
}
//查询
export function getList(query){
	return getRequest('/st/achievement-pro/getPage',query)
}
//查看
export function getChaKan(id){
    return  getRequest('/st/achievement-pro/getById/' + id, id)
}
//编辑
export function editBianJi(query){
	return post('/st/achievement-pro/edit',query)
}
//删除
export function delShanChu(id){
	return deleteRequest('/st/achievement-pro/delAllByIds/' + id, id)
}