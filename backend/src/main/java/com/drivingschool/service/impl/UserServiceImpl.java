package com.drivingschool.service.impl;

import com.drivingschool.entity.User;
import com.drivingschool.mapper.UserMapper;
import com.drivingschool.service.UserService;
import com.drivingschool.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Map<String, Object> login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户名不存在");
        }
        String md5Password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!md5Password.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        
        // 生成JWT token
        String token = jwtUtil.generateToken(user.getUserId(), user.getUsername());
        
        Map<String, Object> result = new HashMap<>();
        result.put("user", user);
        result.put("token", token);
        return result;
    }

    @Override
    public User register(User user) {
        User existUser = userMapper.selectByUsername(user.getUsername());
        if (existUser != null) {
            throw new RuntimeException("用户名已存在");
        }
        existUser = userMapper.selectByPhone(user.getPhone());
        if (existUser != null) {
            throw new RuntimeException("手机号已被注册");
        }
        String md5Password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
        user.setPassword(md5Password);
        user.setStatus(1);
        userMapper.insert(user);
        return user;
    }

    @Override
    public User getUserById(Integer userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public List<User> getUserList(Integer roleId, String keyword) {
        return userMapper.selectAll(roleId, keyword);
    }

    @Override
    public int updateUser(User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            String md5Password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
            user.setPassword(md5Password);
        }
        return userMapper.update(user);
    }

    @Override
    public int deleteUser(Integer userId) {
        return userMapper.delete(userId);
    }

    @Override
    public int updateStatus(Integer userId, Integer status) {
        return userMapper.updateStatus(userId, status);
    }

    @Override
    public Map<String, Object> getUserInfo(Integer userId) {
        User user = userMapper.selectById(userId);
        Map<String, Object> map = new HashMap<>();
        map.put("user", user);
        return map;
    }
}




