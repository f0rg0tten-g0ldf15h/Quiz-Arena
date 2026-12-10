package com.backend.Quiz.AudioVisualRound.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class AVRoundResponse {
    private String round;
    private Map<String, String> question_set;
    private Map<String, String> answers;
    private Map<String, String> filesUrl;
    private Map<String, String> filetypes;
}
