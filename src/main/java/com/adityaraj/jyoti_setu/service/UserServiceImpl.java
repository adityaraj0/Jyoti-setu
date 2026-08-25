package com.adityaraj.jyoti_setu.service;

import com.adityaraj.jyoti_setu.dto.UserDto;
import com.adityaraj.jyoti_setu.entity.User;
import com.adityaraj.jyoti_setu.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import static com.adityaraj.jyoti_setu.util.AppUtils.getCurrentUser;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;
    private final ModelMapper modelMapper;

    @Override
    public User getUserById(Long id){
        return userRepo.findById(id)
                .orElseThrow(()->
                        new RuntimeException("User not found")
                );
    }

    @Override
    public UserDto getMyProfile() {

        User user = getCurrentUser();
        log.info("Getting the profile for user with id;{}", user.getId());
        return modelMapper.map(user, UserDto.class);

    }

}
