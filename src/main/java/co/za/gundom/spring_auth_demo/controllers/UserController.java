package co.za.gundom.spring_auth_demo.controllers;

import co.za.gundom.spring_auth_demo.dto.auth.LoginRequest;
import co.za.gundom.spring_auth_demo.dto.auth.LoginResponse;
import co.za.gundom.spring_auth_demo.dto.auth.RegisterRequest;
import co.za.gundom.spring_auth_demo.dto.auth.UpdateUserRequest;
import co.za.gundom.spring_auth_demo.models.User;
import co.za.gundom.spring_auth_demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class UserController {
    private final UserService userService;

    @PostMapping("/auth/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/auth/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable Long id, @RequestBody UpdateUserRequest request) {
        return userService.updateUserDetails(id, request);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }

}
