package com.backend.Quiz.RapidFireRound;

import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import com.backend.Quiz.RapidFireRound.RapidFireQuestions.RapidFireQuestions;
import com.backend.Quiz.RapidFireRound.RapidFireQuestions.RapidFireQuestionsRepository;
import com.backend.Quiz.RapidFireRound.dto.RapidFireRoundResponse;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RapidFireService {
    private final RapidFireQuestionsRepository questionRepository;

    public RapidFireService(RapidFireQuestionsRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public RapidFireRoundResponse getRapidFireRound() {

        List<RapidFireQuestions> questions =
                questionRepository.findAll();

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();
        Map<String, String> set = new LinkedHashMap<>();

        for (int i = 0; i < questions.size(); i++) {

            RapidFireQuestions question = questions.get(i);

            questionSet.put("q" + (i + 1), question.getQuestionText());

            answers.put("a" + (i + 1), question.getCorrectAnswer());

            set.put("q"+(i + 1), String.valueOf(question.getSet()));
        }

        RapidFireRoundResponse response = new RapidFireRoundResponse();

        response.setRound("Rapid Fire");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);
        response.setSet(set);

        return response;
    }
}
