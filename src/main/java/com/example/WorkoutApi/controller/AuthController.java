package com.example.WorkoutApi.controller;

import com.example.WorkoutApi.dtos.auth.AuthResponseDto;
import com.example.WorkoutApi.dtos.auth.LoginRequestDto;
import com.example.WorkoutApi.dtos.auth.RegisterRequestDto;
import com.example.WorkoutApi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service){
        this.service = service;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<AuthResponseDto> register(@Valid @RequestBody RegisterRequestDto dto){
        return ResponseEntity.status(201).body(service.register(dto));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto dto){
        return ResponseEntity.status(200).body(service.login(dto));
    }
}
