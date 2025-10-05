package com.nagendra.smartwashroom.repository;

import com.nagendra.smartwashroom.entity.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {
    List<SensorReading> findTop50ByWashroomIdOrderByTimestampDesc(Long washroomId);
}
