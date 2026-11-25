package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.Coach;
import com.drivingschool.service.CoachService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/coach")
public class CoachController {
    @Autowired
    private CoachService coachService;

    @GetMapping("/list")
    public Result<List<Coach>> getCoachList(@RequestParam(required = false) String keyword,
                                            @RequestParam(required = false) String status) {
        List<Coach> list = coachService.getCoachList(keyword, status);
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Coach>> getCoachPage(@RequestParam(required = false) String keyword,
                                                   @RequestParam(required = false) String status,
                                                   @RequestParam(defaultValue = "1") Integer pageNum,
                                                   @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Coach> pageResult = coachService.getCoachPage(keyword, status, pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{coachId}")
    public Result<Coach> getCoachById(@PathVariable Integer coachId) {
        Coach coach = coachService.getCoachById(coachId);
        return Result.success(coach);
    }

    @GetMapping("/user/{userId}")
    public Result<Coach> getCoachByUserId(@PathVariable Integer userId) {
        Coach coach = coachService.getCoachByUserId(userId);
        return Result.success(coach);
    }

    @PostMapping("/add")
    public Result<String> addCoach(@RequestBody Coach coach) {
        try {
            coachService.addCoach(coach);
            return Result.success("添加成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result<String> updateCoach(@RequestBody Coach coach) {
        coachService.updateCoach(coach);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{coachId}")
    public Result<String> deleteCoach(@PathVariable Integer coachId) {
        coachService.deleteCoach(coachId);
        return Result.success("删除成功", null);
    }

    @PutMapping("/certification/{coachId}")
    public Result<String> updateCertificationStatus(@PathVariable Integer coachId,
                                                    @RequestParam String status,
                                                    @RequestParam Integer auditorId) {
        coachService.updateCertificationStatus(coachId, status, auditorId);
        return Result.success("审核成功", null);
    }
}






