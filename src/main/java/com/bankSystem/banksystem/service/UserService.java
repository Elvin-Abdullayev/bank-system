package com.bankSystem.banksystem.service;

import com.bankSystem.banksystem.dto.CreateUserRequest;
import com.bankSystem.banksystem.dto.UpdateUserRequest;
import com.bankSystem.banksystem.dto.UserResponse;
import com.bankSystem.banksystem.model.UserEntity;
import com.bankSystem.banksystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // create
    public UserResponse createUser(CreateUserRequest request) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserAccount(request.getUserAccount());
        userEntity.setUserName(request.getUserName());
        userEntity.setUserSurname(request.getUserSurname());
        userEntity.setUserInfoWork(request.getUserInfoWork());

        UserEntity saved = userRepository.save(userEntity);
        return mapToResponse(saved);
    }

    // Get All
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //Update
    public UserResponse updateUser(Integer id, UpdateUserRequest request) {

        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userEntity.setUserName(request.getUserName());
        userEntity.setUserSurname(request.getUserSurname());
        userEntity.setUserInfoWork(request.getUserInfoWork());
        return mapToResponse(userRepository.save(userEntity));

    }


    // Mapper
    private UserResponse mapToResponse(UserEntity userEntity) {
        UserResponse response = new UserResponse();
        response.setId(userEntity.getId());
        response.setUserAccount(userEntity.getUserAccount());
        response.setUserName(userEntity.getUserName());
        response.setUserSurname(userEntity.getUserSurname());

        return response;
    }


}
