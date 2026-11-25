package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class CoachSchedule {
    private Integer scheduleId;
    private Integer coachId;
    private Integer courseTypeId;
    private Integer fieldId;
    private Date scheduleDate;
    private String startTime;
    private String endTime;
    private String status;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String coachName;
    private String courseName;
    private String fieldName;
}









