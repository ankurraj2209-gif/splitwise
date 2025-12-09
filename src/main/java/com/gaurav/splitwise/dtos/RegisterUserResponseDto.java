package com.gaurav.splitwise.dtos;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.web.client.RestTemplateBuilder;

@Getter
@Setter
public class RegisterUserResponseDto {
    private Long  id;
    private String status;
    private String message;
  RestTemplateBuilder builder;
}
