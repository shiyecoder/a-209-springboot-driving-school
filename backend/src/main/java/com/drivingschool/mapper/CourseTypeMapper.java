package com.drivingschool.mapper;

import com.drivingschool.entity.CourseType;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CourseTypeMapper {
    CourseType selectById(Integer courseTypeId);
    List<CourseType> selectAll();
    List<CourseType> selectPage(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count();
    int insert(CourseType courseType);
    int update(CourseType courseType);
    int delete(Integer courseTypeId);
}






