package edu.utvt.data.services;

import edu.utvt.dto.evaluation.EvaluationRequest;
import edu.utvt.dto.evaluation.EvaluationResponse;

import java.util.List;

public interface EvaluationService {
    EvaluationResponse create(EvaluationRequest request);
    List<EvaluationResponse> findAll();
    EvaluationResponse findById(Long id);
}