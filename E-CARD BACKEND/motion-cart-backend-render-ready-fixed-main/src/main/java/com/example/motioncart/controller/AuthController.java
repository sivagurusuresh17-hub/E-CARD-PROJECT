package com.example.motioncart.controller;

import com.example.motioncart.dto.UserDTO;
import com.example.motioncart.entity.AppUser;
import com.example.motioncart.service.UserService;
import com.example.motioncart.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, AuthenticationManager authenticationManager, JwtUtil jwtUtil){
        this.userService = userService; this.authenticationManager = authenticationManager; this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody Map<String,String> body){
        AppUser u = userService.register(body.get("name"), body.get("email"), body.get("password"));
        return ResponseEntity.ok(userService.toDTO(u));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(body.get("email"), body.get("password")));
        String token = jwtUtil.generateToken(auth);
        return ResponseEntity.ok(Map.of("token", token));
    }
}
