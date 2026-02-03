package Noob.Developers.quickaid_backend.repository;

import Noob.Developers.quickaid_backend.dto.CronUpdateRequest;
import Noob.Developers.quickaid_backend.entity.ScheduleConfig;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ScheduleConfigRepository extends MongoRepository<ScheduleConfig, String> {

    ScheduleConfig findByTaskName(String taskName);

}
