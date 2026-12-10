package com.backend.Quiz.AudioVisualRound;


import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @Operation(
            summary = "Upload Audio Visual Question",
            description = "Uploads an audio file and saves its associated question and answer"
    )
    public AVquestion saveQuestion(
            @RequestParam String questionText,
            @RequestParam String correctAnswer,
            @RequestParam MultipartFile file
    ) throws Exception {

        return avRoundService.saveQuestion(
                questionText,
                correctAnswer,
                file
        );
    }
}
