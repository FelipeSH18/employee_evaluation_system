package edu.utvt.dto.evaluation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record EvaluationRequest(
        @NotNull Long studentId,
        @NotNull Long teacherId,
        @NotNull Long questionnaireId,
        @NotBlank @Size(max = 500) String generalComment,
        @NotEmpty @Size(min = 3) List<@Valid EvaluationAnswerRequest> answers
) {
}