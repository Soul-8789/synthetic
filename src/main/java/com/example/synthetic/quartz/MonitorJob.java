package com.example.synthetic.quartz;

//package com.example.monitoring.quartz;

import com.example.synthetic.model.Execution;
import com.example.synthetic.model.Monitor;
import com.example.synthetic.service.ExecutionService;
import com.example.synthetic.service.HttpExecutorService;
import com.example.synthetic.service.MonitorService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;

/**
 * Quartz job that executes a monitor at its scheduled interval.
 */
public class MonitorJob implements Job {

    private static final Logger log = LoggerFactory.getLogger(MonitorJob.class);
    @Override
    public void execute(JobExecutionContext context) {
        log.info("Running monitor job: {}", context.getJobDetail().getKey().getName());
        try {
            ApplicationContext appContext =
                    (ApplicationContext) context.getScheduler().getContext().get("applicationContext");

            MonitorService monitorService = appContext.getBean(MonitorService.class);
            ExecutionService executionService = appContext.getBean(ExecutionService.class);
            HttpExecutorService httpExecutorService = appContext.getBean(HttpExecutorService.class);

            String monitorIdStr = context.getJobDetail().getKey().getName();
            Monitor monitor = monitorService.getMonitorById(java.util.UUID.fromString(monitorIdStr))
                    .orElse(null);

            if (monitor == null || !Boolean.TRUE.equals(monitor.getEnabled())) {
                return; // Skip if monitor not found or disabled
            }

            // Start execution
            Execution execution = executionService.startExecution(monitor);

            // Run each step
            monitor.getSteps().forEach(step -> {
                var result = httpExecutorService.executeStep(step);
                result.setExecution(execution);
                execution.getStepResults().add(result);
            });

            // Finish execution
            executionService.finishExecution(execution, "SUCCESS");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

