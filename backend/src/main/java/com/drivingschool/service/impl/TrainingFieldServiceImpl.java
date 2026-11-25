package com.drivingschool.service.impl;

import com.drivingschool.common.PageResult;
import com.drivingschool.entity.TrainingField;
import com.drivingschool.mapper.TrainingFieldMapper;
import com.drivingschool.service.TrainingFieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainingFieldServiceImpl implements TrainingFieldService {
    @Autowired
    private TrainingFieldMapper trainingFieldMapper;

    @Override
    public List<TrainingField> getAllFields() {
        return trainingFieldMapper.selectAll();
    }

    @Override
    public PageResult<TrainingField> getFieldPage(Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        List<TrainingField> records = trainingFieldMapper.selectPage(offset, pageSize);
        Long total = (long) trainingFieldMapper.count();
        return new PageResult<>(total, records);
    }

    @Override
    public TrainingField getFieldById(Integer fieldId) {
        return trainingFieldMapper.selectById(fieldId);
    }

    @Override
    public int addField(TrainingField field) {
        return trainingFieldMapper.insert(field);
    }

    @Override
    public int updateField(TrainingField field) {
        return trainingFieldMapper.update(field);
    }

    @Override
    public int deleteField(Integer fieldId) {
        return trainingFieldMapper.delete(fieldId);
    }
}






