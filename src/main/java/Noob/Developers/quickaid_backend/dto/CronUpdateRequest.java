package Noob.Developers.quickaid_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CronUpdateRequest {
    private String taskName;
    private String cronExpression;



}
