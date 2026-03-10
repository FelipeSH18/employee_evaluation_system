package edu.utvt.dto.evaluation;

import java.time.LocalDateTime;
import java.util.List;

public record EvaluationResponse(
        Long id,
        Long studentId,
        String studentName,
        Long teacherId,
        String teacherName,
        Long questionnaireId,
        String questionnaireTitle,
        String generalComment,
        Double finalScore,
        LocalDateTime createdAt,
        List<AnswerDetail> answers
) {
    public record AnswerDetail(
            Long questionId,
            String questionStatement,
            Integer selectedScore
    ) {
    }
}