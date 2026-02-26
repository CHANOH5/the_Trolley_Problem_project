package com.example.trolleyproblem.repository;

import com.example.trolleyproblem.domain.VoteAggregate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteAggregateRepository extends JpaRepository<VoteAggregate, Long> {
    Optional<VoteAggregate> findByQuestionIdAndSegmentKey(Long questionId, String segmentKey);
}
