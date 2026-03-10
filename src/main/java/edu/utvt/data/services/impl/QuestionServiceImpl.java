package edu.utvt.data.services.impl;

import edu.utvt.data.entities.Question;
import edu.utvt.data.entities.Questionnaire;
import edu.utvt.data.repositories.QuestionRepository;
import edu.utvt.data.repositories.QuestionnaireRepository;
import edu.utvt.data.services.QuestionService;
import edu.utvt.dto.question.QuestionRequest;
import edu.utvt.dto.question.QuestionResponse;
import edu.utvt.exceptions.ResourceNotFoundException;
import edu.utvt.mappers.QuestionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionnaireRepository questionnaireRepository;
    private final QuestionMapper questionMapper;

    @Override
    public QuestionResponse create(QuestionRequest request) {
        Questionnaire questionnaire = questionnaireRepository.findById(request.questionnaireId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Questionnaire not found with id: " + request.questionnaireId()
                ));

        Question question = Question.builder()
                .statement(request.statement())
                .orderNumber(request.orderNumber())
                .maxScore(request.maxScore())
                .questionnaire(questionnaire)
                .build();

        question = questionRepository.save(question);
        return questionMapper.toResponse(question);
    }

    @Override
    public List<QuestionResponse> findAll() {
        return questionRepository.findAll()
                .stream()
                .map(questionMapper::toResponse)
                .toList();
    }

    @Override
    public QuestionResponse findById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));

        return questionMapper.toResponse(question);
    }

    @Override
    public QuestionResponse update(Long id, QuestionRequest request) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));

        Questionnaire questionnaire = questionnaireRepository.findById(request.questionnaireId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Questionnaire not found with id: " + request.questionnaireId()
                ));

        question.setStatement(request.statement());
        question.setOrderNumber(request.orderNumber());
        question.setMaxScore(request.maxScore());
        question.setQuestionnaire(questionnaire);

        question = questionRepository.save(question);
        return questionMapper.toResponse(question);
    }

    @Override
    public void delete(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));

        questionRepository.delete(question);
    }

    @Override
    public List<QuestionResponse> findByQuestionnaireId(Long questionnaireId) {
        return questionRepository.findByQuestionnaireIdOrderByOrderNumberAsc(questionnaireId)
                .stream()
                .map(questionMapper::toResponse)
                .toList();
    }
}