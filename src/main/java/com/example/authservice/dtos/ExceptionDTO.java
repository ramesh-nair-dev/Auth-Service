package com.example.authservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExceptionDTO {
    public String errorMessage;
    public ResponseStatus responseStatus;
    public String resolutionDetails;
}
