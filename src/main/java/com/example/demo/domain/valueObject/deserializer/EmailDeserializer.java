package com.example.demo.domain.valueObject.deserializer;

import com.example.demo.domain.valueObject.Email;
import com.example.demo.exception.IntegrationException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import org.springframework.http.HttpStatus;

import java.io.IOException;

public class EmailDeserializer extends JsonDeserializer<Email> {

    @Override
    public Email deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String emailValue = p.getValueAsString();

        try {
            return new Email(emailValue);
        } catch (IllegalArgumentException e) {

            throw new IntegrationException("Email inválido: " + emailValue + ". ", HttpStatus.EXPECTATION_FAILED.value(), e.getMessage());
        }
    }
}