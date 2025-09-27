package com.example.authservice.dtos.RegisterUser;

import com.example.authservice.dtos.ResponseStatus;
import com.example.authservice.models.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterResponseDTO {
    private String message;
    private ResponseStatus status;
    public static RegisterResponseDTO fromUser(User user){
        RegisterResponseDTO dto = new RegisterResponseDTO();
        dto.setMessage("User registered successfully with id: " + user.getId());
        dto.setStatus(ResponseStatus.SUCCESS);
        return dto;
    }
}
