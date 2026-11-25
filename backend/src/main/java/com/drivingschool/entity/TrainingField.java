package com.drivingschool.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class TrainingField {
    private Integer fieldId;
    private String fieldName;
    private String fieldAddress;
    private BigDecimal fieldArea;
    private Integer capacity;
    private String status;
    private Date createTime;
    private Date updateTime;
}









