package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.CourseType;
import java.util.List;

public interface CourseTypeService {
    List<CourseType> getAllCourseTypes();
    PageResult<CourseType> getCourseTypePage(Integer pageNum, Integer pageSize);
    CourseType getCourseTypeById(Integer courseTypeId);
    int addCourseType(CourseType courseType);
    int updateCourseType(CourseType courseType);
    int deleteCourseType(Integer courseTypeId);
}






