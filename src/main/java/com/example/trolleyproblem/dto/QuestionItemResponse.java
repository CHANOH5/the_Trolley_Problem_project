package com.example.trolleyproblem.dto;

public class QuestionItemResponse {
    private final Long id;
    private final String title;

    public QuestionItemResponse(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
