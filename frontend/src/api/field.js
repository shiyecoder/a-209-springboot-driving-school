import request from '../utils/request'

export function getFieldList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/field/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/field/list',
    method: 'get',
    params
  })
}

export function addField(data) {
  return request({
    url: '/field/add',
    method: 'post',
    data
  })
}

export function updateField(data) {
  return request({
    url: '/field/update',
    method: 'put',
    data
  })
}

export function deleteField(fieldId) {
  return request({
    url: `/field/delete/${fieldId}`,
    method: 'delete'
  })
}






