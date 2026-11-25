package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getStudentList(String keyword, String learningStatus);
    PageResult<Student> getStudentPage(String keyword, String learningStatus, Integer pageNum, Integer pageSize);
    Student getStudentById(Integer studentId);
    Student getStudentByUserId(Integer userId);
    int addStudent(Student student);
    int updateStudent(Student student);
    int deleteStudent(Integer studentId);
    int updateLearningStatus(Integer studentId, String learningStatus);
}






