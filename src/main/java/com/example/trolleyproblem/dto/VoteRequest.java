package com.example.trolleyproblem.dto;

import jakarta.validation.constraints.NotBlank;

public class VoteRequest {
    @NotBlank
    private String choice;

    public String getChoice() {
        return choice;
    }

    public void setChoice(String choice) {
        this.choice = choice;
    }
}
