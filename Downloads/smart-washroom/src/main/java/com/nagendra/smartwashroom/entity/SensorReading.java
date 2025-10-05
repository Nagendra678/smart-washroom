package com.nagendra.smartwashroom.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SensorReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long washroomId;
    private LocalDateTime timestamp;
    private boolean occupied;
    private double humidity;
    private double odorLevel;
    private double temperature;

    public SensorReading() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getWashroomId() { return washroomId; }
    public void setWashroomId(Long washroomId) { this.washroomId = washroomId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public double getOdorLevel() { return odorLevel; }
    public void setOdorLevel(double odorLevel) { this.odorLevel = odorLevel; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
}
