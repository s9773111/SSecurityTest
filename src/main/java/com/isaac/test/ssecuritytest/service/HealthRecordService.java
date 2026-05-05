package com.isaac.test.ssecuritytest.service;

import com.isaac.test.ssecuritytest.entity.HealthRecord;
import com.isaac.test.ssecuritytest.repository.HealthRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// 獲取健康訊息
@Service
public class HealthRecordService {

    @Autowired
    private HealthRecordRepository healthRecordRepository;

    public List<HealthRecord> getHealthRecordsByUsername(String userName) {
        return healthRecordRepository.getHealthRecordsByUsername(userName);
    }
}
