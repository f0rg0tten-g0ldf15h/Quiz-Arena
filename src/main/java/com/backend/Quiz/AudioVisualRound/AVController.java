package com.backend.Quiz.AudioVisualRound;


import com.backend.Quiz.AudioVisualRound.dto.AVRetrieve;
import com.backend.Quiz.AudioVisualRound.dto.AVRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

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
    public String saveQuestion(
            @RequestParam String questionText,
            @RequestParam String correctAnswer,
            @RequestParam MultipartFile file,
            @RequestParam String fileType
    ) throws Exception {

        AVRetrieve retrieve = new AVRetrieve();
        retrieve.setQuestion(questionText);
        retrieve.setAnswer(correctAnswer);
        retrieve.setFile(file);
        retrieve.setFileType(fileType);

        return avRoundService.saveQuestion(retrieve);
    }

    @GetMapping("/file/{id}")
    public ResponseEntity<byte[]> getFile(@PathVariable Long id) {

        AVquestions question = avRoundService.getQuestion(id);

        if (question.getFile() == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "File not found"
            );
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(question.getFileType()))
                .body(question.getFile());
    }
}
