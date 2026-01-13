package com.example.synthetic.mapper;

import com.example.synthetic.dto.*;
import com.example.synthetic.model.Monitor;
import com.example.synthetic.model.Schedule;
import com.example.synthetic.model.HttpRequestStep;

import java.util.List;
import java.util.stream.Collectors;

public class MonitorMapper {

    public static MonitorDTO toDTO(Monitor monitor) {
        ScheduleDTO scheduleDTO = null;
        if (monitor.getSchedule() != null) {
            Schedule schedule = monitor.getSchedule();
            scheduleDTO = new ScheduleDTO(
                    schedule.getId(),
                    schedule.getInterval(),
                    schedule.getEnabled()
            );
        }

        List<HttpRequestStepDTO> stepDTOs = monitor.getSteps() != null
                ? monitor.getSteps().stream()
                .map(step -> new HttpRequestStepDTO(
                        step.getId(),
                        step.getName(),
                        step.getMethod(),
                        step.getUrl()
                ))
                .collect(Collectors.toList())
                : null;

        return new MonitorDTO(
                monitor.getId(),
                monitor.getName(),
                monitor.getType(),
                monitor.getEnabled(),
                monitor.getTimeoutMs(),
                monitor.getRetryCount(),
                monitor.getStopOnFail(),
                scheduleDTO,
                stepDTOs
        );
    }
}
