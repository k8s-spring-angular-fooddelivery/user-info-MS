package com.masenjo.userinfo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.masenjo.userinfo.dto.UserDto;
import com.masenjo.userinfo.entity.User;

@Mapper
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User mapUserDtoToUser(UserDto userDto);
    UserDto mapUserToUserDto(User user);
}
