import request from '../utils/request'

export function getAttendancesByStudentId(studentId) {
  return request({
    url: `/attendance/student/${studentId}`,
    method: 'get'
  })
}

export function getAttendancesByCoachId(coachId) {
  return request({
    url: `/attendance/coach/${coachId}`,
    method: 'get'
  })
}

export function getAllAttendances() {
  return request({
    url: '/attendance/all',
    method: 'get'
  })
}

export function addAttendance(data) {
  return request({
    url: '/attendance/add',
    method: 'post',
    data
  })
}

export function updateAttendance(data) {
  return request({
    url: '/attendance/update',
    method: 'put',
    data
  })
}









