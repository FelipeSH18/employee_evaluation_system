package edu.utvt.data.services;

import edu.utvt.dto.questionnaire.QuestionnaireRequest;
import edu.utvt.dto.questionnaire.QuestionnaireResponse;

import java.util.List;

public interface QuestionnaireService {
    QuestionnaireResponse create(QuestionnaireRequest request);
    List<QuestionnaireResponse> findAll();
    QuestionnaireResponse findById(Long id);
    QuestionnaireResponse update(Long id, QuestionnaireRequest request);
    void delete(Long id);
}