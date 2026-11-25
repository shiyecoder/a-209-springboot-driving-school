package com.drivingschool.service;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.TrainingField;
import java.util.List;

public interface TrainingFieldService {
    List<TrainingField> getAllFields();
    PageResult<TrainingField> getFieldPage(Integer pageNum, Integer pageSize);
    TrainingField getFieldById(Integer fieldId);
    int addField(TrainingField field);
    int updateField(TrainingField field);
    int deleteField(Integer fieldId);
}






