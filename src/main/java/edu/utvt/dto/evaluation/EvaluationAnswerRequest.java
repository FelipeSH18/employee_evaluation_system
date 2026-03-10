package edu.utvt.dto.evaluation;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record EvaluationAnswerRequest(
        @NotNull Long questionId,
        @NotNull @Min(1) @Max(5) Integer selectedScore
) {
}