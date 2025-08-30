package org.example.letterboxd.service;

import lombok.RequiredArgsConstructor;
import org.example.letterboxd.entity.Users;
import org.example.letterboxd.exception.NotFoundException;
import org.example.letterboxd.mapper.UserMapper;
import org.example.letterboxd.model.UserDto;
import org.example.letterboxd.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;


    public void register(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        var entity = userMapper.toUserEntity(userDto);
        entity.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userRepository.save(entity);
    }

//    public UserDto getByUsername(String username) {
//        Users users = userRepository.findByUsername(username).
//                orElseThrow(() -> new NotFoundException("User not found"));
//        return userMapper.toUserDto(users);
//    }

    public String login(String username, String password) {
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        return "Login successful";
    }


    public void deleteUser(String username) {
        Users users = userRepository.findByUsername(username).
                orElseThrow(() -> new NotFoundException("User not found"));
        userRepository.delete(users);
    }


    public void changePassword(String username, String oldPassword, String newPassword) {
        Users users = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (!passwordEncoder.matches(oldPassword, users.getPassword())) {
            throw new IllegalArgumentException("Old password does not match");
        }
        users.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(users);
    }
}
