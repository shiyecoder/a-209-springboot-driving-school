import request from '../utils/request'

export function getAppointmentList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/appointment/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/appointment/list',
    method: 'get',
    params
  })
}

export function addAppointment(data) {
  return request({
    url: '/appointment/add',
    method: 'post',
    data
  })
}

export function updateAppointment(data) {
  return request({
    url: '/appointment/update',
    method: 'put',
    data
  })
}

export function cancelAppointment(appointmentId, cancelReason) {
  return request({
    url: `/appointment/cancel/${appointmentId}`,
    method: 'put',
    params: { cancelReason }
  })
}

export function confirmAppointment(appointmentId) {
  return request({
    url: `/appointment/confirm/${appointmentId}`,
    method: 'put'
  })
}






