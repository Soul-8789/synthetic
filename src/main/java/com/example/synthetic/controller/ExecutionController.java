package com.example.synthetic.controller;

//package com.example.monitoring.controller;

import com.example.synthetic.model.Execution;
import com.example.synthetic.model.Monitor;
import com.example.synthetic.service.ExecutionService;
import com.example.synthetic.service.MonitorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * REST controller for managing executions of monitors.
 */
@RestController
@RequestMapping("/api/executions")
public class ExecutionController {

    private final ExecutionService executionService;
    private final MonitorService monitorService;

    public ExecutionController(ExecutionService executionService, MonitorService monitorService) {
        this.executionService = executionService;
        this.monitorService = monitorService;
    }

    // Trigger a new execution for a monitor
    @PostMapping("/trigger/{monitorId}")
    public ResponseEntity<Execution> triggerExecution(@PathVariable UUID monitorId) {
        Optional<Monitor> monitorOpt = monitorService.getMonitorById(monitorId);
        if (monitorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Execution execution = executionService.startExecution(monitorOpt.get());
        // For now, we just mark it as finished immediately (later Quartz + HttpExecutorService will handle steps)
        execution = executionService.finishExecution(execution, "SUCCESS");
        return ResponseEntity.ok(execution);
    }

    // Get all executions for a monitor
    @GetMapping("/monitor/{monitorId}")
    public ResponseEntity<List<Execution>> getExecutionsByMonitor(@PathVariable UUID monitorId) {
        return ResponseEntity.ok(executionService.getExecutionsByMonitor(monitorId));
    }

    // Get execution by ID
    @GetMapping("/{id}")
    public ResponseEntity<Execution> getExecutionById(@PathVariable UUID id) {
        Optional<Execution> execution = executionService.getExecutionById(id);
        return execution.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

