package com.gaurav.splitwise.commands;

import org.springframework.stereotype.Component;

@Component
public interface Command {

    public boolean matches(String input);
    public void execute(String input);
}
