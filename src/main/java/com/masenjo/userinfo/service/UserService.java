package com.masenjo.userinfo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.masenjo.userinfo.dto.UserDto;
import com.masenjo.userinfo.entity.User;
import com.masenjo.userinfo.mapper.UserMapper;
import com.masenjo.userinfo.repo.UserRepo;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    public UserDto addUser(UserDto userDto) {
        User savedUser = userRepo.save(UserMapper.INSTANCE.mapUserDtoToUser(userDto));
        return UserMapper.INSTANCE.mapUserToUserDto(savedUser);
    }

    public ResponseEntity<UserDto> fetchUserDetailsById(Integer userId) {
        Optional<User> fetchedUser = userRepo.findById(userId);
        if (fetchedUser.isPresent()) {
            return ResponseEntity.ok(UserMapper.INSTANCE.mapUserToUserDto(fetchedUser.get()));
        }
        return ResponseEntity.notFound().build();
    }

}
