package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Notice {
    private Integer noticeId;
    private String noticeTitle;
    private String noticeContent;
    private String noticeType;
    private Integer publisherId;
    private Date publishTime;
    private String status;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String publisherName;
}









