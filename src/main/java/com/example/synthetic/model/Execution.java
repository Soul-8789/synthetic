package com.example.synthetic.model;
//package com.example.monitoring.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Represents a single execution (run) of a monitor.
 * Stores overall status, duration, and links to step results.
 */
@Entity
@Table(name = "executions")
public class Execution {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "monitor_id", nullable = false)
    private Monitor monitor; // The monitor that was executed

    @Column(nullable = false)
    private String status;
    // SUCCESS, FAIL, PARTIAL, TIMEOUT

    @Column(nullable = false)
    private Instant startedAt = Instant.now();

    @Column
    private Instant finishedAt;

    @Column
    private Long durationMs; // Total run duration

    @OneToMany(mappedBy = "execution", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StepResult> stepResults; // Results of each step

    @Column
    private String errorCategory;
    // Optional: DNS, TLS, TIMEOUT, ASSERTION, etc.

    @Column
    private String environment;
    // Optional: staging, prod, etc.

    // --- Constructors ---
    public Execution() {}

    public Execution(Monitor monitor, String status) {
        this.monitor = monitor;
        this.status = status;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(Instant finishedAt) {
        this.finishedAt = finishedAt;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public List<StepResult> getStepResults() {
        return stepResults;
    }

    public void setStepResults(List<StepResult> stepResults) {
        this.stepResults = stepResults;
    }

    public String getErrorCategory() {
        return errorCategory;
    }

    public void setErrorCategory(String errorCategory) {
        this.errorCategory = errorCategory;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }
}

