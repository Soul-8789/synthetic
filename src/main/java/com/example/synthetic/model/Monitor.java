package com.example.synthetic.model;

//package com.example.monitoring.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Represents a synthetic monitor definition.
 * A monitor can be single-step or multi-step, and has a schedule.
 */
@Entity
@Table(name = "monitors")
public class Monitor {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name; // Friendly name for the monitor

    @Column(nullable = false)
    private String type; // SINGLE or MULTI

    @Column
    private Boolean enabled = true;

    @Column
    private Integer timeoutMs; // Global timeout for the monitor run

    @Column
    private Integer retryCount; // Global retry attempts

    @Column
    private Boolean stopOnFail = true; // Stop multi-step execution if one fails

    @OneToMany(mappedBy = "monitor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HttpRequestStep> steps; // Steps belonging to this monitor

    @OneToOne(mappedBy = "monitor", cascade = CascadeType.ALL, orphanRemoval = true)
    private Schedule schedule; // Schedule for this monitor

    @OneToMany(mappedBy = "monitor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Execution> executions; // Historical executions

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column
    private Instant updatedAt;

    // --- Constructors ---
    public Monitor() {}

    public Monitor(String name, String type) {
        this.name = name;
        this.type = type;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Integer getTimeoutMs() {
        return timeoutMs;
    }

    public void setTimeoutMs(Integer timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public Boolean getStopOnFail() {
        return stopOnFail;
    }

    public void setStopOnFail(Boolean stopOnFail) {
        this.stopOnFail = stopOnFail;
    }

    public List<HttpRequestStep> getSteps() {
        return steps;
    }

    public void setSteps(List<HttpRequestStep> steps) {
        this.steps = steps;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public List<Execution> getExecutions() {
        return executions;
    }

    public void setExecutions(List<Execution> executions) {
        this.executions = executions;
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

