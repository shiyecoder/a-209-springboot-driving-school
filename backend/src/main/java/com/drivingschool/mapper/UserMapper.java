package com.drivingschool.mapper;

import com.drivingschool.entity.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {
    User selectByUsername(@Param("username") String username);
    User selectByPhone(@Param("phone") String phone);
    User selectById(@Param("userId") Integer userId);
    int insert(User user);
    int update(User user);
    int delete(@Param("userId") Integer userId);
    List<User> selectAll(@Param("roleId") Integer roleId, @Param("keyword") String keyword);
    int updateStatus(@Param("userId") Integer userId, @Param("status") Integer status);
}









