package com.backend.Quiz.RapidFireRound.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class RapidFireRoundResponse {
    private String round;
    private Map<String, String> question_set;
    private Map<String, String> answers;
    private Map<String, String> set;
}
