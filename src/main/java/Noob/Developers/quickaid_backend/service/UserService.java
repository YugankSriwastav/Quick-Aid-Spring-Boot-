package Noob.Developers.quickaid_backend.service;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

   final UserRepository userRepository;
   final GmailService gmailService;

    public UserService(UserRepository userRepository, GmailService gmailService) {
        this.userRepository = userRepository;
        this.gmailService = gmailService;
    }



    // hume testing ke time userRepository pe null pointer Exception
    // aaya tha testing mein jo authowired to constructor se swtich karne pe chala gya

    // Yah exception aaya hi kyu tha ???

    // >>> Eska answer milega aapko notped ke Autowire vs Constructor injection file mein .

    // find by name
    public Optional<User> findByUserName(String userName){
       return userRepository.findByUserName(userName);
    }

    public User createEntry(User user) {


       return userRepository.save(user);
    }

    public List<User> getAll(){

        return userRepository.findAll();
    }
}
