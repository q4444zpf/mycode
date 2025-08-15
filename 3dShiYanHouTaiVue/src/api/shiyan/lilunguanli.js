import { post, getRequest,  deleteRequest} from '@/utils/axios'
//保存数据
export function addBaoCun(query){
    return post('/st/theory/add',query)
}
//多条件查询
export function getList(query){
    return getRequest('/st/theory/getPage',query)
}
//查看
export function getChaKan(id){
    return getRequest('/st/theory/getById/'+id,id)
}
//编辑
export function editBianJi(query){
    return post('/st/theory/edit',query)
}
//删除
export function delShanChu(id){
    return deleteRequest('/st/theory/delAllByIds/'+id,id)
}