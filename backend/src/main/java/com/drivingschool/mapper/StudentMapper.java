package com.drivingschool.mapper;

import com.drivingschool.entity.Student;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface StudentMapper {
    Student selectById(@Param("studentId") Integer studentId);
    Student selectByUserId(@Param("userId") Integer userId);
    int insert(Student student);
    int update(Student student);
    int delete(@Param("studentId") Integer studentId);
    List<Student> selectAll(@Param("keyword") String keyword, @Param("learningStatus") String learningStatus);
    List<Student> selectPage(@Param("keyword") String keyword, @Param("learningStatus") String learningStatus, 
                              @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count(@Param("keyword") String keyword, @Param("learningStatus") String learningStatus);
    int updateLearningStatus(@Param("studentId") Integer studentId, @Param("learningStatus") String learningStatus);
}






