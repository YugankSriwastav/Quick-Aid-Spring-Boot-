package Noob.Developers.quickaid_backend.repository_test;

import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void setup() {
        userRepository.deleteAll(); // Clear DB before each test
        user = new User("123", "Yugank", "123456", List.of("USER"));  // Add empty complaintId list
        userRepository.save(user);
    }

    @Test
    void findByUserNameTestPositive() {
        Optional<User> retrievedUser = userRepository.findByUserName("Yugank");

        // Here AssertThat i used here like if else to check value is present or not

        assertThat(retrievedUser).isPresent();
        assertThat(retrievedUser.get().getUserName()).isEqualTo("Yugank");
        assertThat(retrievedUser.get().getUserID()).isEqualTo("123");
    }

    @Test
    void findByUserNameNegative(){
        Optional<User> retriedUserNegative = userRepository.findByUserName("NAYNA");

        // Now here we should check negative
       assertThat(retriedUserNegative).isEmpty();   // if nayna is not present in db then test will pass
    }
}
