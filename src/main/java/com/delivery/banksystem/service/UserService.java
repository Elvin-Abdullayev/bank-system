package com.delivery.banksystem.service;

import com.delivery.banksystem.model.UserEntity;
import com.delivery.banksystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<UserEntity> getUserModel(){
        return userRepository.findAll();
    }
    public UserEntity createUserModel(UserEntity userModel){
        return userRepository.save(userModel);
    }
}
