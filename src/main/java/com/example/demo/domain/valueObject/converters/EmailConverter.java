package com.example.demo.domain.valueObject.converters;

import com.example.demo.domain.valueObject.Email;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class EmailConverter implements AttributeConverter<Email, String> {

    @Override
    public String convertToDatabaseColumn(Email email) {
        if (email == null) return null;
        return email.getValue(); // Salva a string no banco
    }

    @Override
    public Email convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) return null;
        return new Email(dbData); // Constrói o objeto Email a partir da string
    }
}
