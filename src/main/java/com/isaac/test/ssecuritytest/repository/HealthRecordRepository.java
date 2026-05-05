package com.isaac.test.ssecuritytest.repository;

import com.isaac.test.ssecuritytest.entity.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HealthRecordRepository extends JpaRepository<HealthRecord, Integer> {

    @Query("SELECT h FROM HealthRecord h where h.username = :username")
    List<HealthRecord> getHealthRecordsByUsername(@Param("username") String username);
}
