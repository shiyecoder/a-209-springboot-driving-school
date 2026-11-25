package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Exam;
import com.drivingschool.entity.ExamRegistration;
import com.drivingschool.entity.ExamScore;
import com.drivingschool.mapper.ExamMapper;
import com.drivingschool.mapper.ExamRegistrationMapper;
import com.drivingschool.mapper.ExamScoreMapper;
import com.drivingschool.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ExamServiceImpl implements ExamService {
    @Autowired
    private ExamMapper examMapper;
    
    @Autowired
    private ExamRegistrationMapper examRegistrationMapper;
    
    @Autowired
    private ExamScoreMapper examScoreMapper;

    @Override
    public List<Exam> getExamList(Integer courseTypeId, String status) {
        return examMapper.selectAll(courseTypeId, status);
    }

    @Override
    public PageResult<Exam> getExamPage(Integer courseTypeId, String status, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<Exam> records = examMapper.selectPage(courseTypeId, status, offset, pageSize);
        Long total = (long) examMapper.count(courseTypeId, status);
        return new PageResult<>(total, records);
    }

    @Override
    public Exam getExamById(Integer examId) {
        return examMapper.selectById(examId);
    }

    @Override
    public int addExam(Exam exam) {
        return examMapper.insert(exam);
    }

    @Override
    public int updateExam(Exam exam) {
        return examMapper.update(exam);
    }

    @Override
    public int deleteExam(Integer examId) {
        return examMapper.delete(examId);
    }

    @Override
    @Transactional
    public int registerExam(ExamRegistration registration) {
        // 检查是否已报名
        ExamRegistration existing = examRegistrationMapper.selectByExamAndStudent(
            registration.getExamId(), registration.getStudentId());
        if (existing != null) {
            throw new RuntimeException("已经报名该考试");
        }
        
        // 检查考试容量
        Exam exam = examMapper.selectById(registration.getExamId());
        if (exam.getRegisteredCount() >= exam.getMaxCapacity()) {
            throw new RuntimeException("考试名额已满");
        }
        
        registration.setRegistrationStatus("已报名");
        int result = examRegistrationMapper.insert(registration);
        
        // 更新报名人数
        examMapper.updateRegisteredCount(registration.getExamId(), 1);
        
        return result;
    }

    @Override
    public List<ExamRegistration> getRegistrationsByExamId(Integer examId) {
        return examRegistrationMapper.selectByExamId(examId);
    }

    @Override
    public List<ExamRegistration> getRegistrationsByStudentId(Integer studentId) {
        return examRegistrationMapper.selectByStudentId(studentId);
    }

    @Override
    public int addExamScore(ExamScore score) {
        // 自动判断是否通过
        if (score.getScore() != null && score.getScore().doubleValue() >= 90) {
            score.setIsPassed(1);
            score.setPassStatus("已通过");
        } else {
            score.setIsPassed(0);
            score.setPassStatus("未通过");
        }
        return examScoreMapper.insert(score);
    }

    @Override
    public int updateExamScore(ExamScore score) {
        // 自动判断是否通过
        if (score.getScore() != null && score.getScore().doubleValue() >= 90) {
            score.setIsPassed(1);
            score.setPassStatus("已通过");
        } else {
            score.setIsPassed(0);
            score.setPassStatus("未通过");
        }
        return examScoreMapper.update(score);
    }

    @Override
    public List<ExamScore> getScoresByExamId(Integer examId) {
        return examScoreMapper.selectByExamId(examId);
    }

    @Override
    public List<ExamScore> getScoresByStudentId(Integer studentId) {
        return examScoreMapper.selectByStudentId(studentId);
    }
}






