package com.drivingschool.controller;

import com.drivingschool.common.PageResult;
import com.drivingschool.common.Result;
import com.drivingschool.entity.Appointment;
import com.drivingschool.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/list")
    public Result<List<Appointment>> getAppointmentList(@RequestParam(required = false) Integer studentId,
                                                        @RequestParam(required = false) Integer coachId,
                                                        @RequestParam(required = false) String status) {
        List<Appointment> list = appointmentService.getAppointmentList(studentId, coachId, status);
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Appointment>> getAppointmentPage(@RequestParam(required = false) Integer studentId,
                                                                @RequestParam(required = false) Integer coachId,
                                                                @RequestParam(required = false) String status,
                                                                @RequestParam(defaultValue = "1") Integer pageNum,
                                                                @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Appointment> pageResult = appointmentService.getAppointmentPage(studentId, coachId, status, pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{appointmentId}")
    public Result<Appointment> getAppointmentById(@PathVariable Integer appointmentId) {
        Appointment appointment = appointmentService.getAppointmentById(appointmentId);
        return Result.success(appointment);
    }

    @PostMapping("/add")
    public Result<String> addAppointment(@RequestBody Appointment appointment) {
        appointmentService.addAppointment(appointment);
        return Result.success("预约成功", null);
    }

    @PutMapping("/update")
    public Result<String> updateAppointment(@RequestBody Appointment appointment) {
        appointmentService.updateAppointment(appointment);
        return Result.success("更新成功", null);
    }

    @PutMapping("/cancel/{appointmentId}")
    public Result<String> cancelAppointment(@PathVariable Integer appointmentId, @RequestParam String cancelReason) {
        appointmentService.cancelAppointment(appointmentId, cancelReason);
        return Result.success("取消成功", null);
    }

    @PutMapping("/confirm/{appointmentId}")
    public Result<String> confirmAppointment(@PathVariable Integer appointmentId) {
        appointmentService.confirmAppointment(appointmentId);
        return Result.success("确认成功", null);
    }
}






