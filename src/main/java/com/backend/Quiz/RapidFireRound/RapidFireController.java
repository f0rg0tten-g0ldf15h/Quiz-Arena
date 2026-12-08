package com.backend.Quiz.RapidFireRound;


import com.backend.Quiz.RapidFireRound.dto.RapidFireRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
