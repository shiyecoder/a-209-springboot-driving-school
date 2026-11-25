import request from '../utils/request'

export function getProgressesByStudentId(studentId) {
  return request({
    url: `/student-progress/student/${studentId}`,
    method: 'get'
  })
}

export function addProgress(data) {
  return request({
    url: '/student-progress/add',
    method: 'post',
    data
  })
}

export function updateProgress(data) {
  return request({
    url: '/student-progress/update',
    method: 'put',
    data
  })
}









