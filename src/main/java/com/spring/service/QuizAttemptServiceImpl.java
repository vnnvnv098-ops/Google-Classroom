
package com.spring.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuizAttemptDTO;
import com.spring.entity.QuizAttemptEntity;
import com.spring.entity.QuizEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.QuizAttemptMapper;
import com.spring.repository.QuizRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class QuizAttemptServiceImpl implements QuizAttemptService {

    private final QuizRepository quizRepository;
    private final UserRepository userRepository;
    private final QuizAttemptMapper quizAttemptMapper;
    private final QuizAnswerService quizAnswerService;

    // Start Quiz Attempt
    @Override
    public String startQuizAttempt(String quizId, String userId) {

        if (quizId == null || userId == null) {
            throw new IllegalArgumentException(
                    "Invalid quiz attempt data");
        }

        // Get Quiz
        QuizEntity quiz =
                quizRepository.getByQuizId(quizId);

        if (quiz == null) {
            throw new IllegalArgumentException("Quiz not found");
        }

        if (quiz.isArchived() || quiz.isDeleted()) {
            throw new IllegalArgumentException(
                    "This quiz is not available");
        }

        // Check Due Date
        if (quiz.getDueDate() != null
                && !LocalDateTime.now().isBefore(quiz.getDueDate())) {

            throw new IllegalArgumentException(
                    "Quiz submission deadline has passed");
        }

        // Check Existing Attempt (One Attempt Only)
        QuizAttemptEntity existingAttempt =
                quizRepository.getQuizAttemptByQuizIdAndUserId(
                        quizId, userId);

        if (existingAttempt != null) {
            throw new IllegalArgumentException(
                    "You have already attempted this quiz");
        }

        // Get User
        UserEntity user =
                userRepository.getByUserId(userId);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // Create Attempt
        QuizAttemptEntity entity = new QuizAttemptEntity();

        entity.setAttemptId(UUID.randomUUID().toString());
        entity.setAttemptNumber(1);
        entity.setStatus(
                QuizAttemptEntity.AttemptStatus.IN_PROGRESS);

        entity.setQuiz(quiz);
        entity.setUser(user);

        return quizRepository.saveQuizAttempt(entity);
    }

    // Get Quiz Attempt By ID
    @Override
    @Transactional(readOnly = true)
    public QuizAttemptDTO getQuizAttemptById(String attemptId) {

        if (attemptId == null) {
            return null;
        }

        QuizAttemptEntity entity =
                quizRepository.getQuizAttemptById(attemptId);

        if (entity == null) {
            return null;
        }

        return quizAttemptMapper.toDTO(entity);
    }

    // Get Quiz Attempt By Quiz ID And User ID
    @Override
    @Transactional(readOnly = true)
    public QuizAttemptDTO getQuizAttemptByQuizIdAndUserId(
            String quizId,
            String userId) {

        if (quizId == null || userId == null) {
            return null;
        }

        QuizAttemptEntity entity =
                quizRepository.getQuizAttemptByQuizIdAndUserId(
                        quizId, userId);

        if (entity == null) {
            return null;
        }

        return quizAttemptMapper.toDTO(entity);
    }

    // Get Quiz Attempts By Quiz ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizAttemptDTO> getQuizAttemptsByQuizId(
            String quizId) {

        if (quizId == null) {
            return new ArrayList<>();
        }

        List<QuizAttemptEntity> entities =
                quizRepository.getQuizAttemptsByQuizId(quizId);

        List<QuizAttemptDTO> dtos = new ArrayList<>();

        for (QuizAttemptEntity entity : entities) {
            dtos.add(quizAttemptMapper.toDTO(entity));
        }

        return dtos;
    }

    // Submit Quiz Attempt
    @Override
    public boolean submitQuizAttempt(String attemptId) {

        if (attemptId == null) {
            return false;
        }

        QuizAttemptEntity entity =
                quizRepository.getQuizAttemptById(attemptId);

        if (entity == null) {
            return false;
        }

        if (entity.getStatus()
                != QuizAttemptEntity.AttemptStatus.IN_PROGRESS) {
            return false;
        }

        // Check Due Date Again
        if (entity.getQuiz().getDueDate() != null
                && !LocalDateTime.now().isBefore(
                        entity.getQuiz().getDueDate())) {

            throw new IllegalArgumentException(
                    "Quiz submission deadline has passed");
        }

        // Update Attempt Status
        entity.setSubmittedAt(LocalDateTime.now());
        entity.setStatus(
                QuizAttemptEntity.AttemptStatus.SUBMITTED);

        quizRepository.updateQuizAttempt(entity);

        // Automatically finalize objective-only quizzes.
        // If Short Answer questions are pending,
        // the attempt remains SUBMITTED until teacher grading.
        quizAnswerService.finalizeAttempt(attemptId);

        return true;
    }
}
