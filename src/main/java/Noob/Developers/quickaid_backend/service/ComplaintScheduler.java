package Noob.Developers.quickaid_backend.service;

import Noob.Developers.quickaid_backend.entity.ComplaintStatus;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.repository.ComplaintRepoCriteria;
import Noob.Developers.quickaid_backend.repository.ComplaintsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ScheduledFuture;

@Slf4j
@Service
public class ComplaintScheduler {

    @Autowired
    private ComplaintRepoCriteria criteria;

    @Autowired
    private ComplaintsRepository repository;

    private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledFuture;

    // ✅ Constructor or Init Method — initialize TaskScheduler properly
    public ComplaintScheduler() {
        taskScheduler.setPoolSize(1);
        taskScheduler.setThreadNamePrefix("ComplaintScheduler-");
        taskScheduler.initialize();
    }

    // ✅ Job: update complaint status
    public void updateByStatus() {
        log.info("Status Update is Running...");

        List<Complaints> complaints = criteria.updateByStatus(ComplaintStatus.PENDING);

        if (complaints == null || complaints.isEmpty()) {
            log.warn("No complaints with PENDING status found.");
            return;
        }

        log.info("Complaints found: {}", complaints.size());

        complaints.forEach(complaint -> complaint.setComplaintStatus(ComplaintStatus.IN_PROGRESS));

        repository.saveAll(complaints);
        log.info("Complaint statuses updated to IN_PROGRESS successfully!");
    }

    // ✅ Start / Restart Scheduler dynamically
    public void restartSchedulerTask(String cronExpression) {
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(false);
            log.info("Old scheduled task cancelled.");
        }

        scheduledFuture = taskScheduler.schedule(
                this::updateByStatus,              // task to run
                new CronTrigger(cronExpression)    // dynamic cron expression
        );

        log.info("Scheduler restarted with cron: {}", cronExpression);
    }
}
