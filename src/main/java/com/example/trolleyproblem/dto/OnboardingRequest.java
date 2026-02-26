package com.example.trolleyproblem.dto;

import jakarta.validation.constraints.NotBlank;

public class OnboardingRequest {
    @NotBlank
    private String gender;

    @NotBlank
    private String ageGroup;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }
}
