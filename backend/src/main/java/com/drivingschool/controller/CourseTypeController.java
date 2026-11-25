package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.CourseType;
import com.drivingschool.service.CourseTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/course-type")
public class CourseTypeController {
    @Autowired
    private CourseTypeService courseTypeService;

    @GetMapping("/list")
    public Result<List<CourseType>> getAllCourseTypes() {
        List<CourseType> list = courseTypeService.getAllCourseTypes();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<CourseType>> getCourseTypePage(@RequestParam(defaultValue = "1") Integer pageNum,
                                                              @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<CourseType> pageResult = courseTypeService.getCourseTypePage(pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{courseTypeId}")
    public Result<CourseType> getCourseTypeById(@PathVariable Integer courseTypeId) {
        CourseType courseType = courseTypeService.getCourseTypeById(courseTypeId);
        return Result.success(courseType);
    }

    @PostMapping("/add")
    public Result<String> addCourseType(@RequestBody CourseType courseType) {
        courseTypeService.addCourseType(courseType);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateCourseType(@RequestBody CourseType courseType) {
        courseTypeService.updateCourseType(courseType);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{courseTypeId}")
    public Result<String> deleteCourseType(@PathVariable Integer courseTypeId) {
        courseTypeService.deleteCourseType(courseTypeId);
        return Result.success("删除成功", null);
    }
}






