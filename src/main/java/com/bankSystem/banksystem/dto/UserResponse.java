package com.bankSystem.banksystem.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Integer id;
    private String userAccount;
    private String userName;
    private String userSurname;
}
