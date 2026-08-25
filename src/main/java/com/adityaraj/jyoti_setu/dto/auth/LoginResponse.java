package com.adityaraj.jyoti_setu.dto.auth;

import com.adityaraj.jyoti_setu.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class LoginResponse {

    private String accessToken;
    private String tokenType;
}
