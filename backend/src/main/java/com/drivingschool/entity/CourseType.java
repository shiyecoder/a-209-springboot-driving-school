package com.drivingschool.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class CourseType {
    private Integer courseTypeId;
    private String courseName;
    private String courseDescription;
    private BigDecimal courseDuration;
    private Integer sortOrder;
    private Integer status;
    private Date createTime;
    private Date updateTime;
}









