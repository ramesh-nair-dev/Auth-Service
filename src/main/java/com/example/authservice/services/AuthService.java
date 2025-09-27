package com.example.authservice.services;

import com.example.authservice.exceptions.PasswordMisMatchException;
import com.example.authservice.exceptions.UserAlreadyExistException;
import com.example.authservice.exceptions.UserNotFoundException;
import com.example.authservice.models.User;

public interface AuthService {
    User register(User user) throws UserAlreadyExistException;
    String login (User user) throws UserNotFoundException, PasswordMisMatchException;
}
