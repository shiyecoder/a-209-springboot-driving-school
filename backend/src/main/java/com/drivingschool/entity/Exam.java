package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Exam {
    private Integer examId;
    private String examName;
    private Integer courseTypeId;
    private Date examDate;
    private String startTime;
    private String endTime;
    private String examLocation;
    private Integer maxCapacity;
    private Integer registeredCount;
    private String examStatus;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String courseName;
}









