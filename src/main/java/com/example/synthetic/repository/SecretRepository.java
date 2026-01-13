package com.example.synthetic.repository;

//package com.example.monitoring.repository;

import com.example.synthetic.model.Secret;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Repository for Secret entity.
 */
public interface SecretRepository extends JpaRepository<Secret, UUID> {
    Secret findByName(String name);
}

