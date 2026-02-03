package Noob.Developers.quickaid_backend.repository_test;

import Noob.Developers.quickaid_backend.repository.UserRepositoryImp;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
public class UserRepositoryImpTest {

    @Autowired
    public UserRepositoryImp userRepositoryImp;


    @Test
    public void findByUserTest(){
       userRepositoryImp.findUser();
    }
}
