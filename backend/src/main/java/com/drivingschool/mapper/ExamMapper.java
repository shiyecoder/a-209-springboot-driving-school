package com.drivingschool.mapper;

import com.drivingschool.entity.Exam;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ExamMapper {
    Exam selectById(@Param("examId") Integer examId);
    int insert(Exam exam);
    int update(Exam exam);
    int delete(@Param("examId") Integer examId);
    List<Exam> selectAll(@Param("courseTypeId") Integer courseTypeId, @Param("status") String status);
    List<Exam> selectPage(@Param("courseTypeId") Integer courseTypeId, @Param("status") String status,
                           @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count(@Param("courseTypeId") Integer courseTypeId, @Param("status") String status);
    int updateRegisteredCount(@Param("examId") Integer examId, @Param("count") Integer count);
}






