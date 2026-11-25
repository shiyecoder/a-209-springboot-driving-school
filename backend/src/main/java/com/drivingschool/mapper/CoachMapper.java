package com.drivingschool.mapper;

import com.drivingschool.entity.Coach;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CoachMapper {
    Coach selectById(@Param("coachId") Integer coachId);
    Coach selectByUserId(@Param("userId") Integer userId);
    int insert(Coach coach);
    int update(Coach coach);
    int delete(@Param("coachId") Integer coachId);
    List<Coach> selectAll(@Param("keyword") String keyword, @Param("status") String status);
    List<Coach> selectPage(@Param("keyword") String keyword, @Param("status") String status, 
                            @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count(@Param("keyword") String keyword, @Param("status") String status);
    int countByCertificationStatus(@Param("certificationStatus") String certificationStatus);
    int updateCertificationStatus(@Param("coachId") Integer coachId, @Param("status") String status, @Param("auditorId") Integer auditorId);
}






