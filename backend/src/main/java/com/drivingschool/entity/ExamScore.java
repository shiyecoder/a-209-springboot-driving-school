package com.drivingschool.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ExamScore {
    private Integer scoreId;
    private Integer examId;
    private Integer studentId;
    private BigDecimal score;
    private Integer isPassed;
    private String passStatus;
    private Date entryTime;
    private Integer entryPersonId;
    private String remark;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String examName;
    private String studentName;
    private String courseName;
    private Date examDate;
}





