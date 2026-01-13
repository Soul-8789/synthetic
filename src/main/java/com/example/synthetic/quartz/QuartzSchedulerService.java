package com.example.synthetic.quartz;

//package com.example.monitoring.quartz;

import com.example.synthetic.model.Monitor;
import org.quartz.*;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * Service to schedule Quartz jobs for monitors based on interval strings.
 */
@Service
public class QuartzSchedulerService {

    private final Scheduler scheduler;

    public QuartzSchedulerService(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    /**
     * Schedule a monitor job with a trigger based on interval string.
     * Example intervals: "30s", "1m", "5m"
     */
    public void scheduleMonitor(Monitor monitor) throws SchedulerException {
        // Build JobDetail
        JobDetail jobDetail = JobBuilder.newJob(MonitorJob.class)
                .withIdentity(monitor.getId().toString(), "monitor-jobs")
                .build();

        // Convert interval string to milliseconds
        long intervalMs = parseInterval(monitor.getSchedule().getInterval());

        // Build Trigger
        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("trigger-" + monitor.getId(), "monitor-triggers")
                .startNow()
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInMilliseconds(intervalMs)
                        .repeatForever())
                .build();

        // Schedule job
        scheduler.scheduleJob(jobDetail, trigger);
    }

    private long parseInterval(String interval) {
        if (interval.endsWith("s")) {
            return TimeUnit.SECONDS.toMillis(Long.parseLong(interval.replace("s", "")));
        } else if (interval.endsWith("m")) {
            return TimeUnit.MINUTES.toMillis(Long.parseLong(interval.replace("m", "")));
        } else if (interval.endsWith("h")) {
            return TimeUnit.HOURS.toMillis(Long.parseLong(interval.replace("h", "")));
        }
        throw new IllegalArgumentException("Unsupported interval: " + interval);
    }
}

