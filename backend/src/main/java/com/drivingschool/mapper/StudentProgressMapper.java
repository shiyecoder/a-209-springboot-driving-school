package com.drivingschool.mapper;

import com.drivingschool.entity.StudentProgress;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface StudentProgressMapper {
    StudentProgress selectById(Integer progressId);
    StudentProgress selectByStudentAndCourse(@Param("studentId") Integer studentId, @Param("courseTypeId") Integer courseTypeId);
    List<StudentProgress> selectByStudentId(Integer studentId);
    int insert(StudentProgress progress);
    int update(StudentProgress progress);
}









