import request from '../utils/request'

export function getNoticeList(params) {
  if (params && params.pageNum && params.pageSize) {
    return request({
      url: '/notice/page',
      method: 'get',
      params
    })
  }
  return request({
    url: '/notice/list',
    method: 'get',
    params
  })
}

export function addNotice(data) {
  return request({
    url: '/notice/add',
    method: 'post',
    data
  })
}

export function updateNotice(data) {
  return request({
    url: '/notice/update',
    method: 'put',
    data
  })
}

export function deleteNotice(noticeId) {
  return request({
    url: `/notice/delete/${noticeId}`,
    method: 'delete'
  })
}






