package com.delivery.banksystem.service;

import com.delivery.banksystem.model.UserModel;
import com.delivery.banksystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<UserModel> getUserModel(){
        return userRepository.findAll();
    }
    public UserModel createUserModel(UserModel userModel){
        return userRepository.save(userModel);
    }
}
