package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Coach {
    private Integer coachId;
    private Integer userId;
    private String coachNumber;
    private Integer gender;
    private Integer age;
    private String certificateNumber;
    private String certificationStatus;
    private Date auditTime;
    private Integer auditorId;
    private Date hireDate;
    private String status;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String username;
    private String realName;
    private String phone;
}









