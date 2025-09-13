package Noob.Developers.quickaid_backend.controller;

import Noob.Developers.quickaid_backend.DtoConvertor.UserConvertor;
import Noob.Developers.quickaid_backend.dto.UserDTO;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.exception.UserNotCreated;
import Noob.Developers.quickaid_backend.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class PublicControllerTest {

    @InjectMocks
    PublicController controller;

    @Mock
    UserService service;

    @Mock
    UserConvertor convertor;

     private UserDTO userDTO;
     private User user;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);

        // Hum yaha hi user create kar le rahe hai

        userDTO = new UserDTO();
        userDTO.setUserName("yugank");
        userDTO.setPassword("yuvi123");

        user = new User();
        user.setUserName("yugank");
        user.setPassword("yuvi123");
        user.setRole(List.of("USER"));

    }


    // Create Entry

    // >> In succeeds case what if test will fail ???
    @Test
    void createEntryUserTest(){
        when(service.findByUserName("yugank")).thenReturn(Optional.empty());
        // yah line check kar rahi hai yugank empty hai
        when(convertor.DtoToUser(userDTO)).thenReturn(user);    // yaha ek hi convertor hai kyu ki service class mein
        // kewal userDto to user hai

//        doNothing().when(service).createEntry(any(User.class));
        /*
        humara yah test fail ho raha tha kyu ki hum doNothing() use kar rahe the
        jabki humara createEntry hume user return karta hai aur humra create entry bol raha tha ki value null hai
         */
        when(service.createEntry(any(User.class))).thenReturn(user);
        ResponseEntity<?> response = controller.createEntryUser(userDTO);
        // ab hum check karenge response kya aa raha hai
        // agar created aaya to positive other wise negative

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        // ab dusra check karenge

        // "Your Entered userName " + userDto.getUserName() + " Already created"

        /*
        Expected :"Your Entered userName yugank Already created"
Actual   :"Your USERNAME yugank Successfully Created"
         */

        assertThat(response.getBody()).isEqualTo("Your USERNAME "
                + userDTO.getUserName() + " Successfully Created");

        // ab bus verfiy karenge sab ek bar hi chale hai na usse adhik to nahi

        verify(service, times(1)).findByUserName("yugank");
        verify(convertor, times(1)).DtoToUser(userDTO);
        verify(service, times(1)).createEntry(any(User.class));

    }

    // same test but when test will fail  (User Already Present)

    @Test
    void createEntryUserFail(){
        when(service.findByUserName("yugank")).thenReturn(Optional.of(user));

        UserNotCreated exception = assertThrows(UserNotCreated.class, ()->
                controller.createEntryUser(userDTO));

        assertThat(exception.getMessage()).isEqualTo("Your Entered userName " + userDTO.getUserName() + " Already created");

        /*
        Expected :"Your Entered userNameyugankAlready create"
        Actual   :"Your Entered userName yugank Already created"
        */


        verify(service, times(1)).findByUserName("yugank");
        verify(convertor, never()).DtoToUser(any());
        verify(service, never()).createEntry(any());
    }
}
