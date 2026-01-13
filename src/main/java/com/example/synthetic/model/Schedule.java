package com.example.synthetic.model;

//package com.example.monitoring.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * Represents the schedule for a synthetic monitor.
 * Uses fixed intervals (e.g., 30s, 1min, 5min) instead of cron expressions.
 */
@Entity
@Table(name = "schedules")
public class Schedule {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String interval;
    // Allowed values: "30s", "1m", "5m", "15m", "30m", "1h"
    // Later Quartz will translate this into trigger frequency.

    @Column
    private Instant startAt; // Optional start time

    @Column
    private Instant endAt; // Optional end time

    @Column
    private Boolean enabled = true;

    @OneToOne
    @JoinColumn(name = "monitor_id", nullable = false)
    private Monitor monitor; // Linked monitor

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column
    private Instant updatedAt;

    // --- Constructors ---
    public Schedule() {}

    public Schedule(String interval, Monitor monitor) {
        this.interval = interval;
        this.monitor = monitor;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getInterval() {
        return interval;
    }

    public void setInterval(String interval) {
        this.interval = interval;
    }

    public Instant getStartAt() {
        return startAt;
    }

    public void setStartAt(Instant startAt) {
        this.startAt = startAt;
    }

    public Instant getEndAt() {
        return endAt;
    }

    public void setEndAt(Instant endAt) {
        this.endAt = endAt;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}

