package com.drivingschool.controller;

import com.drivingschool.common.Result;
import com.drivingschool.entity.Message;
import com.drivingschool.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @GetMapping("/{messageId}")
    public Result<Message> getMessageById(@PathVariable Integer messageId) {
        Message message = messageService.getMessageById(messageId);
        return Result.success(message);
    }

    @GetMapping("/receiver/{receiverId}")
    public Result<List<Message>> getMessagesByReceiverId(@PathVariable Integer receiverId) {
        List<Message> list = messageService.getMessagesByReceiverId(receiverId);
        return Result.success(list);
    }

    @GetMapping("/unread/{receiverId}")
    public Result<Integer> countUnread(@PathVariable Integer receiverId) {
        int count = messageService.countUnread(receiverId);
        return Result.success(count);
    }

    @PostMapping("/add")
    public Result<String> addMessage(@RequestBody Message message) {
        messageService.addMessage(message);
        return Result.success("消息发送成功", null);
    }

    @PutMapping("/read/{messageId}")
    public Result<String> markAsRead(@PathVariable Integer messageId) {
        messageService.markAsRead(messageId);
        return Result.success("已标记为已读", null);
    }
}









