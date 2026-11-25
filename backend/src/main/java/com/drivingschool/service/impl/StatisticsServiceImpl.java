package com.drivingschool.service.impl;

import com.drivingschool.mapper.StudentMapper;
import com.drivingschool.mapper.CoachMapper;
import com.drivingschool.mapper.AppointmentMapper;
import com.drivingschool.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Service
public class StatisticsServiceImpl implements StatisticsService {
    @Autowired
    private StudentMapper studentMapper;
    
    @Autowired
    private CoachMapper coachMapper;
    
    @Autowired
    private AppointmentMapper appointmentMapper;

    @Override
    public Map<String, Object> getDashboardStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        // 学员总数
        Integer totalStudents = studentMapper.count(null, null);
        result.put("totalStudents", totalStudents != null ? totalStudents : 0);
        
        // 教练总数
        Integer totalCoaches = coachMapper.count(null, null);
        result.put("totalCoaches", totalCoaches != null ? totalCoaches : 0);
        
        // 今日预约数
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Integer todayAppointments = appointmentMapper.countToday(today);
        result.put("todayAppointments", todayAppointments != null ? todayAppointments : 0);
        
        // 待审核教练数（审核状态为"待审核"）
        Integer pendingCoaches = coachMapper.countByCertificationStatus("待审核");
        result.put("pendingCoaches", pendingCoaches != null ? pendingCoaches : 0);
        
        return result;
    }
}

