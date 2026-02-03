package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.api.response.WeatherResponse;
import Noob.Developers.quickaid_backend.dto.ComplaintsDTO;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.service.ComplaintsService;
import Noob.Developers.quickaid_backend.service.Producer;
import Noob.Developers.quickaid_backend.service.UserService;
import Noob.Developers.quickaid_backend.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@RestController
@Slf4j
@RequestMapping("/private")
public class PrivateController {
    @Autowired
    ComplaintsService complaintsService;
    @Autowired
    UserService userService;

    @Autowired
    WeatherService weatherService;
    @Autowired
    WeatherResponse weatherResponse;

    @Autowired
    Producer producer;

    @PutMapping("/update-complaint/{complaintId}")
    public ResponseEntity<?>resolveComplaint(@PathVariable String complaintId, @RequestBody ComplaintsDTO complaintDto){

        // > One suggestion don't use dto, you must create a other entity like dto who hold basic details like updateAt
        // status priority and assignTo, But currently we are using here dto which is very bad


        // first we need to check complaint is vaild or not
        log.info("update complaint working...");
       Complaints complaints = complaintsService.findById(complaintId);
       if(complaints == null){
           log.error("Complaints is Null that's why you got a error");
           throw new ComplaintNotFound("Your Complaint not found !!");
       }
       log.info("Your compliant id found");
       complaints.setComplaintStatus(complaintDto.getComplaintStatus());
       complaints.setUpdatedAt(LocalDateTime.now());
       complaints.setAssignedTo(complaintDto.getAssignedTo());
       complaints.setPriority(complaintDto.getPriority());
       complaintsService.createComplaint(complaints);


       return ResponseEntity.status(HttpStatus.ACCEPTED).body("Complaint Updated Successfully");

    }

    @GetMapping("/fetch-complaint")
    public ResponseEntity<List<Complaints>> getAllComplaints(){
        log.info("your get all complaints working");
       return ResponseEntity.ok(complaintsService.getAllComplaints());
    }

    // calling kafka producer

    @PostMapping
    public String send(@PathVariable String massage){
        producer.sendMassage(massage);
        return "sent" + massage;
    }


    @GetMapping("/fetch-users")
    public ResponseEntity<List<User>> getAllUser(){

        List<User> allUser = userService.getAll();

        if(allUser.isEmpty()){
            log.warn("Users not available");
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        log.info("Your Users found");
        return new ResponseEntity<>(allUser, HttpStatus.FOUND);
    }

    @GetMapping("/weather")
    public ResponseEntity<?>weather(){
      Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
      Optional<WeatherResponse> response = weatherService.getWeather("Delhi");
      String greeting = "";
        if(response != null){
            greeting = ",Weather feels like " + weatherResponse.getCurrent().getFeelsLike();
            // actual error humari aa rahi hai yaha get.current.getFeelsLike() null ho ja rhaa hai but aisa kyu ?????
        }

        return new ResponseEntity<>("Hii" + authentication.getName() + greeting , HttpStatus.FOUND);
//                + greeting,

    }




}
