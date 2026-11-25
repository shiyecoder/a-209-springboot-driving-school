package com.drivingschool.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Integer userId;
    private String username;
    private String password;
    private String phone;
    private String email;
    private String realName;
    private String idCard;
    private Integer roleId;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String roleName;
}









