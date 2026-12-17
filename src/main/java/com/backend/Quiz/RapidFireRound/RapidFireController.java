package com.backend.Quiz.RapidFireRound;


import com.backend.Quiz.RapidFireRound.dto.RapidFireRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/rapidfire")
@Tag(name = "Rapid Fire Round", description = "Rapid fire quiz round APIs")
public class RapidFireController {

    private final RapidFireService rapidFireService;


    public RapidFireController(RapidFireService rapidFireService) {
        this.rapidFireService = rapidFireService;
    }

    @GetMapping
    @Operation(
            summary = "Get Rapid Fire Round",
            description = "Returns all questions and their corresponding answers"
    )
    public RapidFireRoundResponse getQuestions(){
        return rapidFireService.getRapidFireRound();
    }

    @PostMapping(
            value = "/import",
    consumes = "multipart/form-data"
            )
    public ResponseEntity<String> importQuestions(
            @RequestParam("file") MultipartFile file) {

        try {
            int count = rapidFireService.importQuestions(file);

            return ResponseEntity.ok(
                    count + " questions imported successfully"
            );

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Import failed: " + e.getMessage());
        }
    }
}
