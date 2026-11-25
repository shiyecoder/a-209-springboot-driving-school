package com.drivingschool.service.impl;

import com.drivingschool.entity.Attendance;
import com.drivingschool.mapper.AttendanceMapper;
import com.drivingschool.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    @Autowired
    private AttendanceMapper attendanceMapper;

    @Override
    public Attendance getAttendanceById(Integer attendanceId) {
        return attendanceMapper.selectById(attendanceId);
    }

    @Override
    public List<Attendance> getAttendancesByStudentId(Integer studentId) {
        return attendanceMapper.selectByStudentId(studentId);
    }

    @Override
    public List<Attendance> getAttendancesByCoachId(Integer coachId) {
        return attendanceMapper.selectByCoachId(coachId);
    }

    @Override
    public Attendance getAttendanceByAppointmentId(Integer appointmentId) {
        return attendanceMapper.selectByAppointmentId(appointmentId);
    }

    @Override
    public List<Attendance> getAllAttendances() {
        return attendanceMapper.selectAll();
    }

    @Override
    public int addAttendance(Attendance attendance) {
        return attendanceMapper.insert(attendance);
    }

    @Override
    public int updateAttendance(Attendance attendance) {
        return attendanceMapper.update(attendance);
    }
}









