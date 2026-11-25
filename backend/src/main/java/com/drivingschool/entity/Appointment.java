package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Appointment {
    private Integer appointmentId;
    private Integer studentId;
    private Integer coachId;
    private Integer courseTypeId;
    private Integer fieldId;
    private Date appointmentDate;
    private String startTime;
    private String endTime;
    private String appointmentStatus;
    private String cancelReason;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String studentName;
    private String coachName;
    private String courseName;
    private String fieldName;
}









