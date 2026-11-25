package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.TrainingField;
import com.drivingschool.service.TrainingFieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/field")
public class TrainingFieldController {
    @Autowired
    private TrainingFieldService trainingFieldService;

    @GetMapping("/list")
    public Result<List<TrainingField>> getAllFields() {
        List<TrainingField> list = trainingFieldService.getAllFields();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<TrainingField>> getFieldPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<TrainingField> pageResult = trainingFieldService.getFieldPage(pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{fieldId}")
    public Result<TrainingField> getFieldById(@PathVariable Integer fieldId) {
        TrainingField field = trainingFieldService.getFieldById(fieldId);
        return Result.success(field);
    }

    @PostMapping("/add")
    public Result<String> addField(@RequestBody TrainingField field) {
        trainingFieldService.addField(field);
        return Result.success("添加成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateField(@RequestBody TrainingField field) {
        trainingFieldService.updateField(field);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{fieldId}")
    public Result<String> deleteField(@PathVariable Integer fieldId) {
        trainingFieldService.deleteField(fieldId);
        return Result.success("删除成功", null);
    }
}






