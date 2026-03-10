package edu.utvt.dto.question;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuestionRequest(
        @NotBlank @Size(max = 250) String statement,
        @NotNull @Min(1) Integer orderNumber,
        @NotNull @Min(1) @Max(5) Integer maxScore,
        @NotNull Long questionnaireId
) {
}