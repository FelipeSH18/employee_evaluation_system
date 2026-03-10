package edu.utvt.data.services.impl;

import edu.utvt.data.entities.*;
import edu.utvt.data.repositories.*;
import edu.utvt.data.services.EvaluationService;
import edu.utvt.dto.evaluation.EvaluationRequest;
import edu.utvt.dto.evaluation.EvaluationResponse;
import edu.utvt.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final QuestionnaireRepository questionnaireRepository;
    private final QuestionRepository questionRepository;

    @Override
    @Transactional
    public EvaluationResponse create(EvaluationRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.studentId()));

        Teacher teacher = teacherRepository.findById(request.teacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found with id: " + request.teacherId()));

        Questionnaire questionnaire = questionnaireRepository.findById(request.questionnaireId())
                .orElseThrow(() -> new ResourceNotFoundException("Questionnaire not found with id: " + request.questionnaireId()));

        List<Question> questionnaireQuestions = questionRepository.findByQuestionnaireIdOrderByOrderNumberAsc(questionnaire.getId());

        if (questionnaireQuestions.size() < 3) {
            throw new IllegalArgumentException("The questionnaire must contain at least 3 questions.");
        }

        if (request.answers().size() < 3) {
            throw new IllegalArgumentException("The evaluation must contain at least 3 answers.");
        }

        Evaluation evaluation = Evaluation.builder()
                .student(student)
                .teacher(teacher)
                .questionnaire(questionnaire)
                .generalComment(request.generalComment())
                .finalScore(0.0)
                .build();

        List<EvaluationAnswer> answers = new ArrayList<>();
        int totalScore = 0;

        for (var answerRequest : request.answers()) {
            Question question = questionRepository.findById(answerRequest.questionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + answerRequest.questionId()));

            if (!question.getQuestionnaire().getId().equals(questionnaire.getId())) {
                throw new IllegalArgumentException(
                        "Question with id " + question.getId() + " does not belong to questionnaire " + questionnaire.getId()
                );
            }

            if (answerRequest.selectedScore() > question.getMaxScore()) {
                throw new IllegalArgumentException(
                        "Selected score for question " + question.getId() + " cannot exceed max score " + question.getMaxScore()
                );
            }

            totalScore += answerRequest.selectedScore();

            EvaluationAnswer answer = EvaluationAnswer.builder()
                    .evaluation(evaluation)
                    .question(question)
                    .selectedScore(answerRequest.selectedScore())
                    .build();

            answers.add(answer);
        }

        double finalScore = (double) totalScore / answers.size();
        evaluation.setFinalScore(finalScore);
        evaluation.setAnswers(answers);

        Evaluation savedEvaluation = evaluationRepository.save(evaluation);
        return mapToResponse(savedEvaluation);
    }

    @Override
    public List<EvaluationResponse> findAll() {
        return evaluationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public EvaluationResponse findById(Long id) {
        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluation not found with id: " + id));
        return mapToResponse(evaluation);
    }

    private EvaluationResponse mapToResponse(Evaluation evaluation) {
        List<EvaluationResponse.AnswerDetail> answerDetails = evaluation.getAnswers()
                .stream()
                .map(answer -> new EvaluationResponse.AnswerDetail(
                        answer.getQuestion().getId(),
                        answer.getQuestion().getStatement(),
                        answer.getSelectedScore()
                ))
                .toList();

        return new EvaluationResponse(
                evaluation.getId(),
                evaluation.getStudent().getId(),
                evaluation.getStudent().getFullName(),
                evaluation.getTeacher().getId(),
                evaluation.getTeacher().getFullName(),
                evaluation.getQuestionnaire().getId(),
                evaluation.getQuestionnaire().getTitle(),
                evaluation.getGeneralComment(),
                evaluation.getFinalScore(),
                evaluation.getCreatedAt(),
                answerDetails
        );
    }
}