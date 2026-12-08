package com.backend.Quiz.AudioVisualRound;


import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/audio-visual")
@Tag(name = "Audio Visual Round", description = "Audio Visual quiz round APIs")
public class AVController {
    private final AVService avRoundService;


    public AVController(AVService avRoundService) {
        this.avRoundService = avRoundService;
    }

    @GetMapping
    @Operation(
            summary = "Get Audio Visual Round",
            description = "Returns all question, file path and their corresponding answers"
    )
    public AVRoundResponse getQuestions() {
        return avRoundService.getQuestions();
    }
}
