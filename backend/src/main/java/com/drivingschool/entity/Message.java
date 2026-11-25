package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Message {
    private Integer messageId;
    private Integer receiverId;
    private String messageTitle;
    private String messageContent;
    private String messageType;
    private Integer relatedBusinessId;
    private Integer isRead;
    private Date readTime;
    private Date createTime;
    private Date updateTime;
}









