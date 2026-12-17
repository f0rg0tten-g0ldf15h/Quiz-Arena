package com.backend.Quiz.RapidFireRound.dto;

import lombok.Data;

import java.util.Map;

@Data
public class RapidFireSetResponse {
    private String set;
    private Map<String, String> questions;
    private Map<String, String> answers;

}
