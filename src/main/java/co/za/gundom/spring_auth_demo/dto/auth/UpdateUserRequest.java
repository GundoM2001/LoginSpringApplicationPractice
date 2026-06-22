package co.za.gundom.spring_auth_demo.dto.auth;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String firstName;
    private String surname;
    private String email;
}
