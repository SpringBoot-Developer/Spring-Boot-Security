package com.spring.security.dto;

import lombok.Data;

@Data
public class SignUpRequestDto {
    private String username;
    private String password;
}