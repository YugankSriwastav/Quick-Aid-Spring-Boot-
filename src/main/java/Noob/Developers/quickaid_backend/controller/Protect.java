package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.DtoConvertor.ComplaintsConvertor;
import Noob.Developers.quickaid_backend.DtoConvertor.UserConvertor;
import Noob.Developers.quickaid_backend.dto.ComplaintRegister;
import Noob.Developers.quickaid_backend.dto.ComplaintsDTO;
import Noob.Developers.quickaid_backend.entity.ComplaintStatus;
import Noob.Developers.quickaid_backend.entity.Complaints;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.ComplaintNotFound;
import Noob.Developers.quickaid_backend.exception.UserNotFound;
import Noob.Developers.quickaid_backend.service.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Slf4j
@RestController
@RequestMapping("/protect")
public class Protect {


    @Autowired
    private GmailService gmailService;

    @Autowired
    private UserConvertor userConvertor;
    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    TokenBlockListService tokenBlockListService;

    @Autowired
    JwtUtil jwtUtil;


    //
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private final UserService userService;
    private final  ComplaintsService complaintsService;
    private final ComplaintsConvertor convertor;



    public Protect(UserService service, ComplaintsService complaintsService, ComplaintsConvertor convertor){
        userService = service;
        this.complaintsService = complaintsService;
        this.convertor = convertor;

    }

    private final Logger logger = LoggerFactory.getLogger(Protect.class);
    // createComplaint

    /*
    log.trace(...) → Most detailed, used rarely.

log.debug(...) → Useful for debugging during development.

log.info(...) → General information about the app flow.

log.warn(...) → Something unexpected happened, but app can still continue.

log.error(...) → Something went wrong that needs attention.
     */

    @PostMapping("/raise-complaint")
    public ResponseEntity<?>createComplaint(@RequestBody ComplaintRegister complaints) {
        try {

             Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
             String userName = authentication.getName();
             logger.info("Logged UserName is {}", userName);

             // Ab hum check karenge kya UserName user Available hai
                  // waise yah code kabhi exception dega nahi kyu ki user hai tabhi to authenticate hua hai
            User user =
                    userService.findByUserName(userName).
                            orElseThrow(() -> new UserNotFound("Your Entered userName Not found" +
                                    userName));     // currently we don't need of this because we no we somebody comes
              // he will defiantly here




            logger.info("Complaint Creating");
            final ComplaintsDTO complaintsDTO = new ComplaintsDTO();
            complaintsDTO.setComplaintReason(complaints.getComplaintReason());
            complaintsDTO.setRaiseAt(LocalDateTime.now());
            complaintsDTO.setUserId(user.getUserID());
            complaintsDTO.setComplaintStatus(ComplaintStatus.PENDING);


            // >>> Ab raha es complaint ko save karna

            logger.info("Conversion of Complaints Dto to Complaints");
            Complaints complaints1 = convertor.toComplaintDTO(complaintsDTO);
            Complaints savedComplaint = complaintsService.createComplaint(complaints1);
            logger.info("Complaint Raised");

            // user mein compliant ki id save karna

            if(user.getComplaintsId() == null){
                user.setComplaintsId(new ArrayList<>());
            }
            user.getComplaintsId().add(savedComplaint.getComplaintsId());
            userService.createEntry(user);

            logger.info("complaint create for {}.{}", userName, "we will work on that THANK YOU");
//         user.setComplaintsId(List<userId>);
            return ResponseEntity.status(HttpStatus.CREATED).body("your complaint id" + savedComplaint.getComplaintsId());
        }
        catch(Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went error");
        }
    }


    @PutMapping("/update-complaint")
    public ResponseEntity<?>updateComplaint(@PathVariable String cId,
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

    @PostMapping("/logout")
   public ResponseEntity<String> logout(HttpServletRequest request){

        String header = request.getHeader("Authorization");
        System.out.println("Full Header " + header);
        if(header != null && header.startsWith("Bearer ")){
           String token =  header.substring(7);
           tokenBlockListService.blocklistToken(token);
        }
        else{
            log.error("Token have issue ");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).
                    body("Something Problem Occurred");
        }
       return ResponseEntity.ok("Logout Successfully");
   }



}
