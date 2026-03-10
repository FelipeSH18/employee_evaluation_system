package edu.utvt.mappers;

import edu.utvt.data.entities.Question;
import edu.utvt.dto.question.QuestionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface QuestionMapper {

    @Mapping(source = "questionnaire.id", target = "questionnaireId")
    QuestionResponse toResponse(Question question);
}