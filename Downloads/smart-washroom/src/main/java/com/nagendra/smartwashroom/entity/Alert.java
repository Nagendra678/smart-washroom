package com.nagendra.smartwashroom.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Alert {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long washroomId;
    private String message;
    private LocalDateTime createdAt;

    public Alert() {}
    public Alert(Long washroomId, String message, LocalDateTime createdAt) {
        this.washroomId = washroomId; this.message = message; this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getWashroomId() { return washroomId; }
    public void setWashroomId(Long washroomId) { this.washroomId = washroomId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
