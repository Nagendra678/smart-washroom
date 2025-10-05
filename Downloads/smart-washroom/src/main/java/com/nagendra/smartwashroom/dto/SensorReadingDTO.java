package com.nagendra.smartwashroom.dto;

public class SensorReadingDTO {
    private Long washroomId;
    private boolean occupied;
    private double humidity;
    private double odorLevel;
    private double temperature;

    public Long getWashroomId() { return washroomId; }
    public void setWashroomId(Long washroomId) { this.washroomId = washroomId; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public double getOdorLevel() { return odorLevel; }
    public void setOdorLevel(double odorLevel) { this.odorLevel = odorLevel; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
}
