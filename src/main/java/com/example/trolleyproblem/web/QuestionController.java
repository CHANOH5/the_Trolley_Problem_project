package com.example.trolleyproblem.web;

import com.example.trolleyproblem.domain.AgeGroup;
import com.example.trolleyproblem.domain.Choice;
import com.example.trolleyproblem.domain.Gender;
import com.example.trolleyproblem.dto.ProgressResponse;
import com.example.trolleyproblem.dto.QuestionDetailResponse;
import com.example.trolleyproblem.dto.QuestionItemResponse;
import com.example.trolleyproblem.dto.ResultResponse;
import com.example.trolleyproblem.dto.NextQuestionResponse;
import com.example.trolleyproblem.dto.SummaryItemResponse;
import com.example.trolleyproblem.dto.VoteRequest;
import com.example.trolleyproblem.exception.ApiException;
import com.example.trolleyproblem.repository.VoteEventRepository;
import com.example.trolleyproblem.service.QuestionService;
import com.example.trolleyproblem.service.SessionUtil;
import com.example.trolleyproblem.service.VoteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class QuestionController {
    private final QuestionService questionService;
    private final VoteService voteService;
    private final VoteEventRepository voteEventRepository;

    public QuestionController(QuestionService questionService, VoteService voteService, VoteEventRepository voteEventRepository) {
        this.questionService = questionService;
        this.voteService = voteService;
        this.voteEventRepository = voteEventRepository;
    }

    @GetMapping("/questions")
    public List<QuestionItemResponse> questions() {
        return questionService.getQuestions();
    }

    @GetMapping("/q/{id}")
    public QuestionDetailResponse question(@PathVariable Long id) {
        return questionService.getQuestion(id);
    }

    @GetMapping("/progress")
    public ProgressResponse progress(HttpSession session) {
        String sessionId = session.getId();
        SessionUtil.requireGender(session);
        SessionUtil.requireAgeGroup(session);
        long total = questionService.totalCount();
        long voted = voteEventRepository.countBySessionId(sessionId);
        return new ProgressResponse(total, voted);
    }

    @GetMapping("/next")
    public NextQuestionResponse next(HttpSession session) {
        String sessionId = session.getId();
        SessionUtil.requireGender(session);
        SessionUtil.requireAgeGroup(session);
        List<QuestionItemResponse> questions = questionService.getQuestions();
        int total = questions.size();
        Set<Long> votedIds = new HashSet<>(voteEventRepository.findQuestionIdsBySessionId(sessionId));
        for (int i = 0; i < questions.size(); i++) {
            Long qId = questions.get(i).getId();
            if (!votedIds.contains(qId)) {
                return new NextQuestionResponse(qId, i + 1, total, false);
            }
        }
        return new NextQuestionResponse(null, total, total, true);
    }

    @PostMapping("/q/{id}/vote")
    public ResponseEntity<Void> vote(@PathVariable Long id,
                                     @Valid @RequestBody VoteRequest request,
                                     HttpServletRequest httpRequest,
                                     HttpSession session) {
        Gender gender = SessionUtil.requireGender(session);
        AgeGroup ageGroup = SessionUtil.requireAgeGroup(session);
        Choice choice = parseChoice(request.getChoice());
        String ipHash = voteService.hashIp(httpRequest.getRemoteAddr());

        voteService.vote(id, session.getId(), gender, ageGroup, choice, ipHash);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/q/{id}/result")
    public ResultResponse result(@PathVariable Long id, HttpSession session) {
        Gender gender = SessionUtil.requireGender(session);
        AgeGroup ageGroup = SessionUtil.requireAgeGroup(session);
        boolean voted = voteEventRepository.existsByQuestionIdAndSessionId(id, session.getId());
        if (!voted) {
            throw new ApiException("RESULT_FORBIDDEN", "투표 후 결과를 확인할 수 있습니다.", HttpStatus.FORBIDDEN);
        }
        return voteService.getResult(id, gender, ageGroup);
    }

    @GetMapping("/summary")
    public List<SummaryItemResponse> summary(HttpSession session) {
        String sessionId = session.getId();
        Gender gender = SessionUtil.requireGender(session);
        AgeGroup ageGroup = SessionUtil.requireAgeGroup(session);
        long total = questionService.totalCount();
        long voted = voteEventRepository.countBySessionId(sessionId);
        if (total > 0 && voted < total) {
            throw new ApiException("SUMMARY_FORBIDDEN", "모든 문항 완료 후 결과를 확인할 수 있습니다.", HttpStatus.FORBIDDEN);
        }
        return voteService.getSummary(gender, ageGroup);
    }

    private Choice parseChoice(String raw) {
        if (raw == null) {
            throw new ApiException("BAD_REQUEST", "선택값이 올바르지 않습니다.", HttpStatus.BAD_REQUEST);
        }
        if ("A".equalsIgnoreCase(raw)) {
            return Choice.A;
        }
        if ("B".equalsIgnoreCase(raw)) {
            return Choice.B;
        }
        throw new ApiException("BAD_REQUEST", "선택값이 올바르지 않습니다.", HttpStatus.BAD_REQUEST);
    }
}
