package com.gaurav.splitwise.commands;

import com.gaurav.splitwise.controllers.UserController;
import com.gaurav.splitwise.dtos.RegisterUserRequestDto;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class RegisterUserCommand implements Command {

    private UserController userController;

    public RegisterUserCommand(UserController userController) {
        this.userController = userController;
    }

    @Override
    public boolean matches(String input) {
        List<String> inpWords = Arrays.stream(input.split(" ")).toList();
        if (inpWords.size()==4 && inpWords.get(0).
                equalsIgnoreCase(CommandKeyword.REGISTER_USER)) {
            return true;
        }
        return false;
    }

    @Override
    public void execute(String input) {
    List<String> inpWords = Arrays.stream(input.split(" ")).toList();
        RegisterUserRequestDto registerUserRequestDto = new RegisterUserRequestDto();
        registerUserRequestDto.setUsername(inpWords.get(3));
        registerUserRequestDto.setPassword(inpWords.get(1));
        registerUserRequestDto.setPhone(inpWords.get(2));

         userController.registerUser(registerUserRequestDto);
    }
}
