package com.nagendra.smartwashroom.service;

import com.nagendra.smartwashroom.dto.SensorReadingDTO;
import com.nagendra.smartwashroom.entity.Alert;
import com.nagendra.smartwashroom.entity.SensorReading;
import com.nagendra.smartwashroom.entity.Washroom;
import com.nagendra.smartwashroom.repository.AlertRepository;
import com.nagendra.smartwashroom.repository.SensorReadingRepository;
import com.nagendra.smartwashroom.repository.WashroomRepository;
import com.nagendra.smartwashroom.util.Thresholds;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class WashroomService {

    @Autowired
    private SensorReadingRepository readingRepo;

    @Autowired
    private WashroomRepository washroomRepo;

    @Autowired
    private AlertRepository alertRepo;

    public Washroom createWashroom(Washroom w) {
        return washroomRepo.save(w);
    }

    public SensorReading saveReading(SensorReadingDTO dto) {
        SensorReading r = new SensorReading();
        r.setWashroomId(dto.getWashroomId());
        r.setOccupied(dto.isOccupied());
        r.setHumidity(dto.getHumidity());
        r.setOdorLevel(dto.getOdorLevel());
        r.setTemperature(dto.getTemperature());
        r.setTimestamp(LocalDateTime.now());
        return readingRepo.save(r);
    }

    public List<SensorReading> recentReadings(Long washroomId) {
        return readingRepo.findTop50ByWashroomIdOrderByTimestampDesc(washroomId);
    }

    @Scheduled(fixedRate = 30000)
    public void checkThresholds() {
        List<SensorReading> all = readingRepo.findAll();
        for (SensorReading r : all) {
            if (r.getOdorLevel() > Thresholds.ODOR_THRESHOLD) {
                Alert a = new Alert(r.getWashroomId(),
                        "High odor level: " + r.getOdorLevel(),
                        LocalDateTime.now());
                alertRepo.save(a);
            }
            if (r.getHumidity() > Thresholds.HUMIDITY_THRESHOLD) {
                Alert a = new Alert(r.getWashroomId(),
                        "High humidity: " + r.getHumidity(),
                        LocalDateTime.now());
                alertRepo.save(a);
            }
        }
    }
}
