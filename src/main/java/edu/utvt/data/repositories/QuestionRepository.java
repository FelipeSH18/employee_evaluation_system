package edu.utvt.data.repositories;

import edu.utvt.data.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByQuestionnaireIdOrderByOrderNumberAsc(Long questionnaireId);
}