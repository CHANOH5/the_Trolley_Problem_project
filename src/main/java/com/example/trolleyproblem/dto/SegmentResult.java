package com.example.trolleyproblem.dto;

public class SegmentResult {
    private final long aCount;
    private final long bCount;
    private final long totalCount;
    private final double aPercent;
    private final double bPercent;

    public SegmentResult(long aCount, long bCount, long totalCount, double aPercent, double bPercent) {
        this.aCount = aCount;
        this.bCount = bCount;
        this.totalCount = totalCount;
        this.aPercent = aPercent;
        this.bPercent = bPercent;
    }

    public long getACount() {
        return aCount;
    }

    public long getBCount() {
        return bCount;
    }

    public long getTotalCount() {
        return totalCount;
    }

    public double getAPercent() {
        return aPercent;
    }

    public double getBPercent() {
        return bPercent;
    }
}
