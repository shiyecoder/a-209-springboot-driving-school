package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.CourseType;
import com.drivingschool.mapper.CourseTypeMapper;
import com.drivingschool.service.CourseTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseTypeServiceImpl implements CourseTypeService {
    @Autowired
    private CourseTypeMapper courseTypeMapper;

    @Override
    public List<CourseType> getAllCourseTypes() {
        return courseTypeMapper.selectAll();
    }

    @Override
    public PageResult<CourseType> getCourseTypePage(Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<CourseType> records = courseTypeMapper.selectPage(offset, pageSize);
        Long total = (long) courseTypeMapper.count();
        return new PageResult<>(total, records);
    }

    @Override
    public CourseType getCourseTypeById(Integer courseTypeId) {
        return courseTypeMapper.selectById(courseTypeId);
    }

    @Override
    public int addCourseType(CourseType courseType) {
        return courseTypeMapper.insert(courseType);
    }

    @Override
    public int updateCourseType(CourseType courseType) {
        return courseTypeMapper.update(courseType);
    }

    @Override
    public int deleteCourseType(Integer courseTypeId) {
        return courseTypeMapper.delete(courseTypeId);
    }
}






