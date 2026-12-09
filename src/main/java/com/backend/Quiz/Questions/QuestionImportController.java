
package com.backend.Quiz.Questions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/questions")
public class QuestionImportController {

    private final QuestionImportService questionImportService;

    public QuestionImportController(
            QuestionImportService questionImportService) {
        this.questionImportService = questionImportService;
    }

    @PostMapping(
            value = "/import",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<Map<String, Object>> importQuestions(
            @RequestParam("file") MultipartFile file) throws Exception {

        int importedCount =
                questionImportService.importQuestions(file);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Questions imported successfully",
                        "importedCount", importedCount
                )
        );
    }
}
