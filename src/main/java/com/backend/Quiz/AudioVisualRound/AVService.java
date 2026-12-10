package com.backend.Quiz.AudioVisualRound;

import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import com.backend.Quiz.Questions.Round;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.backend.Quiz.Storage.FileStorageService;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AVService {

    private final AVQuestionRepository avQuestionRepository;
    private final FileStorageService fileStorageService;

    public AVService(
            AVQuestionRepository avQuestionRepository,
            FileStorageService fileStorageService) {
        this.avQuestionRepository = avQuestionRepository;
        this.fileStorageService = fileStorageService;
    }
    public AVRoundResponse getQuestions() {

        List<AVquestion> questions =
                avQuestionRepository.findByRoundOrderByIdAsc(Round.AUDIO_VISUAL);

        Map<String, String> questionSet = new LinkedHashMap<>();
        Map<String, String> answers = new LinkedHashMap<>();
        Map<String, String> files = new LinkedHashMap<>();
        Map<String, String> filetypes = new LinkedHashMap<>();

        for (AVquestion question : questions) {

            String id = String.valueOf(question.getId());

            questionSet.put(id, question.getQuestionText());
            answers.put(id, question.getCorrectAnswer());
            files.put(id, question.getFilePath());
            try {
                filetypes.put(id, fileStorageService.getContentType(question.getFilePath()));
            } catch (IOException e) {
                throw new RuntimeException("Could not determine file type", e);
            }
        }

        AVRoundResponse response = new AVRoundResponse();

        response.setRound("AUDIO_VISUAL");
        response.setQuestion_set(questionSet);
        response.setAnswers(answers);
        response.setFiles(files);
        response.setFiletypes(filetypes);

        return response;
    }

    @Transactional
    public AVquestion saveQuestion(
            String questionText,
            String correctAnswer,
            MultipartFile file) throws Exception {

        String filePath = fileStorageService.saveFile(file, "Uploads");

        try {
            AVquestion question = new AVquestion();

            question.setQuestionText(questionText);
            question.setCorrectAnswer(correctAnswer);
            question.setRound(Round.AUDIO_VISUAL);
            question.setCategory(null);
            question.setFilePath(filePath);

            return avQuestionRepository.save(question);

        } catch (Exception e) {
            try {
                fileStorageService.deleteFile(filePath);
            } catch (Exception cleanupException) {
                e.addSuppressed(cleanupException);
            }

            throw e;
        }
    }

}
