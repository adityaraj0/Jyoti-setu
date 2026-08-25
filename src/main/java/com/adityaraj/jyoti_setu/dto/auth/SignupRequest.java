package com.adityaraj.jyoti_setu.dto.auth;

import lombok.Data;

@Data
public class SignupRequest {
    private String name;
    private String email;
    private String password;
}
