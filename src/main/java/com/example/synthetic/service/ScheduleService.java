package com.example.synthetic.service;

import com.example.synthetic.model.Monitor;
import com.example.synthetic.model.Schedule;
import com.example.synthetic.quartz.QuartzSchedulerService;
import com.example.synthetic.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final QuartzSchedulerService quartzSchedulerService;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           QuartzSchedulerService quartzSchedulerService) {
        this.scheduleRepository = scheduleRepository;
        this.quartzSchedulerService = quartzSchedulerService;
    }

    @Transactional
    public Schedule createSchedule(Schedule schedule) {
        Schedule saved = scheduleRepository.save(schedule);
        try {
            quartzSchedulerService.scheduleMonitor(saved.getMonitor());
        } catch (Exception e) {
            throw new RuntimeException("Failed to schedule monitor with Quartz", e);
        }
        return saved;
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public Optional<Schedule> getScheduleById(UUID id) {
        return scheduleRepository.findById(id);
    }

    @Transactional
    public Schedule updateSchedule(Schedule schedule) {
        Schedule updated = scheduleRepository.save(schedule);
        try {
            quartzSchedulerService.scheduleMonitor(updated.getMonitor());
        } catch (Exception e) {
            throw new RuntimeException("Failed to reschedule monitor with Quartz", e);
        }
        return updated;
    }

    public void deleteSchedule(UUID id) {
        scheduleRepository.deleteById(id);
        // Optionally: remove Quartz job/trigger here
    }
}
