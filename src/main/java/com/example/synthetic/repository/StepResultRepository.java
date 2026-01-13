package com.example.synthetic.repository;

//package com.example.monitoring.repository;

import com.example.synthetic.model.StepResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Repository for StepResult entity.
 */
public interface StepResultRepository extends JpaRepository<StepResult, UUID> {
}

