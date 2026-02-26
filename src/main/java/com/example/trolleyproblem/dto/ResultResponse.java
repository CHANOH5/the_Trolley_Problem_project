package com.example.trolleyproblem.dto;

public class ResultResponse {
    private final SegmentResult overall;
    private final SegmentResult segment;

    public ResultResponse(SegmentResult overall, SegmentResult segment) {
        this.overall = overall;
        this.segment = segment;
    }

    public SegmentResult getOverall() {
        return overall;
    }

    public SegmentResult getSegment() {
        return segment;
    }
}
