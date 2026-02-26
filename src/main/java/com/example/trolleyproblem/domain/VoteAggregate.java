package com.example.trolleyproblem.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "vote_aggregate",
        uniqueConstraints = @UniqueConstraint(name = "uk_vote_aggregate_question_segment", columnNames = {"question_id", "segment_key"})
)
public class VoteAggregate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(name = "segment_key", nullable = false, length = 50)
    private String segmentKey;

    @Column(name = "a_count", nullable = false)
    private long aCount;

    @Column(name = "b_count", nullable = false)
    private long bCount;

    @Column(name = "total_count", nullable = false)
    private long totalCount;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    public VoteAggregate() {
    }

    public VoteAggregate(Question question, String segmentKey) {
        this.question = question;
        this.segmentKey = segmentKey;
    }

    public Long getId() {
        return id;
    }

    public Question getQuestion() {
        return question;
    }

    public String getSegmentKey() {
        return segmentKey;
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

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void increment(Choice choice) {
        if (choice == Choice.A) {
            aCount++;
        } else {
            bCount++;
        }
        totalCount++;
        updatedAt = Instant.now();
    }
}
