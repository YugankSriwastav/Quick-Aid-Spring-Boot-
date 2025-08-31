package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.dto.ComplaintsDTO;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.service.ComplaintsService;
import Noob.Developers.quickaid_backend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@Slf4j
@RequestMapping("/private")
public class PrivateController {
    @Autowired
    ComplaintsService complaintsService;
    @Autowired
    UserService userService;


    @PostMapping("/update-compliant")
    public ResponseEntity<?>resolveComplaint(@PathVariable String complaintId, @RequestBody ComplaintsDTO complaintDto){
        // first we need to check complaint is vaild or not
        log.info("update complaint working...");
       Complaints complaints = complaintsService.findById(complaintId);
       if(complaints == null){
           log.warn("Complaints is Null that's why you got a error");
           throw new ComplaintNotFound("Your Complaint not found !!");
       }
       log.info("Your compliant id found");
       complaints.setComplaintStatus(complaintDto.getComplaintStatus());
       complaints.setUpdatedAt(LocalDateTime.now());
       complaints.setAssignedTo(complaintDto.getAssignedTo());
       return ResponseEntity.status(HttpStatus.ACCEPTED).body("Complaint Updated Successfully");

    }

    @GetMapping("/fetch-complaint")
    public ResponseEntity<List<Complaints>> getAllComplaints(){
        log.info("your get all complaints working");
       return ResponseEntity.ok(complaintsService.getAllComplaints());
    }

    @GetMapping("/fetch-users")
    public ResponseEntity<List<User>> getAllUser(){
        log.info("Your Get All user is working");
        return ResponseEntity.ok(userService.getAll());
    }

}
