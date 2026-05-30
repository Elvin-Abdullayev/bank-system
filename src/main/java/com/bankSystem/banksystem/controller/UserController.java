package com.bankSystem.banksystem.controller;

import com.bankSystem.banksystem.dto.CreateUserRequest;
import com.bankSystem.banksystem.dto.UpdateUserRequest;
import com.bankSystem.banksystem.dto.UserResponse;
import com.bankSystem.banksystem.model.UserEntity;
import com.bankSystem.banksystem.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Integer id,
                                   @RequestBody UpdateUserRequest request) {
        return userService.updateUser(id, request);
    }

}
