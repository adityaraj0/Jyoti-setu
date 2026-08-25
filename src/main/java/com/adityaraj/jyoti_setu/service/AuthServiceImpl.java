package com.adityaraj.jyoti_setu.service;

import com.adityaraj.jyoti_setu.dto.auth.LoginResponse;
import com.adityaraj.jyoti_setu.dto.auth.SignupRequest;
import com.adityaraj.jyoti_setu.entity.User;
import com.adityaraj.jyoti_setu.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse signup(SignupRequest  signupRequest) {
        if(userRepo.existsByEmail(signupRequest.getEmail())){
                throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setName(signupRequest.getName());
        user.setEmail(signupRequest.getEmail());

        user.setPassword(
                passwordEncoder.encode(signupRequest.getPassword())
        );

        User savedUser=userRepo.save(user);

        return new LoginResponse(
                "aman",
                "Bearer"
        );

    }

}
