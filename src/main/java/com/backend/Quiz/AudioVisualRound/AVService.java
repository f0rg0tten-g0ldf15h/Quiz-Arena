package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.AudioVisualRound.dto.AVRetrieve;
import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Service
public class AVService {

    private final AVQuestionRepository avQuestionRepository;

    public AVService(AVQuestionRepository avQuestionRepository) {
        this.avQuestionRepository = avQuestionRepository;
    }

    public AVRoundResponse getQuestions() {

        List<AVquestions> questions = avQuestionRepository.findAll();

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answerSet = new LinkedHashMap<>();
        Map<String, String> filesUrl = new LinkedHashMap<>();
        Map<String, String> filetypes = new LinkedHashMap<>();

        for (AVquestions question : questions) {

            String id = String.valueOf(question.getId());

            questionSet.put(id, question.getQuestionText());
            answerSet.put(id, question.getCorrectAnswer());

            filesUrl.put(
                    id,
                    "/api/audio-visual/file/" + id
            );

            filetypes.put(id, question.getFileType());
        }

        AVRoundResponse response = new AVRoundResponse();

        response.setRound("AUDIO_VISUAL");
        response.setQuestion_set(questionSet);
        response.setAnswers(answerSet);
        response.setFilesUrl(filesUrl);
        response.setFiletypes(filetypes);

        return response;
    }

    public String saveQuestion(AVRetrieve retrieve) throws IOException{
        AVquestions question = new AVquestions();

        question.setQuestionText(retrieve.getQuestion());
        question.setCorrectAnswer(retrieve.getAnswer());

        question.setFile(retrieve.getFile().getBytes());

        question.setFileType(retrieve.getFile().getContentType());

        avQuestionRepository.save(question);

        return "Question saved successfully";
    }

    public AVquestions getQuestion(Long id) {
        return avQuestionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }


}
