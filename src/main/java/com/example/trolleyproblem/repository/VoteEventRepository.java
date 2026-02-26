package com.example.trolleyproblem.repository;

import com.example.trolleyproblem.domain.VoteEvent;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VoteEventRepository extends JpaRepository<VoteEvent, Long> {
    boolean existsByQuestionIdAndSessionId(Long questionId, String sessionId);
    Optional<VoteEvent> findByQuestionIdAndSessionId(Long questionId, String sessionId);
    long countBySessionId(String sessionId);

    @Query("select v.question.id from VoteEvent v where v.sessionId = :sessionId")
    List<Long> findQuestionIdsBySessionId(@Param("sessionId") String sessionId);
}
