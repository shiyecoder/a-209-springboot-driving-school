package com.drivingschool.controller;

import com.drivingschool.common.Result;
import com.drivingschool.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {
    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/dashboard")
    public Result<Map<String, Object>> getDashboardStatistics() {
        Map<String, Object> data = statisticsService.getDashboardStatistics();
        return Result.success(data);
    }
}




