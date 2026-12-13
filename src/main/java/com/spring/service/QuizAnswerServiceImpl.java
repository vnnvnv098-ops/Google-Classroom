
package com.spring.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuizAnswerDTO;
import com.spring.dto.StudentQuizAnswerDTO;
import com.spring.entity.QuizAnswerEntity;
import com.spring.entity.QuizAttemptEntity;
import com.spring.entity.QuizOptionEntity;
import com.spring.entity.QuizQuestionEntity;
import com.spring.mapper.QuizAnswerMapper;
import com.spring.repository.QuizAnswerRepository;
import com.spring.repository.QuizOptionRepository;
import com.spring.repository.QuizQuestionRepository;
import com.spring.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuizAnswerServiceImpl implements QuizAnswerService {

    private final QuizAnswerRepository quizAnswerRepository;
    private final QuizRepository quizRepository;
    private final QuizQuestionRepository quizQuestionRepository;
    private final QuizOptionRepository quizOptionRepository;
    private final QuizAnswerMapper quizAnswerMapper;

    // Save Student Answer (Auto-save)
    @Override
    public String saveQuizAnswer(
            String attemptId,
            String quizQuestionId,
            String quizOptionId,
            String answerText) {

        if (attemptId == null || quizQuestionId == null) {
            throw new IllegalArgumentException(
                    "Invalid quiz answer data");
        }

        // Get Attempt
        QuizAttemptEntity attempt =
                quizRepository.getQuizAttemptById(attemptId);

        if (attempt == null) {
            throw new IllegalArgumentException(
                    "Quiz attempt not found");
        }

        // Attempt Must Be In Progress
        if (attempt.getStatus()
                != QuizAttemptEntity.AttemptStatus.IN_PROGRESS) {

            throw new IllegalArgumentException(
                    "This quiz attempt is not available");
        }

        // Check Due Date
        if (attempt.getQuiz().getDueDate() != null
                && !LocalDateTime.now().isBefore(
                        attempt.getQuiz().getDueDate())) {

            throw new IllegalArgumentException(
                    "Quiz submission deadline has passed");
        }

        // Get Question
        QuizQuestionEntity question =
                quizQuestionRepository.getByQuizQuestionId(
                        quizQuestionId);

        if (question == null) {
            throw new IllegalArgumentException(
                    "Quiz question not found");
        }

        // Check Question Belongs To This Quiz
        if (!attempt.getQuiz().getQuizId()
                .equals(question.getQuiz().getQuizId())) {

            throw new IllegalArgumentException(
                    "Question does not belong to this quiz");
        }

        // Get Existing Answer
        QuizAnswerEntity entity =
                quizAnswerRepository
                        .getAnswerByAttemptIdAndQuestionId(
                                attemptId,
                                quizQuestionId);

        boolean isNewAnswer = (entity == null);

        if (isNewAnswer) {

            entity = new QuizAnswerEntity();

            entity.setQuizAnswerId(
                    UUID.randomUUID().toString());

            entity.setQuizAttempt(attempt);
            entity.setQuizQuestion(question);
            entity.setCreatedAt(LocalDateTime.now());
        }

        // Multiple Choice / True False
        if (question.getQuestionType()
                != QuizQuestionEntity.QuestionType.SHORT_ANSWER) {

            if (quizOptionId == null
                    || quizOptionId.trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Please select an answer option");
            }

            // Get Selected Option
            QuizOptionEntity option =
                    quizOptionRepository.getByQuizOptionId(
                            quizOptionId);

            if (option == null) {
                throw new IllegalArgumentException(
                        "Quiz option not found");
            }

            // Check Option Belongs To This Question
            if (!question.getQuizQuestionId()
                    .equals(option.getQuizQuestion()
                            .getQuizQuestionId())) {

                throw new IllegalArgumentException(
                        "Option does not belong to this question");
            }

            entity.setQuizOption(option);
            entity.setAnswerText(null);

            // Auto Grading
            boolean correct = option.isCorrect();

            entity.setIsCorrect(correct);

            entity.setMarks(
                    correct
                            ? question.getPoints()
                            : BigDecimal.ZERO);

            entity.setFeedback(null);

        } else {

            // Short Answer
            entity.setQuizOption(null);

            if (answerText == null
                    || answerText.trim().isEmpty()) {

                // Empty Answer = Zero Marks
                entity.setAnswerText(null);
                entity.setMarks(BigDecimal.ZERO);
                entity.setIsCorrect(false);
                entity.setFeedback(null);

            } else {

                // Teacher Will Grade Later
                entity.setAnswerText(answerText.trim());
                entity.setMarks(null);
                entity.setIsCorrect(null);
                entity.setFeedback(null);
            }
        }

        // Save New Answer
        if (isNewAnswer) {
            return quizAnswerRepository.saveQuizAnswer(entity);
        }

        // Update Existing Answer
        quizAnswerRepository.updateQuizAnswer(entity);

        return entity.getQuizAnswerId();
    }

    // Get Quiz Answer By ID
    @Override
    @Transactional(readOnly = true)
    public QuizAnswerDTO getByQuizAnswerId(
            String quizAnswerId) {

        if (quizAnswerId == null) {
            return null;
        }

        QuizAnswerEntity entity =
                quizAnswerRepository.getByQuizAnswerId(
                        quizAnswerId);

        if (entity == null) {
            return null;
        }

        return quizAnswerMapper.toDTO(entity);
    }

    // Get Answers By Attempt ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizAnswerDTO> getAnswersByAttemptId(
            String attemptId) {

        if (attemptId == null) {
            return new ArrayList<>();
        }

        List<QuizAnswerEntity> entities =
                quizAnswerRepository.getAnswersByAttemptId(
                        attemptId);

        List<QuizAnswerDTO> dtos = new ArrayList<>();

        for (QuizAnswerEntity entity : entities) {
            dtos.add(quizAnswerMapper.toDTO(entity));
        }

        return dtos;
    }

    // Grade Short Answer
    @Override
    public boolean gradeShortAnswer(
            String quizAnswerId,
            BigDecimal marks,
            Boolean isCorrect,
            String feedback) {

        if (quizAnswerId == null
                || marks == null
                || isCorrect == null
                || marks.compareTo(BigDecimal.ZERO) < 0) {

            return false;
        }

        // Get Answer
        QuizAnswerEntity answer =
                quizAnswerRepository.getByQuizAnswerId(
                        quizAnswerId);

        if (answer == null) {
            return false;
        }

        QuizQuestionEntity question =
                answer.getQuizQuestion();

        QuizAttemptEntity attempt =
                answer.getQuizAttempt();

        // Only Short Answer Can Be Manually Graded
        if (question.getQuestionType()
                != QuizQuestionEntity.QuestionType.SHORT_ANSWER) {

            return false;
        }

        // Attempt Must Be Submitted
        if (attempt.getStatus()
                != QuizAttemptEntity.AttemptStatus.SUBMITTED) {

            return false;
        }

        // Cannot Grade Empty Answer
        if (answer.getAnswerText() == null
                || answer.getAnswerText().trim().isEmpty()) {

            return false;
        }

        // Marks Cannot Exceed Question Points
        if (question.getPoints() == null
                || marks.compareTo(question.getPoints()) > 0) {

            return false;
        }

        // Update Answer Marks
        answer.setMarks(marks);
        answer.setIsCorrect(isCorrect);
        answer.setFeedback(feedback);

        quizAnswerRepository.updateQuizAnswer(answer);

        // Check Whether Result Can Be Released
        return finalizeAttempt(attempt.getAttemptId());
    }

    // Finalize Attempt And Release Result
    @Override
    public boolean finalizeAttempt(String attemptId) {

        if (attemptId == null) {
            return false;
        }

        // Get Attempt
        QuizAttemptEntity attempt =
                quizRepository.getQuizAttemptById(attemptId);

        if (attempt == null) {
            return false;
        }

        // Already Graded
        if (attempt.getStatus()
                == QuizAttemptEntity.AttemptStatus.GRADED) {

            return true;
        }

        // Attempt Must Be Submitted
        if (attempt.getStatus()
                != QuizAttemptEntity.AttemptStatus.SUBMITTED) {

            return false;
        }

        // Get All Questions
        List<QuizQuestionEntity> questions =
                quizQuestionRepository.getQuestionsByQuizId(
                        attempt.getQuiz().getQuizId());

        // Get All Saved Answers
        List<QuizAnswerEntity> answers =
                quizAnswerRepository.getAnswersByAttemptId(
                        attemptId);

        // Map Answers By Question ID
        Map<String, QuizAnswerEntity> answerMap =
                new HashMap<>();

        for (QuizAnswerEntity answer : answers) {

            answerMap.put(
                    answer.getQuizQuestion().getQuizQuestionId(),
                    answer);
        }

        BigDecimal totalMarks = BigDecimal.ZERO;

        boolean allGraded = true;

        // Calculate Total Marks
        for (QuizQuestionEntity question : questions) {

            QuizAnswerEntity answer =
                    answerMap.get(question.getQuizQuestionId());

            // Unanswered Question = Zero Marks
            if (answer == null) {
                continue;
            }

            // Check Short Answer
            if (question.getQuestionType()
                    == QuizQuestionEntity.QuestionType.SHORT_ANSWER) {

                // Non-empty Short Answer Must Be Graded
                if (answer.getAnswerText() != null
                        && !answer.getAnswerText().trim().isEmpty()
                        && answer.getMarks() == null) {

                    allGraded = false;
                    continue;
                }
            }

            // Add Available Marks
            if (answer.getMarks() != null) {
                totalMarks = totalMarks.add(
                        answer.getMarks());
            }
        }

        // Wait Until All Short Answers Are Graded
        if (!allGraded) {
            return true;
        }

        // Release Result
        attempt.setTotalMarks(totalMarks);

        attempt.setStatus(
                QuizAttemptEntity.AttemptStatus.GRADED);

        attempt.setGradedAt(LocalDateTime.now());

        quizRepository.updateQuizAttempt(attempt);

        return true;
    }
 // Get Student Answers By Attempt ID
    @Override
    @Transactional(readOnly = true)
    public List<StudentQuizAnswerDTO> getStudentAnswersByAttemptId(
            String attemptId) {

        if (attemptId == null) {
            return new ArrayList<>();
        }

        List<QuizAnswerEntity> entities =
                quizAnswerRepository.getAnswersByAttemptId(
                        attemptId);

        List<StudentQuizAnswerDTO> dtos = new ArrayList<>();

        for (QuizAnswerEntity entity : entities) {
            dtos.add(quizAnswerMapper.toStudentDTO(entity));
        }

        return dtos;
    }
}
