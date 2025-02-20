package com.user_service.controller;

import com.user_service.dto.UserLoginDTO;
import com.user_service.dto.UserRegistrationDTO;
import com.user_service.dto.UserResponseDTO;
import com.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

  private final UserService userService;

  @PostMapping("/register")
  public ResponseEntity<UserResponseDTO> registerUser(@RequestBody UserRegistrationDTO userDTO) {
    UserResponseDTO response = userService.registerUser(userDTO);

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PostMapping("/login")
  public ResponseEntity<UserResponseDTO> loginUser(@RequestBody UserLoginDTO userLoginDTO) {
    UserResponseDTO response = userService.login(userLoginDTO);
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  public UserController(UserService userService) {
    this.userService = userService;
  }
}
