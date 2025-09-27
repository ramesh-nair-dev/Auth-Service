package com.example.authservice.services;

import com.example.authservice.exceptions.PasswordMisMatchException;
import com.example.authservice.exceptions.UserAlreadyExistException;
import com.example.authservice.exceptions.UserNotFoundException;
import com.example.authservice.models.User;
import com.example.authservice.repository.UserRepository;
import com.example.authservice.utils.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SelfAuthService implements AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public SelfAuthService(
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder,
            JwtUtils jwtUtils
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }
    @Override
    public User register(User user) throws UserAlreadyExistException {
        Optional<User> userOptional = userRepository.findByEmail(user.getEmail());
        if(userOptional.isPresent()){
            throw new UserAlreadyExistException("User with email "+user.getEmail()+" already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);

    }

    @Override
    public String login(User user) throws UserNotFoundException, PasswordMisMatchException {
        Optional<User> userOptional = userRepository.findByEmail(user.getEmail());
        if(userOptional.isEmpty()){
            throw new UserNotFoundException("User with email "+user.getEmail()+" not found");
        }
        User existingUser = userOptional.get();
        if(!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())){
            throw new PasswordMisMatchException("Password is incorrect");
        }
        return jwtUtils.generateToken(existingUser.getName());

    }


}
