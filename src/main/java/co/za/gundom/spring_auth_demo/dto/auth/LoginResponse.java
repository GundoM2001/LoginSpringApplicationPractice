package co.za.gundom.spring_auth_demo.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String  id;
    private String firstName;
    private String surname;
    private String email;
    private String message;
    private String token;
}
