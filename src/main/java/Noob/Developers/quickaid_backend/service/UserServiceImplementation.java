package Noob.Developers.quickaid_backend.service;

import Noob.Developers.quickaid_backend.entity.User;
import Noob.Developers.quickaid_backend.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class UserServiceImplementation implements UserDetailsService {

    UserRepository userRepository;
   public UserServiceImplementation  (UserRepository userRepository){
       this.userRepository = userRepository;
   }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user = userRepository.findByUserName(username).orElseThrow(()->
               new UsernameNotFoundException("Your Entered UserName " + username + "Not Found"));

        String[] roles = user.getRole().toArray(new String[0]);

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUserName()).
                password(user.getPassword()).
                roles(roles).build();
    }

}
