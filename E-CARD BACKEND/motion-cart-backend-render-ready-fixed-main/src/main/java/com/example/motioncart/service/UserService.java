package com.example.motioncart.service;

import com.example.motioncart.dto.UserDTO;
import com.example.motioncart.entity.AppUser;

public interface UserService {
    AppUser register(String name, String email, String password);
    AppUser findByEmail(String email);
    UserDTO toDTO(AppUser user);
}
