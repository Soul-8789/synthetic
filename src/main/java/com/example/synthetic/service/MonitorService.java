package com.example.synthetic.service;

//package com.example.monitoring.service;

import com.example.synthetic.model.Monitor;
import com.example.synthetic.repository.MonitorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MonitorService {

    private final MonitorRepository monitorRepository;

    public MonitorService(MonitorRepository monitorRepository) {
        this.monitorRepository = monitorRepository;
    }

    public Monitor createMonitor(Monitor monitor) {
        return monitorRepository.save(monitor);
    }
    public boolean existsByName(String name) { return monitorRepository.existsByName(name); }

    public List<Monitor> getAllMonitors() {
        return monitorRepository.findAll();
    }

    public Optional<Monitor> getMonitorById(UUID id) {
        return monitorRepository.findById(id);
    }

    public Monitor updateMonitor(Monitor monitor) {
        return monitorRepository.save(monitor);
    }

    public void deleteMonitor(UUID id) {
        monitorRepository.deleteById(id);
    }
}

