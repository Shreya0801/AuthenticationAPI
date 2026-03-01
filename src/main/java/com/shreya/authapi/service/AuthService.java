package com.shreya.authapi.service;

import com.shreya.authapi.dto.LoginRequestDTO;
import com.shreya.authapi.dto.RegisterRequestDTO;
import com.shreya.authapi.entity.User;
import com.shreya.authapi.repository.UserRepository;
import com.shreya.authapi.security.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JWTService jwtService;

    public String registerUser(RegisterRequestDTO registerRequestDTO){
        if(userRepository.findByEmail(registerRequestDTO.getEmail()).isPresent()){
            throw new RuntimeException("Email already exist.");
        }

        String hashedPassword = passwordEncoder.encode(registerRequestDTO.getPassword());

        User user = new User();
        user.setName(registerRequestDTO.getName());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(hashedPassword);
        userRepository.save(user);

        return "User registered successfully.";
    }

    public String loginUser(LoginRequestDTO loginRequestDTO){
        User user = userRepository.findByEmail(loginRequestDTO.getEmail()).orElseThrow(()->new RuntimeException("User not found. Register first"));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid Password");
        }
//        return "User logged in successfully.";
        String token = jwtService.generateToken(user.getEmail());
        return token;
    }

}
