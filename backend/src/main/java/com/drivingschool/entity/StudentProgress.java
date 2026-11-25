package com.drivingschool.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class StudentProgress {
    private Integer progressId;
    private Integer studentId;
    private Integer courseTypeId;
    private BigDecimal learningProgress;
    private BigDecimal learningHours;
    private Date lastUpdateTime;
    
    // 关联字段
    private String studentName;
    private String courseName;
}









