package com.example.trolleyproblem.dto;

public class SummaryItemResponse {
    private final Long id;
    private final String title;
    private final SegmentResult overall;
    private final SegmentResult segment;

    public SummaryItemResponse(Long id, String title, SegmentResult overall, SegmentResult segment) {
        this.id = id;
        this.title = title;
        this.overall = overall;
        this.segment = segment;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public SegmentResult getOverall() {
        return overall;
    }

    public SegmentResult getSegment() {
        return segment;
    }
}
