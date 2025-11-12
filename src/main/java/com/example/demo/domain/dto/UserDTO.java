package com.example.demo.domain.dto;

import com.example.demo.domain.valueObject.Email;
import com.example.demo.domain.valueObject.deserializer.EmailDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {

    private Long id;
    private String name;
    private int age;

    @JsonDeserialize(using = EmailDeserializer.class)
    private Email email;
    private String password;
}