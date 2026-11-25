package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Student {
    private Integer studentId;
    private Integer userId;
    private Integer gender;
    private Integer age;
    private String learningStatus;
    private Date registrationDate;
    private Date graduationDate;
    private String remark;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String username;
    private String realName;
    private String phone;
}









