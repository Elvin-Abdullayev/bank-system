package com.bankSystem.banksystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer id;

    @Column(name = "user_account",unique = true)
    private String userAccount;

    @Column(name = "user_name",nullable = false,length = 20)
    private String userName;

    @Column(name = "user_surname",nullable = false,length = 20)
    private String userSurname;

    @Column(name = "user_info_work",nullable = false,length = 50)
    private String userInfoWork;
}
