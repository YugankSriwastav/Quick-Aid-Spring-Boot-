package Noob.Developers.quickaid_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private String userId;
    private String userName;
    private String password;
    private List<String> role;
    private List<String> complaintsIds; // Only complaint IDs, not entire objects


    public UserDTO(String userID, @NonNull String password, @NonNull String userName, List<String> role) {
        userId = userID;
        this.password = password;
        this.userName = userName;
        this.role = role;
    }
}
