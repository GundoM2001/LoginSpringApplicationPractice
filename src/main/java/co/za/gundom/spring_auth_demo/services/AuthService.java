package co.za.gundom.spring_auth_demo.services;

import co.za.gundom.spring_auth_demo.dto.auth.LoginRequest;
import co.za.gundom.spring_auth_demo.dto.auth.LoginResponse;
import co.za.gundom.spring_auth_demo.dto.auth.RegisterRequest;
import co.za.gundom.spring_auth_demo.models.User;
import co.za.gundom.spring_auth_demo.repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    public final AuthRepository authRepository;
    public final JwtService jwtService;

    public User register(RegisterRequest request) {
        User user = User.builder()
                .firstName(request.getFirstName())
                .surname(request.getSurname())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

        return authRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {
        User user = authRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponse(user.getId(), user.getFirstName(), user.getSurname(), user.getEmail(), "Login Successful", token);

    }
}
