package Noob.Developers.quickaid_backend.DtoConvertor;

import Noob.Developers.quickaid_backend.dto.ComplaintsDTO;
import Noob.Developers.quickaid_backend.entity.Complaints;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class ComplaintsConvertor {

    // Complaint to Complaint Dto
   /*
    private String complaintsId;
    private String complaintReason;
    private LocalDateTime raiseAt;
    private ComplaintStatus complaintStatus;
    private String userId;       // who raised it
    private LocalDateTime updatedAt;
    private String priority;     // optional
    private String assignedTo;   // optional

    */

    public ComplaintsDTO toComplaint(Complaints complaints)
    {
        return new ComplaintsDTO(
                   complaints.getComplaintsId(),
                   complaints.getComplaintReason(),
                   complaints.getRaiseAt(),
                   complaints.getComplaintStatus(),
                   complaints.getUserId(),
                   complaints.getUpdatedAt(),
                   complaints.getPriority(),
                   complaints.getAssignedTo()
                );

    }

    /*
     private String complaintsId;
    private String complaintReason;
    private LocalDateTime raiseAt;
    private ComplaintStatus complaintStatus;
    private String reason;
    private String description;
    private String userId;       // who raised it
    private LocalDateTime updatedAt;
    private String priority;     // optional
    private String assignedTo;
     */

    public Complaints toComplaintDTO(ComplaintsDTO complaintsDTO)
    {
        return new Complaints(
                complaintsDTO.getComplaintsId(),
                complaintsDTO.getComplaintReason(),
                complaintsDTO.getRaiseAt(),
                complaintsDTO.getComplaintStatus(),
                complaintsDTO.getUserId(),
                complaintsDTO.getUpdatedAt(),
                complaintsDTO.getPriority(),
                complaintsDTO.getAssignedTo()
        );
    }
}



