package com.backend.Quiz.BuzzerRound;

import com.backend.Quiz.BuzzerRound.dto.BuzzerRoundResponse;
import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/buzzer")
@Tag(name = "Buzzer Round", description = "Buzzer quiz round APIs")
public class BuzzerController {
    
    private final BuzzerService buzzerService;


    public BuzzerController(BuzzerService buzzerService) {
        this.buzzerService = buzzerService;
    }
    
    @GetMapping
    @Operation(
            summary = "Get Buzzer Round",
            description = "Returns all questions and their corresponding answers"
    )
    public BuzzerRoundResponse getQuestions(){
        return buzzerService.getBuzzerRound();
    }
}
