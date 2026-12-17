package com.backend.Quiz.RapidFireRound;

import com.backend.Quiz.RapidFireRound.RapidFireQuestions.RapidFireQuestions;
import com.backend.Quiz.RapidFireRound.RapidFireQuestions.RapidFireQuestionsRepository;
import com.backend.Quiz.RapidFireRound.dto.RapidFireRoundResponse;
import com.backend.Quiz.RapidFireRound.dto.RapidFireSetResponse;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.csv.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class RapidFireService {
    private final RapidFireQuestionsRepository questionRepository;

    public RapidFireService(RapidFireQuestionsRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public RapidFireRoundResponse getRapidFireRound() {

        List<RapidFireQuestions> questions = questionRepository.findAll();

        Map<String, RapidFireSetResponse> sets = new LinkedHashMap<>();

        for (RapidFireQuestions question : questions) {

            String setName = "set" + question.getSet();

            RapidFireSetResponse setResponse = sets.computeIfAbsent(
                    setName,
                    key -> {
                        RapidFireSetResponse newSet = new RapidFireSetResponse();
                        newSet.setQuestions(new LinkedHashMap<>());
                        newSet.setAnswers(new LinkedHashMap<>());
                        return newSet;
                    }
            );

            int questionNumber = setResponse.getQuestions().size() + 1;
            setResponse.setSet(String.valueOf(question.getSet()));
            setResponse.getQuestions().put(
                    "q" + questionNumber,
                    question.getQuestionText()
            );

            setResponse.getAnswers().put(
                    "a" + questionNumber,
                    question.getCorrectAnswer()
            );
        }

        RapidFireRoundResponse response = new RapidFireRoundResponse();

        response.setRound("Rapid Fire");
        response.setSets(sets);

        return response;
    }

    @Transactional
    public int importQuestions(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("CSV file is empty");
        }

        List<RapidFireQuestions> questions = new ArrayList<>();

        try (
                Reader reader = new InputStreamReader(
                        file.getInputStream(), StandardCharsets.UTF_8
                );

                CSVParser parser = CSVFormat.DEFAULT.builder()
                        .setHeader()
                        .setSkipHeaderRecord(true)
                        .setIgnoreEmptyLines(true)
                        .get()
                        .parse(reader)
        ) {

            Set<String> headers = parser.getHeaderMap().keySet();

            if (!headers.containsAll(
                    List.of("question", "answer", "set"))) {
                throw new IllegalArgumentException(
                        "CSV must contain question, answer, set columns"
                );
            }

            for (CSVRecord record : parser) {

                String question = record.get("question").trim();
                String answer = record.get("answer").trim();
                String set = record.get("set").trim();

                if (question.isEmpty() || answer.isEmpty() || set.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Empty field at CSV row " + record.getRecordNumber()
                    );
                }

                RapidFireQuestions rapidFire = new RapidFireQuestions();

                rapidFire.setQuestionText(question);
                rapidFire.setCorrectAnswer(answer);
                rapidFire.setSet(Integer.parseInt(set));

                questions.add(rapidFire);
            }
        }

        questionRepository.saveAll(questions);

        return questions.size();
    }
}
