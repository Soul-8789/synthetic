package com.example.synthetic.service;

//package com.example.monitoring.service;

import com.example.synthetic.model.Execution;
import com.example.synthetic.model.Monitor;
import com.example.synthetic.repository.ExecutionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExecutionService {

    private final ExecutionRepository executionRepository;

    public ExecutionService(ExecutionRepository executionRepository) {
        this.executionRepository = executionRepository;
    }

    public Execution startExecution(Monitor monitor) {
        Execution execution = new Execution();
        execution.setMonitor(monitor);
        execution.setStatus("RUNNING");
        execution.setStartedAt(Instant.now());
        return executionRepository.save(execution);
    }

    public Execution finishExecution(Execution execution, String status) {
        execution.setStatus(status);
        execution.setFinishedAt(Instant.now());
        execution.setDurationMs(
                execution.getFinishedAt().toEpochMilli() - execution.getStartedAt().toEpochMilli()
        );
        return executionRepository.save(execution);
    }

    public List<Execution> getExecutionsByMonitor(UUID monitorId) {
        return executionRepository.findByMonitorId(monitorId);
    }

    public Optional<Execution> getExecutionById(UUID id) {
        return executionRepository.findById(id);
    }
}

