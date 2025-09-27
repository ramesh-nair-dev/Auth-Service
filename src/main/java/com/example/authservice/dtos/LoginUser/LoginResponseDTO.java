package com.example.authservice.dtos.LoginUser;

import com.example.authservice.dtos.ResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {
    private String responseMessage;
    private String jwtToken;
    private ResponseStatus responseStatus;

    public static LoginResponseDTO fromUser(String jwtToken) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setResponseMessage("User logged in successfully");
        dto.setResponseStatus(ResponseStatus.SUCCESS);
        dto.setJwtToken(jwtToken);
        return dto;
    }
}
