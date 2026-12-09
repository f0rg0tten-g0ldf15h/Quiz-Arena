package com.backend.Quiz.DiciderRound;

import com.backend.Quiz.DiciderRound.dto.DiciderRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dicider")
@Tag(name = "Dicider Round", description = "Dicider quiz round APIs")
public class DiciderController {
    private final DiciderService diciderService;

    public DiciderController(DiciderService diciderService) {
        this.diciderService = diciderService;
    }

    @GetMapping
    @Operation(
            summary = "Get Dicider Round",
            description = "Returns all question and their corresponding answers"
    )
    public DiciderRoundResponse getQuestions() {
        return diciderService.getDiciderRound();

    }
}
