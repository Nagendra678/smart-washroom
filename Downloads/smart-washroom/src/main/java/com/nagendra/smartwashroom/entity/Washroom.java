package com.nagendra.smartwashroom.entity;

import javax.persistence.*;

@Entity
public class Washroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String location;

    public Washroom() {}
    public Washroom(String name, String location) { this.name = name; this.location = location; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
