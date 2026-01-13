package com.example.synthetic.repository;

//package com.example.monitoring.repository;

import com.example.synthetic.model.Execution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * Repository for Execution entity.
 */
public interface ExecutionRepository extends JpaRepository<Execution, UUID> {
    List<Execution> findByMonitorId(UUID monitorId);
}

