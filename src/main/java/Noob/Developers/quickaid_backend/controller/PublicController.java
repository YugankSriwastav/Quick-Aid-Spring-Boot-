package Noob.Developers.quickaid_backend.controller;
import Noob.Developers.quickaid_backend.DtoConvertor.UserConvertor;
import Noob.Developers.quickaid_backend.dto.UserDTO;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.UserNotCreated;
import Noob.Developers.quickaid_backend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
   private UserService userService;


    @Autowired
    private UserConvertor userConvertor;
//
   private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    // createEntry

    @Transactional
    @PostMapping("/create-user")
    public ResponseEntity<?> createEntryUser(@RequestBody UserDTO userDto){

        log.info("Create Api Start line no 43");
       Optional <User> existingUser =  userService.findByUserName(userDto.getUserName());
        if(existingUser != null) {
            log.error("User Already PRESENT");
            throw new UserNotCreated("Your Entered userName " + userDto.getUserName() + " Already created");
        }


        // Convert User password to hashedPassword

//        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userDto.setRole(List.of("USER"));

        UserConvertor convertor = new UserConvertor();
        User user = convertor.DtoToUser(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
 ///    Ab database mein encoded password hoga bcrypt form  mein
        userService.createEntry(user);
        log.info("Your user Created");
        return ResponseEntity.status(HttpStatus.CREATED).body("Your USERNAME " + userDto.getUserName() + " Successfully Created");
    }

}
