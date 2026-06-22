package co.za.gundom.spring_auth_demo.dto.auth;

import lombok.Data;

@Data
public class RegisterRequest {
    private String firstName;
    private String surname;
    private String email;
    private String password;
}
