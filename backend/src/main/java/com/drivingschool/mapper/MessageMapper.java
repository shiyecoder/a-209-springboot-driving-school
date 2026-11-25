package com.drivingschool.mapper;

import com.drivingschool.entity.Message;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface MessageMapper {
    Message selectById(Integer messageId);
    List<Message> selectByReceiverId(@Param("receiverId") Integer receiverId);
    int insert(Message message);
    int update(Message message);
    int updateReadStatus(@Param("messageId") Integer messageId);
    int countUnread(@Param("receiverId") Integer receiverId);
}









