package com.example.trolleyproblem.dto;

public class NextQuestionResponse {
    private final Long nextId;
    private final int index;
    private final int total;
    private final boolean done;

    public NextQuestionResponse(Long nextId, int index, int total, boolean done) {
        this.nextId = nextId;
        this.index = index;
        this.total = total;
        this.done = done;
    }

    public Long getNextId() {
        return nextId;
    }

    public int getIndex() {
        return index;
    }

    public int getTotal() {
        return total;
    }

    public boolean isDone() {
        return done;
    }
}
