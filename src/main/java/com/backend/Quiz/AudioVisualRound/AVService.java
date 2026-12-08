package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import com.backend.Quiz.Questions.Round;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AVService {

    private final AVQuestionRepository avQuestionRepository;

    public AVService(AVQuestionRepository avQuestionRepository) {
        this.avQuestionRepository = avQuestionRepository;
    }

    public AVRoundResponse getQuestions() {

        List<AVquestion> questions =
                avQuestionRepository.findByRoundOrderByIdAsc(Round.AUDIO_VISUAL);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();
        Map<String, String> files = new LinkedHashMap<>();

        for (AVquestion question : questions) {

            String id = String.valueOf(question.getId());

            questionSet.put(id, question.getQuestionText());
            answers.put(id, question.getCorrectAnswer());
            files.put(id, question.getFilePath());
        }

        AVRoundResponse response = new AVRoundResponse();

        response.setRound("AUDIO_VISUAL");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);
        response.setFiles(files);

        return response;
    }
}
