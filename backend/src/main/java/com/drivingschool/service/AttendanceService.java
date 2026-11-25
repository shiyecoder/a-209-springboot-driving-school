package com.drivingschool.service;

import com.drivingschool.entity.Attendance;
import java.util.List;

public interface AttendanceService {
    Attendance getAttendanceById(Integer attendanceId);
    List<Attendance> getAttendancesByStudentId(Integer studentId);
    List<Attendance> getAttendancesByCoachId(Integer coachId);
    Attendance getAttendanceByAppointmentId(Integer appointmentId);
    List<Attendance> getAllAttendances();
    int addAttendance(Attendance attendance);
    int updateAttendance(Attendance attendance);
}









