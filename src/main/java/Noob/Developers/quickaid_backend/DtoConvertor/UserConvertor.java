package Noob.Developers.quickaid_backend.DtoConvertor;

import Noob.Developers.quickaid_backend.dto.UserDTO;
import Noob.Developers.quickaid_backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserConvertor {
    // user to useDto

    public UserDTO userToUserDto(User user){
        return new UserDTO(user.getUserID(),user.getPassword(),user.getUserName(), user.getRole());
    }

    public User DtoToUser(UserDTO userDto){
        return new User(userDto.getUserId(),userDto.getUserName(),userDto.getPassword(),userDto.getRole());
    }

}
