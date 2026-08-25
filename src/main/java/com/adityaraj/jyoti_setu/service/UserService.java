package com.adityaraj.jyoti_setu.service;

import com.adityaraj.jyoti_setu.dto.UserDto;
import com.adityaraj.jyoti_setu.entity.User;

public interface UserService {

    User getUserById(Long id);

    UserDto getMyProfile();
}
