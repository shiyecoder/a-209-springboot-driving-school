import request from '../utils/request'

export function login(data) {
  return request({
    url: '/user/login',
    method: 'post',
    data
  })
}

export function register(data) {
  return request({
    url: '/user/register',
    method: 'post',
    data
  })
}

export function getUserInfo(userId) {
  return request({
    url: `/user/info/${userId}`,
    method: 'get'
  })
}

export function getUserList(params) {
  return request({
    url: '/user/list',
    method: 'get',
    params
  })
}

export function updateUser(data) {
  return request({
    url: '/user/update',
    method: 'put',
    data
  })
}

export function deleteUser(userId) {
  return request({
    url: `/user/delete/${userId}`,
    method: 'delete'
  })
}

export function updateUserStatus(userId, status) {
  return request({
    url: `/user/status/${userId}`,
    method: 'put',
    params: { status }
  })
}









