package com.backend.Quiz.AudioVisualRound.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
public class AVRetrieve {
    private String question;
    private String answer;
    private MultipartFile file;
    private String fileType;
}
