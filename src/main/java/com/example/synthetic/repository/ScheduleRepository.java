package com.example.synthetic.repository;

//package com.example.monitoring.repository;

import com.example.synthetic.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Repository for Schedule entity.
 */
public interface ScheduleRepository extends JpaRepository<Schedule, UUID> {
}

