package edu.utvt.dto.questionnaire;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuestionnaireRequest(
        @NotBlank @Size(max = 150) String title,
        @Size(max = 300) String description,
        @NotNull Boolean active
) {
}