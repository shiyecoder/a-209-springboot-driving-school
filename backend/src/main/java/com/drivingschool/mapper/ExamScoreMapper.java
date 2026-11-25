package com.drivingschool.mapper;

import com.drivingschool.entity.ExamScore;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ExamScoreMapper {
    ExamScore selectById(@Param("scoreId") Integer scoreId);
    ExamScore selectByExamAndStudent(@Param("examId") Integer examId, @Param("studentId") Integer studentId);
    int insert(ExamScore score);
    int update(ExamScore score);
    List<ExamScore> selectByStudentId(@Param("studentId") Integer studentId);
    List<ExamScore> selectByExamId(@Param("examId") Integer examId);
}









