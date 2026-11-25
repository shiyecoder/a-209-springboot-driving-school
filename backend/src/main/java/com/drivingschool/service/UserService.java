package com.drivingschool.service;

import com.drivingschool.entity.User;
import java.util.List;
import java.util.Map;

public interface UserService {
    Map<String, Object> login(String username, String password);
    User register(User user);
    User getUserById(Integer userId);
    List<User> getUserList(Integer roleId, String keyword);
    int updateUser(User user);
    int deleteUser(Integer userId);
    int updateStatus(Integer userId, Integer status);
    Map<String, Object> getUserInfo(Integer userId);
}




