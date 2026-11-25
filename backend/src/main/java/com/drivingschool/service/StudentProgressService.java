package com.drivingschool.service;

import com.drivingschool.entity.StudentProgress;
import java.util.List;

public interface StudentProgressService {
    StudentProgress getProgressById(Integer progressId);
    StudentProgress getProgressByStudentAndCourse(Integer studentId, Integer courseTypeId);
    List<StudentProgress> getProgressesByStudentId(Integer studentId);
    int addProgress(StudentProgress progress);
    int updateProgress(StudentProgress progress);
}









