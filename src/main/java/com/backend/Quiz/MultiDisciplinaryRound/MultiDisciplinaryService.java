
package com.backend.Quiz.MultiDisciplinaryRound;

import com.backend.Quiz.MultiDisciplinaryRound.dto.MultiDisciplinaryRoundResponse;
import com.backend.Quiz.Questions.Category;
import com.backend.Quiz.Questions.Question;
import com.backend.Quiz.Questions.QuestionRepository;
import com.backend.Quiz.Questions.Round;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MultiDisciplinaryService {

    private final QuestionRepository questionRepository;

    public MultiDisciplinaryService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public MultiDisciplinaryRoundResponse getMultiDisciplinaryScienceRound() {
        return getCategoryRound(Category.SCIENCE_AND_IT);
    }

    public MultiDisciplinaryRoundResponse getMultiDisciplinaryHistoryRound() {
        return getCategoryRound(Category.HISTORY_AND_GEOGRAPHY);
    }

    public MultiDisciplinaryRoundResponse getMultiDisciplinarySportsRound() {
        return getCategoryRound(Category.SPORTS_AND_CULTURE);
    }

    public MultiDisciplinaryRoundResponse getMultiDisciplinaryInternationalRound() {
        return getCategoryRound(Category.INTERNATIONAL_AFFAIRS);
    }

    public MultiDisciplinaryRoundResponse getMultiDisciplinaryContemporaryRound() {
        return getCategoryRound(Category.CONTEMPORARY_ISSUES);
    }

    private MultiDisciplinaryRoundResponse getCategoryRound(Category category) {

        List<Question> questions =
                questionRepository.findByRoundOrderByIdAsc(
                        Round.MULTIDISCIPLINARY
                );

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();

        int j = 0;

        for (Question question : questions) {

            if (question.getCategory() == category) {

                j++;

                questionSet.put("q" + j, question.getQuestionText());
                answers.put("a" + j, question.getCorrectAnswer());
            }
        }

        MultiDisciplinaryRoundResponse response =
                new MultiDisciplinaryRoundResponse();

        response.setRound("MultiDisciplinary");
        response.setCategory(category.toString());
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);

        return response;
    }
}
