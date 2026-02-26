package com.example.trolleyproblem.domain;

public enum Gender {
    M, F, NA;

    public static Gender fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (Gender value : values()) {
            if (value.name().equalsIgnoreCase(code)) {
                return value;
            }
        }
        return null;
    }
}
