import request from '../utils/request'

export function getExamList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/exam/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/exam/list',
    method: 'get',
    params
  })
}

export function addExam(data) {
  return request({
    url: '/exam/add',
    method: 'post',
    data
  })
}

export function updateExam(data) {
  return request({
    url: '/exam/update',
    method: 'put',
    data
  })
}

export function deleteExam(examId) {
  return request({
    url: `/exam/delete/${examId}`,
    method: 'delete'
  })
}

export function registerExam(data) {
  return request({
    url: '/exam/register',
    method: 'post',
    data
  })
}

export function addExamScore(data) {
  return request({
    url: '/exam/score/add',
    method: 'post',
    data
  })
}

export function getScoresByStudentId(studentId) {
  return request({
    url: `/exam/scores/student/${studentId}`,
    method: 'get'
  })
}

export function getScoresByExamId(examId) {
  return request({
    url: `/exam/scores/exam/${examId}`,
    method: 'get'
  })
}

export function getRegistrationsByExamId(examId) {
  return request({
    url: `/exam/registrations/exam/${examId}`,
    method: 'get'
  })
}

export function getRegistrationsByStudentId(studentId) {
  return request({
    url: `/exam/registrations/student/${studentId}`,
    method: 'get'
  })
}

export function updateExamScore(data) {
  return request({
    url: '/exam/score/update',
    method: 'put',
    data
  })
}





