package edu.utvt.data.services.impl;

import edu.utvt.data.entities.Questionnaire;
import edu.utvt.data.repositories.QuestionnaireRepository;
import edu.utvt.data.services.QuestionnaireService;
import edu.utvt.dto.questionnaire.QuestionnaireRequest;
import edu.utvt.dto.questionnaire.QuestionnaireResponse;
import edu.utvt.exceptions.ResourceNotFoundException;
import edu.utvt.mappers.QuestionnaireMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionnaireServiceImpl implements QuestionnaireService {

    private final QuestionnaireRepository questionnaireRepository;
    private final QuestionnaireMapper questionnaireMapper;

    @Override
    public QuestionnaireResponse create(QuestionnaireRequest request) {
        Questionnaire questionnaire = questionnaireMapper.toEntity(request);
        return questionnaireMapper.toResponse(questionnaireRepository.save(questionnaire));
    }

    @Override
    public List<QuestionnaireResponse> findAll() {
        return questionnaireRepository.findAll()
                .stream()
                .map(questionnaireMapper::toResponse)
                .toList();
    }

    @Override
    public QuestionnaireResponse findById(Long id) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found with id: " + id));
        return questionnaireMapper.toResponse(questionnaire);
    }

    @Override
    public QuestionnaireResponse update(Long id, QuestionnaireRequest request) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found with id: " + id));

        questionnaireMapper.updateEntity(request, questionnaire);
        return questionnaireMapper.toResponse(questionnaireRepository.save(questionnaire));
    }

    @Override
    public void delete(Long id) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found with id: " + id));
        questionnaireRepository.delete(questionnaire);
    }
}