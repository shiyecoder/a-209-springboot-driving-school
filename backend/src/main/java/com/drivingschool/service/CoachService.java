package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.Coach;
import java.util.List;

public interface CoachService {
    List<Coach> getCoachList(String keyword, String status);
    PageResult<Coach> getCoachPage(String keyword, String status, Integer pageNum, Integer pageSize);
    Coach getCoachById(Integer coachId);
    Coach getCoachByUserId(Integer userId);
    int addCoach(Coach coach);
    int updateCoach(Coach coach);
    int deleteCoach(Integer coachId);
    int updateCertificationStatus(Integer coachId, String status, Integer auditorId);
}






