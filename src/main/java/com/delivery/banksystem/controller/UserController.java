package com.delivery.banksystem.controller;

import com.delivery.banksystem.model.UserEntity;
import com.delivery.banksystem.service.UserService;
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
    public List<UserEntity> getAllUsers(){
        return userService.getUserModel();
    }
    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity userEntity){
        return userService.createUserModel(userEntity);
    }
}
