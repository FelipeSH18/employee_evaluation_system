package edu.utvt.controllers;

import edu.utvt.data.services.QuestionService;
import edu.utvt.dto.question.QuestionRequest;
import edu.utvt.dto.question.QuestionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping("/api/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionResponse create(@Valid @RequestBody QuestionRequest request) {
        return questionService.create(request);
    }

    @GetMapping("/api/questions")
    public List<QuestionResponse> findAll() {
        return questionService.findAll();
    }

    @GetMapping("/api/questions/{id}")
    public QuestionResponse findById(@PathVariable Long id) {
        return questionService.findById(id);
    }

    @PutMapping("/api/questions/{id}")
    public QuestionResponse update(@PathVariable Long id, @Valid @RequestBody QuestionRequest request) {
        return questionService.update(id, request);
    }

    @DeleteMapping("/api/questions/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        questionService.delete(id);
    }

    @GetMapping("/api/questionnaires/{questionnaireId}/questions")
    public List<QuestionResponse> findByQuestionnaireId(@PathVariable Long questionnaireId) {
        return questionService.findByQuestionnaireId(questionnaireId);
    }
}