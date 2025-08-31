package Noob.Developers.quickaid_backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Complaints {
    @Id
    private String complaintsId;
    private String complaintReason;
    private LocalDateTime raiseAt;
    private ComplaintStatus complaintStatus;
    private String userId;       // who raised it
    private LocalDateTime updatedAt;
    private String priority;     // optional
    private String assignedTo;   // optional

//    public Complaints(String complaintsId, String complaintReason, LocalDateTime raiseAt, ComplaintStatus complaintStatus,
//                      String userId, LocalDateTime updatedAt, String priority, String assignedTo) {
//
//    }



//
//    public Complaints(String complaintsId, String complaintReason,
//                      LocalDateTime raiseAt,
//                      ComplaintStatus complaintStatus,
//                      String reason, String description, String userId, LocalDateTime updatedAt, String priority, String assignedTo) {
//    }
}
