package com.backend.Quiz.GeneralRound;

import com.backend.Quiz.GeneralRound.dto.GeneralRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/general")
@Tag(name = "General Round", description = "General quiz round APIs")
public class GeneralController {

    private final GeneralService generalService;

    public GeneralController(GeneralService generalService) {
        this.generalService = generalService;
    }

    @GetMapping
    @Operation(
            summary = "Get General Round",
            description = "Returns all question and their corresponding answers"
    )
    public GeneralRoundResponse getQuestions() {
        return generalService.getGeneralRound();

    }


}
