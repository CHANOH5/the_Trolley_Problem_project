package com.example.trolleyproblem.service;

import com.example.trolleyproblem.domain.Question;
import com.example.trolleyproblem.dto.QuestionDetailResponse;
import com.example.trolleyproblem.dto.QuestionItemResponse;
import com.example.trolleyproblem.exception.ApiException;
import com.example.trolleyproblem.repository.QuestionRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<QuestionItemResponse> getQuestions() {
        return questionRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream()
                .map(q -> new QuestionItemResponse(q.getId(), q.getTitle()))
                .toList();
    }

    public QuestionDetailResponse getQuestion(Long id) {
        Question q = questionRepository.findById(id)
                .orElseThrow(() -> new ApiException("NOT_FOUND", "문항을 찾을 수 없습니다.", HttpStatus.NOT_FOUND));
        return new QuestionDetailResponse(q.getId(), q.getTitle(), q.getOptionA(), q.getOptionB());
    }

    public long totalCount() {
        return questionRepository.count();
    }
}
