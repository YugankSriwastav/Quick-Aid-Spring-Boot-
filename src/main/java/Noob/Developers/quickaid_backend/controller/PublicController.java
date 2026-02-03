package Noob.Developers.quickaid_backend.controller;
import Noob.Developers.quickaid_backend.DtoConvertor.UserConvertor;
import Noob.Developers.quickaid_backend.dto.UserDTO;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.UserNotCreated;
import Noob.Developers.quickaid_backend.service.GmailService;
import Noob.Developers.quickaid_backend.service.JwtUtil;
import Noob.Developers.quickaid_backend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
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
    private GmailService gmailService;

    @Autowired
    private UserConvertor userConvertor;
    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    JwtUtil jwtUtil;


    //
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    // createEntry

    @Transactional
    @PostMapping("/signup")
    public ResponseEntity<?> createEntryUser(@RequestBody UserDTO userDto) {

        log.info("Create Api Start line no 43");
        Optional<User> existingUser = userService.findByUserName(userDto.getUserName());
        if (existingUser.isPresent()) {
            log.error("User Already PRESENT");
            throw new UserNotCreated("Your Entered userName " + userDto.getUserName() + " Already created");
        }

        // Convert User password to hashedPassword

//        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userDto.setRole(List.of("USER"));

//        UserConvertor convertor = new UserConvertor();
//        User user = convertor.DtoToUser(userDto);

        User user = userConvertor.DtoToUser(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        ///    Ab database mein encoded password hoga bcrypt form  mein
        userService.createEntry(user);
        log.info(user.getUserName());
        gmailService.sendEmail("yuganksriwastav@gmail.com",
                "your account is created",
                "thanks\t" + user.getUserName() + " for being a part of Yuvi tech"
        );

        log.info("Your Account is created");
        return ResponseEntity.status(HttpStatus.CREATED).body("Your USERNAME " +
                userDto.getUserName() + " Successfully Created");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
        System.out.println("Login.......");
        log.info("login is start....");
        try {
            manager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            user.getUserName(), user.getPassword()
                    ));
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUserName());
            String jwt = jwtUtil.generateTokens(user.getUserName());

            log.info("Everything working fine now you can take your token{}", jwt);
            return new ResponseEntity<>(jwt,HttpStatus.CREATED);
        }
        catch(Exception exception)
        {
            log.error("Exception found while login");
            return new ResponseEntity<>("Incorrect userName or password",HttpStatus.BAD_REQUEST);
        }
    }


}