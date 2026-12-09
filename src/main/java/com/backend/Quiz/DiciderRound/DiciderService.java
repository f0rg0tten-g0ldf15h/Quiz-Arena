package com.backend.Quiz.DiciderRound;

import com.backend.Quiz.DiciderRound.dto.DiciderRoundResponse;
import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DiciderService {
    private final QuestionRepository questionRepository;

    public DiciderService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public DiciderRoundResponse getDiciderRound() {

        List<Question> questions =
                questionRepository.findByRoundOrderByIdAsc(Round.DICIDER);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            questionSet.put("q" + (i + 1), question.getQuestionText());

            answers.put("a" + (i + 1), question.getCorrectAnswer());
        }

        DiciderRoundResponse response = new DiciderRoundResponse();

        response.setRound("Dicider");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);

        return response;
    }
}
