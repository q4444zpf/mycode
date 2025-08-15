import { post, getRequest,  deleteRequest} from '@/utils/axios'
//保存数据
export function addBaoCun(query){
    return post('/st/know-point/add',query)
}
//多条件查询
export function getList(query){
    return getRequest('/st/know-point/getPage',query)
}
//查看
export function getChaKan(id){
    return getRequest('/st/know-point/getById/'+id,id)
}
//删除
export function delShanChu(id){
    return deleteRequest('/st/know-point/delAllByIds/'+id,id)
}
//编辑
export function editBianJi(query){
    return post('/st/know-point/edit',query)
}

//知识点
export function getknowPoints(query){
    return post('/st/know-point/getknowPoints',query)
}