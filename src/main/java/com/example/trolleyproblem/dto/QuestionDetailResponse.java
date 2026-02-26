package com.example.trolleyproblem.dto;

public class QuestionDetailResponse {
    private final Long id;
    private final String title;
    private final String optionA;
    private final String optionB;

    public QuestionDetailResponse(Long id, String title, String optionA, String optionB) {
        this.id = id;
        this.title = title;
        this.optionA = optionA;
        this.optionB = optionB;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }
}
