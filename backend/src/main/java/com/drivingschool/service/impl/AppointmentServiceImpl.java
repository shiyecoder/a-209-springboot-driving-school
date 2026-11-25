package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Appointment;
import com.drivingschool.mapper.AppointmentMapper;
import com.drivingschool.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;

    @Override
    public List<Appointment> getAppointmentList(Integer studentId, Integer coachId, String status) {
        return appointmentMapper.selectAll(studentId, coachId, status);
    }

    @Override
    public PageResult<Appointment> getAppointmentPage(Integer studentId, Integer coachId, String status, Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<Appointment> records = appointmentMapper.selectPage(studentId, coachId, status, offset, pageSize);
        Long total = (long) appointmentMapper.count(studentId, coachId, status);
        return new PageResult<>(total, records);
    }

    @Override
    public Appointment getAppointmentById(Integer appointmentId) {
        return appointmentMapper.selectById(appointmentId);
    }

    @Override
    public int addAppointment(Appointment appointment) {
        appointment.setAppointmentStatus("待确认");
        return appointmentMapper.insert(appointment);
    }

    @Override
    public int updateAppointment(Appointment appointment) {
        return appointmentMapper.update(appointment);
    }

    @Override
    public int cancelAppointment(Integer appointmentId, String cancelReason) {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(appointmentId);
        appointment.setAppointmentStatus("已取消");
        appointment.setCancelReason(cancelReason);
        return appointmentMapper.update(appointment);
    }

    @Override
    public int confirmAppointment(Integer appointmentId) {
        return appointmentMapper.updateStatus(appointmentId, "已确认");
    }
}






