import request from '../utils/request'

export function getCourseTypeList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/course-type/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/course-type/list',
    method: 'get',
    params
  })
}

export function addCourseType(data) {
  return request({
    url: '/course-type/add',
    method: 'post',
    data
  })
}

export function updateCourseType(data) {
  return request({
    url: '/course-type/update',
    method: 'put',
    data
  })
}

export function deleteCourseType(courseTypeId) {
  return request({
    url: `/course-type/delete/${courseTypeId}`,
    method: 'delete'
  })
}






