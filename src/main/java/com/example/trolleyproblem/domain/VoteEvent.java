package com.example.trolleyproblem.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "vote_event",
        uniqueConstraints = @UniqueConstraint(name = "uk_vote_event_question_session", columnNames = {"question_id", "session_id"})
)
public class VoteEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(name = "session_id", nullable = false, length = 100)
    private String sessionId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "age_group", nullable = false, length = 10)
    private AgeGroup ageGroup;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 2)
    private Choice choice;

    @Column(name = "ip_hash", nullable = false, length = 64)
    private String ipHash;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    public VoteEvent() {
    }

    public VoteEvent(Question question, String sessionId, Gender gender, AgeGroup ageGroup, Choice choice, String ipHash) {
        this.question = question;
        this.sessionId = sessionId;
        this.gender = gender;
        this.ageGroup = ageGroup;
        this.choice = choice;
        this.ipHash = ipHash;
    }

    public Long getId() {
        return id;
    }

    public Question getQuestion() {
        return question;
    }

    public String getSessionId() {
        return sessionId;
    }

    public Gender getGender() {
        return gender;
    }

    public AgeGroup getAgeGroup() {
        return ageGroup;
    }

    public Choice getChoice() {
        return choice;
    }

    public String getIpHash() {
        return ipHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
