package com.drivingschool.service.impl;

import com.drivingschool.entity.StudentProgress;
import com.drivingschool.mapper.StudentProgressMapper;
import com.drivingschool.service.StudentProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentProgressServiceImpl implements StudentProgressService {
    @Autowired
    private StudentProgressMapper studentProgressMapper;

    @Override
    public StudentProgress getProgressById(Integer progressId) {
        return studentProgressMapper.selectById(progressId);
    }

    @Override
    public StudentProgress getProgressByStudentAndCourse(Integer studentId, Integer courseTypeId) {
        return studentProgressMapper.selectByStudentAndCourse(studentId, courseTypeId);
    }

    @Override
    public List<StudentProgress> getProgressesByStudentId(Integer studentId) {
        return studentProgressMapper.selectByStudentId(studentId);
    }

    @Override
    public int addProgress(StudentProgress progress) {
        return studentProgressMapper.insert(progress);
    }

    @Override
    public int updateProgress(StudentProgress progress) {
        return studentProgressMapper.update(progress);
    }
}









