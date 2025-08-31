package Noob.Developers.quickaid_backend.dto;

import Noob.Developers.quickaid_backend.entity.ComplaintStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintsDTO {
   private String complaintsId;
   private String complaintReason;
   private LocalDateTime raiseAt;
   private ComplaintStatus complaintStatus;
   private String userId;        // optional (who created complaint)
   private LocalDateTime updatedAt;
   private String priority;
   private String assignedTo;



}
