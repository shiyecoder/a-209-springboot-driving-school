package com.drivingschool.mapper;

import com.drivingschool.entity.Appointment;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface AppointmentMapper {
    Appointment selectById(@Param("appointmentId") Integer appointmentId);
    int insert(Appointment appointment);
    int update(Appointment appointment);
    int delete(@Param("appointmentId") Integer appointmentId);
    List<Appointment> selectByStudentId(@Param("studentId") Integer studentId);
    List<Appointment> selectByCoachId(@Param("coachId") Integer coachId);
    List<Appointment> selectAll(@Param("studentId") Integer studentId, @Param("coachId") Integer coachId, @Param("status") String status);
    List<Appointment> selectPage(@Param("studentId") Integer studentId, @Param("coachId") Integer coachId, 
                                  @Param("status") String status, @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count(@Param("studentId") Integer studentId, @Param("coachId") Integer coachId, @Param("status") String status);
    int countToday(@Param("date") String date);
    int updateStatus(@Param("appointmentId") Integer appointmentId, @Param("status") String status);
}






