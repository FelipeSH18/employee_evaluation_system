package edu.utvt.mappers;

import edu.utvt.data.entities.Questionnaire;
import edu.utvt.dto.questionnaire.QuestionnaireRequest;
import edu.utvt.dto.questionnaire.QuestionnaireResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface QuestionnaireMapper {

    Questionnaire toEntity(QuestionnaireRequest request);

    QuestionnaireResponse toResponse(Questionnaire questionnaire);

    void updateEntity(QuestionnaireRequest request, @MappingTarget Questionnaire questionnaire);
}