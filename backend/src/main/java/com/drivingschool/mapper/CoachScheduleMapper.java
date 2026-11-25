package com.drivingschool.mapper;

import com.drivingschool.entity.CoachSchedule;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CoachScheduleMapper {
    CoachSchedule selectById(@Param("scheduleId") Integer scheduleId);
    List<CoachSchedule> selectByCoachId(@Param("coachId") Integer coachId);
    List<CoachSchedule> selectAll(@Param("coachId") Integer coachId, @Param("status") String status);
    int insert(CoachSchedule schedule);
    int update(CoachSchedule schedule);
    int delete(@Param("scheduleId") Integer scheduleId);
}









