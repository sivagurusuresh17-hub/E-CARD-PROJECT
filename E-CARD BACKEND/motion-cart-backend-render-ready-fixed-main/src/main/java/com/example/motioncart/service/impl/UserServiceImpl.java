package com.example.motioncart.service.impl;

import com.example.motioncart.dto.UserDTO;
import com.example.motioncart.entity.AppUser;
import com.example.motioncart.repository.UserRepository;
import com.example.motioncart.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepository repo){ this.repo = repo; }

    @Override
    public AppUser register(String name, String email, String password){
        AppUser u = AppUser.builder()
                .name(name).email(email).password(encoder.encode(password)).role("ROLE_USER").build();
        return repo.save(u);
    }

    @Override
    public AppUser findByEmail(String email){ return repo.findByEmail(email).orElse(null); }

    @Override
    public UserDTO toDTO(AppUser user){
        if(user==null) return null;
        return UserDTO.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).role(user.getRole()).build();
    }
}
