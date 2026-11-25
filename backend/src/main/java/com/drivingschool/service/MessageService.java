package com.drivingschool.service;

import com.drivingschool.entity.Message;
import java.util.List;

public interface MessageService {
    Message getMessageById(Integer messageId);
    List<Message> getMessagesByReceiverId(Integer receiverId);
    int addMessage(Message message);
    int markAsRead(Integer messageId);
    int countUnread(Integer receiverId);
}









