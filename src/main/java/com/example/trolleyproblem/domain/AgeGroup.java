package com.example.trolleyproblem.domain;

public enum AgeGroup {
    S10("10s"),
    S20("20s"),
    S30("30s"),
    S40("40s"),
    S50("50s"),
    S60PLUS("60plus"),
    NA("NA");

    private final String code;

    AgeGroup(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static AgeGroup fromCode(String code) {
        if (code == null) {
            return null;
        }
        for (AgeGroup value : values()) {
            if (value.code.equalsIgnoreCase(code)) {
                return value;
            }
        }
        return null;
    }
}
