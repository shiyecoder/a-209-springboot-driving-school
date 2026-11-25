package com.drivingschool.mapper;

import com.drivingschool.entity.Attendance;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AttendanceMapper {
    Attendance selectById(@Param("attendanceId") Integer attendanceId);
    int insert(Attendance attendance);
    int update(Attendance attendance);
    List<Attendance> selectByStudentId(@Param("studentId") Integer studentId);
    List<Attendance> selectByCoachId(@Param("coachId") Integer coachId);
    Attendance selectByAppointmentId(@Param("appointmentId") Integer appointmentId);
    List<Attendance> selectAll();
}









