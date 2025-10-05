package com.nagendra.smartwashroom.repository;

import com.nagendra.smartwashroom.entity.Washroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WashroomRepository extends JpaRepository<Washroom, Long> {
}
