package com.backend.Quiz.RapidFireRound.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Data
@Getter
@Setter
@NoArgsConstructor
public class RapidFireRoundResponse {

    private String round;
    private Map<String, RapidFireSetResponse> sets;

}
