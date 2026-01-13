package com.example.synthetic.controller;

//package com.example.monitoring.controller;

import com.example.synthetic.dto.MonitorDTO;
import com.example.synthetic.mapper.MonitorMapper;
import com.example.synthetic.model.Monitor;
import com.example.synthetic.model.Schedule;
import com.example.synthetic.service.MonitorService;
import com.example.synthetic.service.ScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * REST controller for managing synthetic monitors.
 */
@RestController
@RequestMapping("/api/monitors")
public class MonitorController {

    private final MonitorService monitorService;
    private final ScheduleService scheduleService;

    public MonitorController(MonitorService monitorService, ScheduleService scheduleService) {
        this.monitorService = monitorService;
        this.scheduleService = scheduleService;
    }

    // Create a new monitor with optional schedule
    @PostMapping
    public ResponseEntity<?> createMonitor(@RequestBody Monitor monitor) {
        if (monitorService.existsByName(monitor.getName())) {
            return ResponseEntity
                    .badRequest()
                    .body("Monitor with name '" + monitor.getName() + "' already exists.");
        }
        if (monitor.getSchedule() != null) {
            monitor.getSchedule().setMonitor(monitor);
        }
        if (monitor.getSteps() != null) {
            monitor.getSteps().forEach(step -> step.setMonitor(monitor));
        }
        Monitor created = monitorService.createMonitor(monitor);
        return ResponseEntity.ok(MonitorMapper.toDTO(created));
    }





    // Get all monitors
    @GetMapping
    public ResponseEntity<List<MonitorDTO>> getAllMonitors() {
        List<Monitor> monitors = monitorService.getAllMonitors();
        List<MonitorDTO> dtos = monitors.stream()
                .map(MonitorMapper::toDTO)
                .toList();
        return ResponseEntity.ok(dtos);
    }


    // Get monitor by ID
    @GetMapping("/{id}")
    public ResponseEntity<MonitorDTO> getMonitorById(@PathVariable UUID id) {
        Optional<Monitor> monitor = monitorService.getMonitorById(id);
        return monitor.map(m -> ResponseEntity.ok(MonitorMapper.toDTO(m)))
                .orElse(ResponseEntity.notFound().build());
    }


    // Update monitor and schedule
    @PutMapping("/{id}")
    public ResponseEntity<MonitorDTO> updateMonitor(@PathVariable UUID id, @RequestBody Monitor monitor) {
        monitor.setId(id);

        // Ensure back-references
        if (monitor.getSchedule() != null) {
            monitor.getSchedule().setMonitor(monitor);

            // ✅ Preserve existing schedule ID if monitor already has one
            Optional<Monitor> existing = monitorService.getMonitorById(id);
            if (existing.isPresent() && existing.get().getSchedule() != null) {
                monitor.getSchedule().setId(existing.get().getSchedule().getId());
            }
        }

        if (monitor.getSteps() != null) {
            monitor.getSteps().forEach(step -> step.setMonitor(monitor));
        }

        Monitor updated = monitorService.updateMonitor(monitor);
        return ResponseEntity.ok(MonitorMapper.toDTO(updated));
    }



    // Delete monitor (and schedule/steps)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMonitor(@PathVariable UUID id) {
        Optional<Monitor> monitorOpt = monitorService.getMonitorById(id);

        if (monitorOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // If schedule exists, delete it first
        if (monitorOpt.get().getSchedule() != null) {
            scheduleService.deleteSchedule(monitorOpt.get().getSchedule().getId());
        }

        // Delete the monitor itself
        monitorService.deleteMonitor(id);

        return ResponseEntity.ok("Monitor with ID " + id + " has been deleted successfully.");
    }

}
