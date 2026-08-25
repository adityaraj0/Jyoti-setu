package com.adityaraj.jyoti_setu.service;

import com.adityaraj.jyoti_setu.dto.auth.LoginRequest;
import com.adityaraj.jyoti_setu.dto.auth.LoginResponse;
import com.adityaraj.jyoti_setu.dto.auth.SignupRequest;

public interface AuthService {

    LoginResponse login(LoginRequest loginRequest);

    LoginResponse signup(SignupRequest signupRequest);

}
