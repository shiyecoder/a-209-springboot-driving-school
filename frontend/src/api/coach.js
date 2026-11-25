import request from '../utils/request'

export function getCoachList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/coach/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/coach/list',
    method: 'get',
    params
  })
}

export function getCoachById(coachId) {
  return request({
    url: `/coach/${coachId}`,
    method: 'get'
  })
}

export function addCoach(data) {
  return request({
    url: '/coach/add',
    method: 'post',
    data
  })
}

export function updateCoach(data) {
  return request({
    url: '/coach/update',
    method: 'put',
    data
  })
}

export function deleteCoach(coachId) {
  return request({
    url: `/coach/delete/${coachId}`,
    method: 'delete'
  })
}

export function updateCertificationStatus(coachId, status, auditorId) {
  return request({
    url: `/coach/certification/${coachId}`,
    method: 'put',
    params: { status, auditorId }
  })
}

export function getCoachByUserId(userId) {
  return request({
    url: `/coach/user/${userId}`,
    method: 'get'
  })
}





