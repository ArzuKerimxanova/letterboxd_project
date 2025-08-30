package org.example.letterboxd.mapper;


import org.example.letterboxd.entity.Users;
import org.example.letterboxd.model.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Users toUserEntity(UserDto userDto);
    UserDto toUserDto(Users users);
}
