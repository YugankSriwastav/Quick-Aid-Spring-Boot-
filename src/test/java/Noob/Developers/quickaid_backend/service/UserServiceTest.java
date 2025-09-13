package Noob.Developers.quickaid_backend.service;

import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    // Dekho testing do chije hai 1st >> kya mila hai 2nd >> Kya expected tha

      // Hum mockito aur Assertion use kare hai aur Junit to hum simple es test mein karenge

       // >>> 1st batayenge kya milna chahiye
       //  >>> 2nd Kya mila hai
       //   >>> 3rd kitni bar


    // Assertion and AssertThat

    // Here we don't want to use database to test Service layer so that we ues mockito which helps to create a
    // dummy datbase that work like real database and then we will don't need of profiles

    @Mock
    private UserRepository userRepository;  // yaha mock lagane ke matlab
                // userRepository ka ek dummy create karna na ki orignal
    @InjectMocks
    UserService userService;
// >> Inject Mocks UserService ka object create karega aur jo bhi dependencies hai unko mock se iject kar dega
    // >> Matlab hum UserService ke behaviour ko bina real repository ko test kar payenge

    // Now we need to do one thing

    @BeforeEach  // Ab yah har test se pahle chalega
    void setUp()
    {
        MockitoAnnotations.openMocks(this);   // yah @Mock aur @InjectMocks ko initialize kar dega eska bina
        // NullPointerEXception aayega
    }

    // Now we are ready to write our test

    // first is findByUserName

    @Test    // this annotation that tells to spring boot this is test method
    void findByUserNameTest(){

        // hume yaha ek dummy user dena hoga
        User user = new User();
        user.setUserName("Nayna");

        // ab jab bhi find by userName call hoga yah user return ho
        when(userRepository.findByUserName("Nayna")).thenReturn(Optional.of(user));

        // Ab hum find by userName ko call karke dekhenege yah work kar raha hai ya nahi

        Optional<User> retrivedUser = userRepository.findByUserName("Nayna");

        // ab hum verify karenge retrivedUser Nayna hai ya nahi

         assertTrue(retrivedUser.isPresent());    // eska matlab hai ab retrivedUser mein kuch na kuch to hai
           // ab bus check karna hai wah Nayna hai ya nahi

        assertEquals("Nayna", retrivedUser.get().getUserName());
        verify(userRepository, times(1)).findByUserName("Nayna");
           // yah line verfiy karega ki userRepostiory ek bar call ho sirf Nayna object ke sath


    }

    // 2nd test is CreateEntry tes

    @Test
    void createEntryTest(){

        // Kya milna chahiye aur kab
        User user = new User();
        user.setUserID("12345");
        user.setUserName("Yugank");
        user.setPassword("yuvi");
        user.setRole(List.of("Admin"));
        when(userRepository.save(user)).thenReturn(user);

        // ab jab bhi userRepository.save() call hoga hume user(Yugank) milega

        // ab test karenge

        User retrived = userService.createEntry(user);
        // Hmm dekhe to kya mila hai ?? sahi mila hai ya galat
        assertNotNull(retrived);
          // kuch to mila hai hmmm, kya sahi mila hai ??
        assertEquals("Yugank", retrived.getUserName());

        // chalo ye to check kar liya ki sahi mila hai

        // but kya pata galat jagah se aa rha hai !! Usko bhi check karo

        verify(userRepository, times(1)).save(user);


    }

    // 3rd is getAll

    // 1) kya aana chahiye 2) kya aaya hai 3) skya sahi jagah se aaya hai ???

    @Test
    void getAllTest(){
        // kya hona chahiye

        User user1 = new User();

        // user mein hona chahiye full kumari

        user1.setUserName("Nayna");
        user1.setUserName("Nayna");
        user1.setPassword("yuvi");
        user1.setRole(List.of("Admin"));
        // 2nd user

        User user2 = new User();
        user2.setUserName("Yugank");

        // ab hum bta diye kya hona chahiye
        // ab check karenge kya getAll pe wahi hai ??

        // Ab hum bolenge jab koi tujhse mange getAll to kya dega

        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));

        // Hum esko bta diye ki jab koi userRepository.findAll call karega to kya return karna hai

        List<User> userList = userService.getAll();
        assertEquals(2, userList.size());  // yaha pe hum check kiye kya getAll ne do hi diye hai na
        assertEquals("Nayna", user1.getUserName());
        assertEquals("Yugank",user2.getUserName());

        // now we need to verify
        verify(userRepository, times(1)).findAll();




    }


}
