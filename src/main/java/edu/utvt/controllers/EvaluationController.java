package edu.utvt.controllers;

import edu.utvt.data.services.EvaluationService;
import edu.utvt.dto.evaluation.EvaluationRequest;
import edu.utvt.dto.evaluation.EvaluationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EvaluationResponse create(@Valid @RequestBody EvaluationRequest request) {
        return evaluationService.create(request);
    }

    @GetMapping
    public List<EvaluationResponse> findAll() {
        return evaluationService.findAll();
    }

    @GetMapping("/{id}")
    public EvaluationResponse findById(@PathVariable Long id) {
        return evaluationService.findById(id);
    }
}