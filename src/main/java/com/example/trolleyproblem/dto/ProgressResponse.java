package com.example.trolleyproblem.dto;

public class ProgressResponse {
    private final long total;
    private final long voted;

    public ProgressResponse(long total, long voted) {
        this.total = total;
        this.voted = voted;
    }

    public long getTotal() {
        return total;
    }

    public long getVoted() {
        return voted;
    }
}
