package com.example.demo.domain.dto;

import lombok.Getter;

@Getter
public class AuthRequestDTO {
    private String email;
    private String password;
}