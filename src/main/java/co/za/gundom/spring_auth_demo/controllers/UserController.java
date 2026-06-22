package co.za.gundom.spring_auth_demo.controllers;


import co.za.gundom.spring_auth_demo.dto.user.UpdateUserRequest;
import co.za.gundom.spring_auth_demo.models.User;
import co.za.gundom.spring_auth_demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @PutMapping("/update/{id}")
    public User update(@PathVariable String id, @RequestBody UpdateUserRequest request) {
        return userService.updateUserDetails(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable String id) {
        userService.deleteUser(id);
    }

}
