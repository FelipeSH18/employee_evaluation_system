package edu.utvt.data.repositories;

import edu.utvt.data.entities.EvaluationAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationAnswerRepository extends JpaRepository<EvaluationAnswer, Long> {
}