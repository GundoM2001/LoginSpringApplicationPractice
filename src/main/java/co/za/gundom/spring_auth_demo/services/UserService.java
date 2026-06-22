package co.za.gundom.spring_auth_demo.services;

import co.za.gundom.spring_auth_demo.dto.auth.LoginRequest;
import co.za.gundom.spring_auth_demo.dto.auth.LoginResponse;
import co.za.gundom.spring_auth_demo.dto.auth.RegisterRequest;
import co.za.gundom.spring_auth_demo.dto.auth.UpdateUserRequest;
import co.za.gundom.spring_auth_demo.models.User;
import co.za.gundom.spring_auth_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public User updateUserDetails(Long id, UpdateUserRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setFirstName(request.getFirstName());
        user.setSurname(request.getSurname());
        user.setEmail(request.getEmail());

        return userRepository.save(user);
    }

    public void deleteUser(Long id) {

        if(!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
}
