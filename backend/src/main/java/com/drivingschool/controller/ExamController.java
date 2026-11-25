package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.Exam;
import com.drivingschool.entity.ExamRegistration;
import com.drivingschool.entity.ExamScore;
import com.drivingschool.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/exam")
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping("/list")
    public Result<List<Exam>> getExamList(@RequestParam(required = false) Integer courseTypeId,
                                          @RequestParam(required = false) String status) {
        List<Exam> list = examService.getExamList(courseTypeId, status);
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Exam>> getExamPage(@RequestParam(required = false) Integer courseTypeId,
                                                 @RequestParam(required = false) String status,
                                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Exam> pageResult = examService.getExamPage(courseTypeId, status, pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{examId}")
    public Result<Exam> getExamById(@PathVariable Integer examId) {
        Exam exam = examService.getExamById(examId);
        return Result.success(exam);
    }

    @PostMapping("/add")
    public Result<String> addExam(@RequestBody Exam exam) {
        examService.addExam(exam);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateExam(@RequestBody Exam exam) {
        examService.updateExam(exam);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{examId}")
    public Result<String> deleteExam(@PathVariable Integer examId) {
        examService.deleteExam(examId);
        return Result.success("删除成功", null);
    }

    // 考试报名相关
    @PostMapping("/register")
    public Result<String> registerExam(@RequestBody ExamRegistration registration) {
        try {
            examService.registerExam(registration);
            return Result.success("报名成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/registrations/exam/{examId}")
    public Result<List<ExamRegistration>> getRegistrationsByExamId(@PathVariable Integer examId) {
        List<ExamRegistration> list = examService.getRegistrationsByExamId(examId);
        return Result.success(list);
    }

    @GetMapping("/registrations/student/{studentId}")
    public Result<List<ExamRegistration>> getRegistrationsByStudentId(@PathVariable Integer studentId) {
        List<ExamRegistration> list = examService.getRegistrationsByStudentId(studentId);
        return Result.success(list);
    }

    // 考试成绩相关
    @PostMapping("/score/add")
    public Result<String> addExamScore(@RequestBody ExamScore score) {
        examService.addExamScore(score);
        return Result.success("成绩录入成功", null);
    }

    @PutMapping("/score/update")
    public Result<String> updateExamScore(@RequestBody ExamScore score) {
        examService.updateExamScore(score);
        return Result.success("成绩更新成功", null);
    }

    @GetMapping("/scores/exam/{examId}")
    public Result<List<ExamScore>> getScoresByExamId(@PathVariable Integer examId) {
        List<ExamScore> list = examService.getScoresByExamId(examId);
        return Result.success(list);
    }

    @GetMapping("/scores/student/{studentId}")
    public Result<List<ExamScore>> getScoresByStudentId(@PathVariable Integer studentId) {
        List<ExamScore> list = examService.getScoresByStudentId(studentId);
        return Result.success(list);
    }
}






