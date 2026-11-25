package com.drivingschool.service.impl;

import com.drivingschool.entity.Message;
import com.drivingschool.mapper.MessageMapper;
import com.drivingschool.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    private MessageMapper messageMapper;

    @Override
    public Message getMessageById(Integer messageId) {
        return messageMapper.selectById(messageId);
    }

    @Override
    public List<Message> getMessagesByReceiverId(Integer receiverId) {
        return messageMapper.selectByReceiverId(receiverId);
    }

    @Override
    public int addMessage(Message message) {
        return messageMapper.insert(message);
    }

    @Override
    public int markAsRead(Integer messageId) {
        return messageMapper.updateReadStatus(messageId);
    }

    @Override
    public int countUnread(Integer receiverId) {
        return messageMapper.countUnread(receiverId);
    }
}









