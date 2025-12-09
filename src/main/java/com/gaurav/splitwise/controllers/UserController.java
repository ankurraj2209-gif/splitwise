package com.gaurav.splitwise.controllers;

import com.gaurav.splitwise.dtos.RegisterUserRequestDto;
import com.gaurav.splitwise.dtos.RegisterUserResponseDto;
import com.gaurav.splitwise.models.User;
import com.gaurav.splitwise.services.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    public UserService userService;

    public  UserController(UserService userService) {
        this.userService = userService;
    }

    public RegisterUserResponseDto registerUser
                      (RegisterUserRequestDto registerUserRequestDto) {

            User user;
            try {
                user = userService.registerUser(registerUserRequestDto.getPassword(),
                        registerUserRequestDto.getPhone(),
                        registerUserRequestDto.getUsername());
            }
            catch (Exception e) {}
        return null;
    }
}
