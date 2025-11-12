package com.example.demo.domain.enums.converters;


import com.example.demo.domain.enums.UserRoleEnum;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

import static java.util.Objects.nonNull;

@Converter
public class EnumColumnConverter implements AttributeConverter<UserRoleEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(UserRoleEnum attribute) {
        return nonNull(attribute) ? attribute.toValue() : null;
    }

    @Override
    public UserRoleEnum convertToEntityAttribute(Integer column) {
        return nonNull(column) ? UserRoleEnum.fromValue(column) : null;
    }
}
