package com.example.synthetic.dto;

import java.util.List;
import java.util.UUID;

public class MonitorDTO {
    private UUID id;
    private String name;
    private String type;
    private Boolean enabled;
    private Integer timeoutMs;
    private Integer retryCount;
    private Boolean stopOnFail;

    private ScheduleDTO schedule;
    private List<HttpRequestStepDTO> steps;

    // Constructor
    public MonitorDTO(UUID id, String name, String type, Boolean enabled,
                      Integer timeoutMs, Integer retryCount, Boolean stopOnFail,
                      ScheduleDTO schedule, List<HttpRequestStepDTO> steps) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enabled = enabled;
        this.timeoutMs = timeoutMs;
        this.retryCount = retryCount;
        this.stopOnFail = stopOnFail;
        this.schedule = schedule;
        this.steps = steps;
    }

    // Getters only (DTOs are usually immutable)
    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public Boolean getEnabled() { return enabled; }
    public Integer getTimeoutMs() { return timeoutMs; }
    public Integer getRetryCount() { return retryCount; }
    public Boolean getStopOnFail() { return stopOnFail; }
    public ScheduleDTO getSchedule() { return schedule; }
    public List<HttpRequestStepDTO> getSteps() { return steps; }
}
