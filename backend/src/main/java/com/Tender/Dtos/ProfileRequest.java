package com.Tender.Dtos;
  // adjust to where your enum is
import com.Tender.Entites.Enums.Role;

public record ProfileRequest(
        String name,
        String email,
        String phoneNo,
        String passwordHash,
        Role role) {
}