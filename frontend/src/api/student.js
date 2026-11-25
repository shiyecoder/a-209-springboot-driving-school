import request from '../utils/request'

export function getStudentList(params) {
  // 如果有分页参数，使用分页接口
  if (params.pageNum && params.pageSize) {
    return request({
      url: '/student/page',
      method: 'get',
      params
    })
  }
  // 否则使用列表接口
  return request({
    url: '/student/list',
    method: 'get',
    params
  })
}

export function getStudentById(studentId) {
  return request({
    url: `/student/${studentId}`,
    method: 'get'
  })
}

export function addStudent(data) {
  return request({
    url: '/student/add',
    method: 'post',
    data
  })
}

export function updateStudent(data) {
  return request({
    url: '/student/update',
    method: 'put',
    data
  })
}

export function deleteStudent(studentId) {
  return request({
    url: `/student/delete/${studentId}`,
    method: 'delete'
  })
}

export function updateLearningStatus(studentId, learningStatus) {
  return request({
    url: `/student/status/${studentId}`,
    method: 'put',
    params: { learningStatus }
  })
}

export function getStudentByUserId(userId) {
  return request({
    url: `/student/user/${userId}`,
    method: 'get'
  })
}





