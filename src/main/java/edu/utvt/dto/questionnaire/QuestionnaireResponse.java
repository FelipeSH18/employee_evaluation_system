package edu.utvt.dto.questionnaire;

public record QuestionnaireResponse(
        Long id,
        String title,
        String description,
        Boolean active
) {
}