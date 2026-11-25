import request from '../utils/request'

export function getMessagesByReceiverId(receiverId) {
  return request({
    url: `/message/receiver/${receiverId}`,
    method: 'get'
  })
}

export function countUnread(receiverId) {
  return request({
    url: `/message/unread/${receiverId}`,
    method: 'get'
  })
}

export function addMessage(data) {
  return request({
    url: '/message/add',
    method: 'post',
    data
  })
}

export function markAsRead(messageId) {
  return request({
    url: `/message/read/${messageId}`,
    method: 'put'
  })
}









