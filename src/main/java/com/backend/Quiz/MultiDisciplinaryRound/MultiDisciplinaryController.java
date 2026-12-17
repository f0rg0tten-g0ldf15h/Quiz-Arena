package com.backend.Quiz.MultiDisciplinaryRound;

import com.backend.Quiz.MultiDisciplinaryRound.dto.MultiDisciplinaryRoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/multidisciplinary")
@Tag(
        name = "MultiDisciplinary Round",
        description = "MultiDisciplinary quiz round APIs"
)
public class MultiDisciplinaryController {

    private final MultiDisciplinaryService multiDisciplinaryService;

    public MultiDisciplinaryController(MultiDisciplinaryService multiDisciplinaryService) {
        this.multiDisciplinaryService = multiDisciplinaryService;
    }

    @GetMapping("/SCIENCE_AND_IT")
    @Operation(
            summary = "Get Science and IT questions",
            description = "Returns all Science and IT questions with their answers"
    )
    public MultiDisciplinaryRoundResponse getScienceQuestion() {
        return multiDisciplinaryService.getMultiDisciplinaryScienceRound();
    }

    @GetMapping("/HISTORY_AND_GEOGRAPHY")
    @Operation(
            summary = "Get History and Geography questions",
            description = "Returns all History and Geography questions with their answers"
    )
    public MultiDisciplinaryRoundResponse getHistoryQuestion() {
        return multiDisciplinaryService.getMultiDisciplinaryHistoryRound();
    }

    @GetMapping("/SPORTS_AND_CULTURE")
    @Operation(
            summary = "Get Sports and Culture questions",
            description = "Returns all Sports and Culture questions with their answers"
    )
    public MultiDisciplinaryRoundResponse getSportsQuestion() {
        return multiDisciplinaryService.getMultiDisciplinarySportsRound();
    }

    @GetMapping("/INTERNATIONAL_AFFAIRS")
    @Operation(
            summary = "Get International Affairs questions",
            description = "Returns all International Affairs questions with their answers"
    )
    public MultiDisciplinaryRoundResponse getInternationalQuestion() {
        return multiDisciplinaryService.getMultiDisciplinaryInternationalRound();
    }

    @GetMapping("/CONTEMPORARY_ISSUES")
    @Operation(
            summary = "Get Contemporary issues questions",
            description = "Returns all Contemporary issues questions with their answers"
    )
    public MultiDisciplinaryRoundResponse getContemporaryQuestion() {
        return multiDisciplinaryService.getMultiDisciplinaryInternationalRound();
    }
}