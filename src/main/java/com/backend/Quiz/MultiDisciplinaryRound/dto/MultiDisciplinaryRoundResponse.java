package com.backend.Quiz.MultiDisciplinaryRound.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class MultiDisciplinaryRoundResponse {

    private String round;
    private String category;
    private Map<String, String> question_set;
    private Map<String, String> answers;
}
