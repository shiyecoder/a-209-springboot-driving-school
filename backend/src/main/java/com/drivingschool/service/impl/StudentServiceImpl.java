package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Student;
import com.drivingschool.entity.User;
import com.drivingschool.mapper.StudentMapper;
import com.drivingschool.mapper.UserMapper;
import com.drivingschool.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import java.util.List;
import java.util.Date;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Student> getStudentList(String keyword, String learningStatus) {
        return studentMapper.selectAll(keyword, learningStatus);
    }

    @Override
    public PageResult<Student> getStudentPage(String keyword, String learningStatus, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<Student> records = studentMapper.selectPage(keyword, learningStatus, offset, pageSize);
        Long total = (long) studentMapper.count(keyword, learningStatus);
        return new PageResult<>(total, records);
    }

    @Override
    public Student getStudentById(Integer studentId) {
        return studentMapper.selectById(studentId);
    }

    @Override
    public Student getStudentByUserId(Integer userId) {
        return studentMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public int addStudent(Student student) {
        // 检查手机号是否已存在
        User existUser = userMapper.selectByPhone(student.getPhone());
        if (existUser != null) {
            throw new RuntimeException("该手机号已被注册");
        }
        
        // 先创建用户账号
        User user = new User();
        user.setRealName(student.getRealName());
        user.setPhone(student.getPhone());
        // 使用手机号作为用户名，默认密码123456
        user.setUsername(student.getPhone());
        user.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));
        user.setRoleId(3); // 学员角色
        user.setStatus(1); // 启用状态
        userMapper.insert(user);
        
        // 设置学员的userId
        student.setUserId(user.getUserId());
        student.setRegistrationDate(new Date());
        return studentMapper.insert(student);
    }

    @Override
    public int updateStudent(Student student) {
        return studentMapper.update(student);
    }

    @Override
    public int deleteStudent(Integer studentId) {
        return studentMapper.delete(studentId);
    }

    @Override
    public int updateLearningStatus(Integer studentId, String learningStatus) {
        return studentMapper.updateLearningStatus(studentId, learningStatus);
    }
}






