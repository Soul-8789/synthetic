package com.example.synthetic.repository;
//package com.example.monitoring.repository;

import com.example.synthetic.model.HttpRequestStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Repository for HttpRequestStep entity.
 */
public interface HttpRequestStepRepository extends JpaRepository<HttpRequestStep, UUID> {
}

