package com.example.demo.domain.entity;

import com.example.demo.domain.enums.UserRoleEnum;
import com.example.demo.domain.enums.converters.EnumColumnConverter;
import com.example.demo.domain.valueObject.Email;
import com.example.demo.domain.valueObject.converters.EmailConverter;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    private Integer age;

    @Column(nullable = false, unique = true, length = 255)
    @Convert(converter = EmailConverter.class)
    private Email email;

    @Column(nullable = false)
    private String password;

    @Convert(converter = EnumColumnConverter.class)
    @Column(nullable = false)
    private UserRoleEnum roles;

    @Column(precision = 15, scale = 2)
    private BigDecimal balance;

    private LocalDate birthDate;

    private LocalDateTime createdAt;

    private Boolean active;

}
