package com.example.synthetic.repository;

import com.example.synthetic.model.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Repository for Monitor entity.
 */
public interface MonitorRepository extends JpaRepository<Monitor, UUID> {
    // Find a monitor by its name
    Monitor findByName(String name);

    // ✅ Check if a monitor with the given name exists
    boolean existsByName(String name);
}
