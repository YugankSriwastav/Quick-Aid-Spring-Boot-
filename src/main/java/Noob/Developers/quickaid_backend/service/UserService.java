package Noob.Developers.quickaid_backend.service;
import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
     UserRepository userRepository;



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
