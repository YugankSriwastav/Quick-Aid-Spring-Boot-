package Noob.Developers.quickaid_backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleConfig {

    @Id
    private String id;
    private String taskName;
    private String cronExpression;




}
