package com.backend.Quiz.BuzzerRound;

import com.backend.Quiz.BuzzerRound.dto.BuzzerRoundResponse;
import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BuzzerService {
    private final QuestionRepository questionRepository;

    public BuzzerService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public BuzzerRoundResponse getBuzzerRound() {

        List<Question> questions =
                questionRepository.findByRoundOrderByIdAsc(Round.BUZZER);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            questionSet.put("q" + (i + 1), question.getQuestionText());

            answers.put("a" + (i + 1), question.getCorrectAnswer());
        }

        BuzzerRoundResponse response = new BuzzerRoundResponse();

        response.setRound("Buzzer");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);

        return response;
    }
    
}
