package com.example.authservice.controller;

import com.example.authservice.dtos.LoginUser.LoginRequestDTO;
import com.example.authservice.dtos.LoginUser.LoginResponseDTO;
import com.example.authservice.dtos.RegisterUser.RegisterRequestDTO;
import com.example.authservice.dtos.RegisterUser.RegisterResponseDTO;
import com.example.authservice.exceptions.PasswordMisMatchException;
import com.example.authservice.exceptions.UserAlreadyExistException;
import com.example.authservice.exceptions.UserNotFoundException;
import com.example.authservice.models.User;
import com.example.authservice.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;


    public AuthController(
            AuthService authService
    ) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> RegisterUser(
            @RequestBody RegisterRequestDTO registerRequestDTO
    ) throws UserAlreadyExistException {
        User userResponse = authService.register(RegisterRequestDTO.toUser(registerRequestDTO));
        return ResponseEntity.ok(RegisterResponseDTO.fromUser(userResponse));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginUser(
            @RequestBody LoginRequestDTO loginRequestDTO
    ) throws UserNotFoundException, PasswordMisMatchException {
        String responseToken = authService.login(LoginRequestDTO.toUser(loginRequestDTO));
        return ResponseEntity.ok(LoginResponseDTO.fromUser(responseToken));
    }

}
