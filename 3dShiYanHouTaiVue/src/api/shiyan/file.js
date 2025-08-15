import { post, getRequest, deleteRequest } from '@/utils/axios'

export function getFileByPath(parme) {
  return  post('/t/file/getFileByPath', parme)
}
