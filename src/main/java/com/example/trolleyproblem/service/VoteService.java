package com.example.trolleyproblem.service;

import com.example.trolleyproblem.domain.*;
import com.example.trolleyproblem.dto.ResultResponse;
import com.example.trolleyproblem.dto.SegmentResult;
import com.example.trolleyproblem.dto.SummaryItemResponse;
import com.example.trolleyproblem.exception.ApiException;
import com.example.trolleyproblem.repository.QuestionRepository;
import com.example.trolleyproblem.repository.VoteAggregateRepository;
import com.example.trolleyproblem.repository.VoteEventRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VoteService {
    private final QuestionRepository questionRepository;
    private final VoteEventRepository voteEventRepository;
    private final VoteAggregateRepository voteAggregateRepository;

    public VoteService(QuestionRepository questionRepository,
                       VoteEventRepository voteEventRepository,
                       VoteAggregateRepository voteAggregateRepository) {
        this.questionRepository = questionRepository;
        this.voteEventRepository = voteEventRepository;
        this.voteAggregateRepository = voteAggregateRepository;
    }

    @Transactional
    public void vote(Long questionId, String sessionId, Gender gender, AgeGroup ageGroup, Choice choice, String ipHash) {
        if (voteEventRepository.existsByQuestionIdAndSessionId(questionId, sessionId)) {
            throw new ApiException("DUPLICATE_VOTE", "이미 투표한 문항입니다.", HttpStatus.CONFLICT);
        }

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ApiException("NOT_FOUND", "문항을 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

        VoteEvent voteEvent = new VoteEvent(question, sessionId, gender, ageGroup, choice, ipHash);
        voteEventRepository.save(voteEvent);

        updateAggregate(question, SegmentKeyUtil.all(), choice);
        updateAggregate(question, SegmentKeyUtil.gender(gender), choice);
        updateAggregate(question, SegmentKeyUtil.age(ageGroup), choice);
        updateAggregate(question, SegmentKeyUtil.genderAge(gender, ageGroup), choice);
    }

    public ResultResponse getResult(Long questionId, Gender gender, AgeGroup ageGroup) {
        VoteAggregate overall = voteAggregateRepository
                .findByQuestionIdAndSegmentKey(questionId, SegmentKeyUtil.all())
                .orElse(new VoteAggregate());

        VoteAggregate segment = voteAggregateRepository
                .findByQuestionIdAndSegmentKey(questionId, SegmentKeyUtil.genderAge(gender, ageGroup))
                .orElse(new VoteAggregate());

        return new ResultResponse(toSegmentResult(overall), toSegmentResult(segment));
    }

    public List<SummaryItemResponse> getSummary(Gender gender, AgeGroup ageGroup) {
        List<Question> questions = questionRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        return questions.stream()
                .map(q -> {
                    VoteAggregate overall = voteAggregateRepository
                            .findByQuestionIdAndSegmentKey(q.getId(), SegmentKeyUtil.all())
                            .orElse(new VoteAggregate());
                    VoteAggregate segment = voteAggregateRepository
                            .findByQuestionIdAndSegmentKey(q.getId(), SegmentKeyUtil.genderAge(gender, ageGroup))
                            .orElse(new VoteAggregate());
                    return new SummaryItemResponse(q.getId(), q.getTitle(), toSegmentResult(overall), toSegmentResult(segment));
                })
                .toList();
    }

    public String hashIp(String rawIp) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(rawIp.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new ApiException("HASH_ERROR", "해시 처리에 실패했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private SegmentResult toSegmentResult(VoteAggregate agg) {
        long total = agg.getTotalCount();
        double aPercent = total == 0 ? 0.0 : (double) agg.getACount() * 100.0 / total;
        double bPercent = total == 0 ? 0.0 : (double) agg.getBCount() * 100.0 / total;
        return new SegmentResult(agg.getACount(), agg.getBCount(), total, aPercent, bPercent);
    }

    private void updateAggregate(Question question, String key, Choice choice) {
        VoteAggregate aggregate = voteAggregateRepository
                .findByQuestionIdAndSegmentKey(question.getId(), key)
                .orElseGet(() -> new VoteAggregate(question, key));

        aggregate.increment(choice);
        try {
            voteAggregateRepository.save(aggregate);
        } catch (DataIntegrityViolationException ex) {
            VoteAggregate retry = voteAggregateRepository
                    .findByQuestionIdAndSegmentKey(question.getId(), key)
                    .orElse(new VoteAggregate(question, key));
            retry.increment(choice);
            voteAggregateRepository.save(retry);
        }
    }
}
