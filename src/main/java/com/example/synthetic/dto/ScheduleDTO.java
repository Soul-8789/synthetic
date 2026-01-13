package com.example.synthetic.dto;

import java.util.UUID;

public class ScheduleDTO {
    private UUID id;
    private String interval;
    private Boolean enabled;

    public ScheduleDTO(UUID id, String interval, Boolean enabled) {
        this.id = id;
        this.interval = interval;
        this.enabled = enabled;
    }

    public UUID getId() { return id; }
    public String getInterval() { return interval; }
    public Boolean getEnabled() { return enabled; }
}
