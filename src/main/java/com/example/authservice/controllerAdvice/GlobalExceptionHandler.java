package com.example.authservice.controllerAdvice;

import com.example.authservice.dtos.ExceptionDTO;
import com.example.authservice.dtos.ResponseStatus;
import com.example.authservice.exceptions.PasswordMisMatchException;
import com.example.authservice.exceptions.UserAlreadyExistException;
import com.example.authservice.exceptions.UserNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ExceptionDTO> handleUserAlreadyExistException(Exception ex) {
        ExceptionDTO exceptionDTO = new ExceptionDTO();
        exceptionDTO.setErrorMessage(ex.getMessage());
        exceptionDTO.setResolutionDetails("Please try with a different username or email.");
        exceptionDTO.setResponseStatus(ResponseStatus.FAILURE);
        return ResponseEntity.badRequest().body(exceptionDTO);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionDTO> handleUserNotFoundException(Exception ex) {
        ExceptionDTO exceptionDTO = new ExceptionDTO();
        exceptionDTO.setErrorMessage(ex.getMessage());
        exceptionDTO.setResolutionDetails("Please check email or register if you are a new user.");
        exceptionDTO.setResponseStatus(ResponseStatus.FAILURE);
        return ResponseEntity.badRequest().body(exceptionDTO);
    }

    @ExceptionHandler(PasswordMisMatchException.class)
    public ResponseEntity<ExceptionDTO> handlePasswordMisMatchException(Exception ex) {
        ExceptionDTO exceptionDTO = new ExceptionDTO();
        exceptionDTO.setErrorMessage(ex.getMessage());
        exceptionDTO.setResolutionDetails("Please check your password and try again.");
        exceptionDTO.setResponseStatus(ResponseStatus.FAILURE);
        return ResponseEntity.badRequest().body(exceptionDTO);
    }

}
