package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Exam;
import com.drivingschool.entity.ExamRegistration;
import com.drivingschool.entity.ExamScore;
import java.util.List;

public interface ExamService {
    List<Exam> getExamList(Integer courseTypeId, String status);
    PageResult<Exam> getExamPage(Integer courseTypeId, String status, Integer pageNum, Integer pageSize);
    Exam getExamById(Integer examId);
    int addExam(Exam exam);
    int updateExam(Exam exam);
    int deleteExam(Integer examId);
    
    // 考试报名
    int registerExam(ExamRegistration registration);
    List<ExamRegistration> getRegistrationsByExamId(Integer examId);
    List<ExamRegistration> getRegistrationsByStudentId(Integer studentId);
    
    // 考试成绩
    int addExamScore(ExamScore score);
    int updateExamScore(ExamScore score);
    List<ExamScore> getScoresByExamId(Integer examId);
    List<ExamScore> getScoresByStudentId(Integer studentId);
}






