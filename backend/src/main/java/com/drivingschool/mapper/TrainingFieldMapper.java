package com.drivingschool.mapper;

import com.drivingschool.entity.TrainingField;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface TrainingFieldMapper {
    TrainingField selectById(Integer fieldId);
    List<TrainingField> selectAll();
    List<TrainingField> selectPage(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    int count();
    int insert(TrainingField field);
    int update(TrainingField field);
    int delete(Integer fieldId);
}






