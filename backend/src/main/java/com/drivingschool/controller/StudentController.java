package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.Student;
import com.drivingschool.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Result<List<Student>> getStudentList(@RequestParam(required = false) String keyword,
                                                 @RequestParam(required = false) String learningStatus) {
        List<Student> list = studentService.getStudentList(keyword, learningStatus);
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Student>> getStudentPage(@RequestParam(required = false) String keyword,
                                                        @RequestParam(required = false) String learningStatus,
                                                        @RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Student> pageResult = studentService.getStudentPage(keyword, learningStatus, pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{studentId}")
    public Result<Student> getStudentById(@PathVariable Integer studentId) {
        Student student = studentService.getStudentById(studentId);
        return Result.success(student);
    }

    @GetMapping("/user/{userId}")
    public Result<Student> getStudentByUserId(@PathVariable Integer userId) {
        Student student = studentService.getStudentByUserId(userId);
        return Result.success(student);
    }

    @PostMapping("/add")
    public Result<String> addStudent(@RequestBody Student student) {
        try {
            studentService.addStudent(student);
            return Result.success("添加成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result<String> updateStudent(@RequestBody Student student) {
        studentService.updateStudent(student);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{studentId}")
    public Result<String> deleteStudent(@PathVariable Integer studentId) {
        studentService.deleteStudent(studentId);
        return Result.success("删除成功", null);
    }

    @PutMapping("/status/{studentId}")
    public Result<String> updateLearningStatus(@PathVariable Integer studentId, @RequestParam String learningStatus) {
        studentService.updateLearningStatus(studentId, learningStatus);
        return Result.success("状态更新成功", null);
    }
}






