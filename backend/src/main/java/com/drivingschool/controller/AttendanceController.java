package com.drivingschool.controller;

import com.drivingschool.common.Result;
import com.drivingschool.entity.Attendance;
import com.drivingschool.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    @Autowired
    private AttendanceService attendanceService;

    @GetMapping("/{attendanceId}")
    public Result<Attendance> getAttendanceById(@PathVariable Integer attendanceId) {
        Attendance attendance = attendanceService.getAttendanceById(attendanceId);
        return Result.success(attendance);
    }

    @GetMapping("/student/{studentId}")
    public Result<List<Attendance>> getAttendancesByStudentId(@PathVariable Integer studentId) {
        List<Attendance> list = attendanceService.getAttendancesByStudentId(studentId);
        return Result.success(list);
    }

    @GetMapping("/coach/{coachId}")
    public Result<List<Attendance>> getAttendancesByCoachId(@PathVariable Integer coachId) {
        List<Attendance> list = attendanceService.getAttendancesByCoachId(coachId);
        return Result.success(list);
    }

    @GetMapping("/all")
    public Result<List<Attendance>> getAllAttendances() {
        List<Attendance> list = attendanceService.getAllAttendances();
        return Result.success(list);
    }

    @GetMapping("/appointment/{appointmentId}")
    public Result<Attendance> getAttendanceByAppointmentId(@PathVariable Integer appointmentId) {
        Attendance attendance = attendanceService.getAttendanceByAppointmentId(appointmentId);
        return Result.success(attendance);
    }

    @PostMapping("/add")
    public Result<String> addAttendance(@RequestBody Attendance attendance) {
        attendanceService.addAttendance(attendance);
        return Result.success("考勤记录添加成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateAttendance(@RequestBody Attendance attendance) {
        attendanceService.updateAttendance(attendance);
        return Result.success("考勤记录更新成功", null);
    }
}









