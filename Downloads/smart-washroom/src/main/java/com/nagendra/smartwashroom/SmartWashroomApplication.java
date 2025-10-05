package com.nagendra.smartwashroom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartWashroomApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartWashroomApplication.class, args);
    }
}
