package com.drivingschool.mapper;

import com.drivingschool.entity.ExamRegistration;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ExamRegistrationMapper {
    ExamRegistration selectById(@Param("registrationId") Integer registrationId);
    ExamRegistration selectByExamAndStudent(@Param("examId") Integer examId, @Param("studentId") Integer studentId);
    int insert(ExamRegistration registration);
    int update(ExamRegistration registration);
    List<ExamRegistration> selectByStudentId(@Param("studentId") Integer studentId);
    List<ExamRegistration> selectByExamId(@Param("examId") Integer examId);
}









