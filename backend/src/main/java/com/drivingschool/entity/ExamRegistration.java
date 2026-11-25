package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class ExamRegistration {
    private Integer registrationId;
    private Integer examId;
    private Integer studentId;
    private Date registrationTime;
    private String registrationStatus;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String examName;
    private String studentName;
    private Date examDate;
    private String examLocation;
    private String startTime;
    private String courseName;
    private java.math.BigDecimal score;
    private String passStatus;
}





