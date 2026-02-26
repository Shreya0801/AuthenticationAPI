package com.shreya.authapi.service;

import com.shreya.authapi.dto.RegisterRequestDTO;
import com.shreya.authapi.entity.User;
import com.shreya.authapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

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


}
