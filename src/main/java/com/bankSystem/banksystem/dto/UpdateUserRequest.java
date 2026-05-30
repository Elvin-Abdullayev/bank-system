package com.bankSystem.banksystem.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String userName;
    private String userSurname;
    private String userInfoWork;
}
