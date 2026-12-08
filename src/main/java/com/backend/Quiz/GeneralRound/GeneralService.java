package com.backend.Quiz.GeneralRound;

import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class GeneralService {

    private final QuestionRepository questionRepository;

    public GeneralService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public GeneralRoundResponse getGeneralRound() {

        List<Question> questions =
                questionRepository.findByRoundOrderByIdAsc(Round.GENERAL);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            questionSet.put("q" + (i + 1), question.getQuestionText());

            answers.put("a" + (i + 1), question.getCorrectAnswer());
        }

        GeneralRoundResponse response = new GeneralRoundResponse();

        response.setRound("General");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);

        return response;
    }


}
