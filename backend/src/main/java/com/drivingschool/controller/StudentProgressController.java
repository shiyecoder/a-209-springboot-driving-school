package com.drivingschool.controller;

import com.drivingschool.common.Result;
import com.drivingschool.entity.StudentProgress;
import com.drivingschool.service.StudentProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student-progress")
public class StudentProgressController {
    @Autowired
    private StudentProgressService studentProgressService;

    @GetMapping("/{progressId}")
    public Result<StudentProgress> getProgressById(@PathVariable Integer progressId) {
        StudentProgress progress = studentProgressService.getProgressById(progressId);
        return Result.success(progress);
    }

    @GetMapping("/student/{studentId}")
    public Result<List<StudentProgress>> getProgressesByStudentId(@PathVariable Integer studentId) {
        List<StudentProgress> list = studentProgressService.getProgressesByStudentId(studentId);
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result<String> addProgress(@RequestBody StudentProgress progress) {
        studentProgressService.addProgress(progress);
        return Result.success("进度添加成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateProgress(@RequestBody StudentProgress progress) {
        studentProgressService.updateProgress(progress);
        return Result.success("进度更新成功", null);
    }
}









