package com.example.demo.domain.enums;

public enum UserRoleEnum {

    USER(0, "USER"),
    ADMIN(1, "ADMIN");

    private final Integer value;
    private final String description;

    UserRoleEnum(final Integer value, final String description) {
        this.value = value;
        this.description = description;
    }

    public static UserRoleEnum fromValue(Integer value) {
        for (UserRoleEnum status : values()) {
            if (status.toValue().equals(value)) return status;
        }
        throw new IllegalArgumentException(String.format("O valor do ENUM é inválido %s", value));
    }

    public String getDescription() {
        return description;
    }

    public Integer toValue() {
        return value;
    }

    public String toString() {
        return value.toString();
    }
}
