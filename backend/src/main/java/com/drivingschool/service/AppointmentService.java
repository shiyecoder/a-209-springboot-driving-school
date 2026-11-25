package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Appointment;
import java.util.List;

public interface AppointmentService {
    List<Appointment> getAppointmentList(Integer studentId, Integer coachId, String status);
    PageResult<Appointment> getAppointmentPage(Integer studentId, Integer coachId, String status, Integer pageNum, Integer pageSize);
    Appointment getAppointmentById(Integer appointmentId);
    int addAppointment(Appointment appointment);
    int updateAppointment(Appointment appointment);
    int cancelAppointment(Integer appointmentId, String cancelReason);
    int confirmAppointment(Integer appointmentId);
}






