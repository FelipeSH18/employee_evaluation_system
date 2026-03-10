package edu.utvt.dto.question;

public record QuestionResponse(
        Long id,
        String statement,
        Integer orderNumber,
        Integer maxScore,
        Long questionnaireId
) {
}