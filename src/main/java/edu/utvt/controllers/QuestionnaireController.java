package edu.utvt.controllers;

import edu.utvt.data.services.QuestionnaireService;
import edu.utvt.dto.questionnaire.QuestionnaireRequest;
import edu.utvt.dto.questionnaire.QuestionnaireResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questionnaires")
@RequiredArgsConstructor
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionnaireResponse create(@Valid @RequestBody QuestionnaireRequest request) {
        return questionnaireService.create(request);
    }

    @GetMapping
    public List<QuestionnaireResponse> findAll() {
        return questionnaireService.findAll();
    }

    @GetMapping("/{id}")
    public QuestionnaireResponse findById(@PathVariable Long id) {
        return questionnaireService.findById(id);
    }

    @PutMapping("/{id}")
    public QuestionnaireResponse update(@PathVariable Long id, @Valid @RequestBody QuestionnaireRequest request) {
        return questionnaireService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        questionnaireService.delete(id);
    }
}