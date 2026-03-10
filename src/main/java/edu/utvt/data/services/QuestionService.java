package edu.utvt.data.services;

import edu.utvt.dto.question.QuestionRequest;
import edu.utvt.dto.question.QuestionResponse;

import java.util.List;

public interface QuestionService {
    QuestionResponse create(QuestionRequest request);
    List<QuestionResponse> findAll();
    QuestionResponse findById(Long id);
    QuestionResponse update(Long id, QuestionRequest request);
    void delete(Long id);
    List<QuestionResponse> findByQuestionnaireId(Long questionnaireId);
}