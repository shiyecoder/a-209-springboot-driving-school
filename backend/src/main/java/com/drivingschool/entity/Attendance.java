package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Attendance {
    private Integer attendanceId;
    private Integer appointmentId;
    private Integer studentId;
    private Integer coachId;
    private Date attendanceDate;
    private String attendanceStatus;
    private Date checkInTime;
    private Date checkOutTime;
    private String remark;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String studentName;
    private String coachName;
}









