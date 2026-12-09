
package com.backend.Quiz.Questions;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionImportService {

    private final QuestionRepository questionRepository;

    public QuestionImportService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public int importQuestions(MultipartFile file) throws Exception {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("CSV file is empty");
        }

        List<Question> questions = new ArrayList<>();

        try (Reader reader = new InputStreamReader(
                file.getInputStream(), StandardCharsets.UTF_8);

             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setTrim(true)
                     .get()
                     .parse(reader)) {

            for (CSVRecord record : parser) {

                Question question = new Question();

                question.setQuestionText(record.get("question_text"));
                question.setCorrectAnswer(record.get("correct_answer"));

                question.setRound(
                        Round.valueOf(record.get("round").toUpperCase())
                );

                String categoryValue = record.get("category");

                if (categoryValue != null && !categoryValue.isBlank()) {
                    question.setCategory(
                            Category.valueOf(categoryValue.toUpperCase())
                    );
                }

                questions.add(question);
            }
        }

        questionRepository.saveAll(questions);

        return questions.size();
    }
}
