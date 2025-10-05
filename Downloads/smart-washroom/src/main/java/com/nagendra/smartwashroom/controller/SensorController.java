package com.nagendra.smartwashroom.controller;

import com.nagendra.smartwashroom.dto.SensorReadingDTO;
import com.nagendra.smartwashroom.entity.Alert;
import com.nagendra.smartwashroom.entity.SensorReading;
import com.nagendra.smartwashroom.entity.Washroom;
import com.nagendra.smartwashroom.service.AlertService;
import com.nagendra.smartwashroom.service.WashroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SensorController {

    @Autowired
    private WashroomService washroomService;

    @Autowired
    private AlertService alertService;

    @PostMapping("/washrooms")
    public ResponseEntity<Washroom> createWashroom(@RequestBody Washroom w) {
        return ResponseEntity.ok(washroomService.createWashroom(w));
    }

    @PostMapping("/readings")
    public ResponseEntity<SensorReading> postReading(@RequestBody SensorReadingDTO dto) {
        SensorReading saved = washroomService.saveReading(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/readings/{washroomId}")
    public ResponseEntity<List<SensorReading>> recent(@PathVariable Long washroomId) {
        return ResponseEntity.ok(washroomService.recentReadings(washroomId));
    }

    @GetMapping("/alerts")
    public ResponseEntity<List<Alert>> alerts() {
        return ResponseEntity.ok(alertService.allAlerts());
    }
}
