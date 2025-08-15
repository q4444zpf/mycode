import { post, getRequest,  deleteRequest} from '@/utils/axios'

//保存数据
export function addBaoCun(query){
    return post('/st/subject/add',query)
}
//多条件查询
export function getList(query){
    return getRequest('/st/subject/getPage',query)
}
//查看
export function  getChaKan(id){
    return getRequest('/st/subject/getById/'+id,id)
}
//删除
export function delShanChu(id){
    return deleteRequest('/st/subject/delAllByIds/'+id,id)
}
//编辑
export function editBianJi(query){
    return post('/st/subject/edit',query)
}