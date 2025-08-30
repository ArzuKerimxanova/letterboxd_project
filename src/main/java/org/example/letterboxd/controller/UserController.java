package org.example.letterboxd.controller;

import lombok.RequiredArgsConstructor;
import org.example.letterboxd.model.UserDto;
import org.example.letterboxd.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
      private final UserService userService;

//      @GetMapping
//      public UserDto getByUsername(UserDto userDto) {
//          return userService.getByUsername(userDto.getUsername());
//      }

      @PostMapping
      public void register(UserDto userDto) {
          userService.register(userDto);
      }

      @DeleteMapping
      public void deleteUser(String userName) {
          userService.deleteUser(userName);
      }

      @PutMapping
      public void changePassword(String userName, String oldPassword, String newPassword) {
          userService.changePassword(userName, oldPassword, newPassword);
      }
}
