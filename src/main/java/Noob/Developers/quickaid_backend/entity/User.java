package Noob.Developers.quickaid_backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.data.annotation.Id;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private String userID;
    @NonNull
    private String userName;
    @NonNull
    private String password;
    private List<String> role;
    private List<String> complaintsId; // this hold the complaint id


    public User(String userID, String userName, String password,
                List<String> role) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.role = role;

    }
}
