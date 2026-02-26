package com.example.trolleyproblem.repository;

import com.example.trolleyproblem.domain.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
