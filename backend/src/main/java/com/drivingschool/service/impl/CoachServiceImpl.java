package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Coach;
import com.drivingschool.entity.User;
import com.drivingschool.mapper.CoachMapper;
import com.drivingschool.mapper.UserMapper;
import com.drivingschool.service.CoachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import java.util.List;
import java.util.Date;

@Service
public class CoachServiceImpl implements CoachService {
    @Autowired
    private CoachMapper coachMapper;
    
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Coach> getCoachList(String keyword, String status) {
        return coachMapper.selectAll(keyword, status);
    }

    @Override
    public PageResult<Coach> getCoachPage(String keyword, String status, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<Coach> records = coachMapper.selectPage(keyword, status, offset, pageSize);
        Long total = (long) coachMapper.count(keyword, status);
        return new PageResult<>(total, records);
    }

    @Override
    public Coach getCoachById(Integer coachId) {
        return coachMapper.selectById(coachId);
    }

    @Override
    public Coach getCoachByUserId(Integer userId) {
        return coachMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public int addCoach(Coach coach) {
        // 检查手机号是否已存在
        User existUser = userMapper.selectByPhone(coach.getPhone());
        if (existUser != null) {
            throw new RuntimeException("该手机号已被注册");
        }
        
        // 先创建用户账号
        User user = new User();
        user.setRealName(coach.getRealName());
        user.setPhone(coach.getPhone());
        user.setUsername(coach.getPhone());
        user.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));
        user.setRoleId(2); // 教练角色
        user.setStatus(1);
        userMapper.insert(user);
        
        // 设置教练的userId
        coach.setUserId(user.getUserId());
        coach.setHireDate(new Date());
        coach.setCertificationStatus("待审核");
        return coachMapper.insert(coach);
    }

    @Override
    public int updateCoach(Coach coach) {
        return coachMapper.update(coach);
    }

    @Override
    public int deleteCoach(Integer coachId) {
        return coachMapper.delete(coachId);
    }

    @Override
    public int updateCertificationStatus(Integer coachId, String status, Integer auditorId) {
        return coachMapper.updateCertificationStatus(coachId, status, auditorId);
    }
}






