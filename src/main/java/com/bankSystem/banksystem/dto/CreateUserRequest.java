package com.bankSystem.banksystem.dto;

import lombok.Data;

@Data
public class CreateUserRequest {

    private String userAccount;
    private String userName;
    private String userSurname;
    private String userInfoWork;
}
