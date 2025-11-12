package com.example.demo.domain.dto;

import com.example.demo.domain.valueObject.Email;
import lombok.Builder;
import lombok.Data;

@Builder
public class UserResponseDTO {

    private Long id;
    private String name;
    private int age;
    private Email email;
}