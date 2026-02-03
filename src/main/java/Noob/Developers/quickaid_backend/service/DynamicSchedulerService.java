package Noob.Developers.quickaid_backend.service;

import Noob.Developers.quickaid_backend.entity.ScheduleConfig;
import Noob.Developers.quickaid_backend.repository.ScheduleConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DynamicSchedulerService {

    @Autowired
    private ScheduleConfigRepository scheduleConfigRepository;

    @Autowired
    private ComplaintScheduler complaintScheduler;

    public void updateCronExpression(String taskName, String newCron) {

        ScheduleConfig scheduleConfig = scheduleConfigRepository.findByTaskName(taskName);

        if (scheduleConfig == null) {
            scheduleConfig = new ScheduleConfig();
            scheduleConfig.setTaskName(taskName);
        }

        scheduleConfig.setCronExpression(newCron);
        scheduleConfigRepository.save(scheduleConfig);
        complaintScheduler.restartSchedulerTask(newCron);

    }


}
