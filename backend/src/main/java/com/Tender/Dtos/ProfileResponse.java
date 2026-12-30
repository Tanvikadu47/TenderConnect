package com.Tender.Dtos;

import java.time.LocalDateTime;

import com.Tender.Entites.Enums.AccountStatus;
import com.Tender.Entites.Enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {
    private Long userId;          // was: String UserId
    private String name;
    private String email;
    private String phoneNo;
    private Role role;
    private AccountStatus accountStatus;
    private LocalDateTime createdAt;
}