package com.backend.Quiz.Questions;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long>{

    List<Question> findByRoundOrderByIdAsc(Round round);

}

