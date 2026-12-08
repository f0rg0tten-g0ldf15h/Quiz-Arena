package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.Round;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AVQuestionRepository extends JpaRepository<AVquestion, Long> {

    List<AVquestion> findByRoundOrderByIdAsc(Round round);
}
