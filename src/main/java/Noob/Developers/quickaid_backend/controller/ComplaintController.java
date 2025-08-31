package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.DtoConvertor.ComplaintsConvertor;
import Noob.Developers.quickaid_backend.dto.ComplaintRegister;
import Noob.Developers.quickaid_backend.dto.ComplaintsDTO;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.exception.UserNotFound;
import Noob.Developers.quickaid_backend.service.ComplaintsService;
import Noob.Developers.quickaid_backend.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/protected")
public class ComplaintController {

    @Autowired
    private UserService userService;

    @Autowired
    private ComplaintsService complaintsService;

    @Autowired
    ComplaintsConvertor convertor;


    private final Logger logger = LoggerFactory.getLogger(ComplaintController.class);
    // createComplaint

    /*
    log.trace(...) → Most detailed, used rarely.

log.debug(...) → Useful for debugging during development.

log.info(...) → General information about the app flow.

log.warn(...) → Something unexpected happened, but app can still continue.

log.error(...) → Something went wrong that needs attention.
     */

    @PostMapping("/complaint-create/{userId}")
    public ResponseEntity<?>createComplaint
            (
              @PathVariable String userId,
              @RequestBody ComplaintRegister complaints
           )
    {
//        // Note : here Complaints register have only one filed which complaints because no one can send any extra things
//       Optional <User> user = userService.findByUserName(userId);
        Optional <User> userOptional = userService.findByUserName(userId);
          // yaha hume user nikalna hoga kyu optional user entity nahi hai



        if(userOptional.isEmpty())
        {
            logger.error("Your user not found : {} . {}", userId, "kindly check your userId THANK YOU !!!");
            throw new UserNotFound("Your Entered id wrong" + userId + "Kindly check your user ID THANK YOU");
        }
         ComplaintsDTO complaintsDTO = new ComplaintsDTO();
         complaintsDTO.setComplaintReason(complaints.getComplaintReason());
         complaintsDTO.setRaiseAt(LocalDateTime.now());
         complaintsDTO.setUserId(userId);
         Complaints complaints1 = convertor.toComplaintDTO(complaintsDTO);
         Complaints savedComplaint = complaintsService.createComplaint(complaints1);

         User users = userOptional.get();

        if(users.getComplaintsId() == null){
            users.setComplaintsId(new ArrayList<>());
        }
        users.getComplaintsId().add(savedComplaint.getComplaintsId());
        userService.createEntry(users);

          logger.info("complaint create for {}.{}",userId,"we will work on that THANK YOU");
//         user.setComplaintsId(List<userId>);
          return ResponseEntity.status(HttpStatus.CREATED).body("your complaint id" + savedComplaint.getComplaintsId());
    }


    @PostMapping("/update-complaint")
    public ResponseEntity<?>updateComplaint(
            @PathVariable String cId,
            @RequestBody ComplaintsDTO updateData
    )
    {
        logger.info("your update complaint starting");
        Complaints  complaints = complaintsService.findById(cId);

        if(complaints == null){
            throw new ComplaintNotFound("Your Complaint Not found" + cId + "Please Check Your Complaint ID");
        }
          /*
          private String complaintsId;
   private String complaintReason;
   private LocalDateTime raiseAt;
   private ComplaintStatus complaintStatus;
   private String userId;        // optional (who created complaint)
   private LocalDateTime updatedAt;
   private String priority;
   private String assignedTo;
           */
        updateData.setUpdatedAt(LocalDateTime.now());
        complaints.setComplaintStatus(updateData.getComplaintStatus());
        complaints.setPriority(updateData.getPriority());
        complaints.setAssignedTo(updateData.getAssignedTo());
        complaints.setUpdatedAt(updateData.getUpdatedAt());

       // now i need to convert complaints Pojo To Complaints Dto
        ComplaintsConvertor complaintsConvertor = new ComplaintsConvertor();
       complaintsService.createComplaint(complaints);
       logger.info("your complaint updated successfully");
       return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
