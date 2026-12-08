package com.backend.Quiz.RapidFireRound;

import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import com.backend.Quiz.RapidFireRound.dto.RapidFireRoundResponse;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RapidFireService {
    private final QuestionRepository questionRepository;

    public RapidFireService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public RapidFireRoundResponse getRapidFireRound() {

        List<Question> questions =
                questionRepository.findByRoundOrderByIdAsc(Round.RAPID_FIRE);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            questionSet.put("q" + (i + 1), question.getQuestionText());

            answers.put("a" + (i + 1), question.getCorrectAnswer());
        }

        RapidFireRoundResponse response = new RapidFireRoundResponse();

        response.setRound("Rapid Fire");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);

        return response;
    }
}
