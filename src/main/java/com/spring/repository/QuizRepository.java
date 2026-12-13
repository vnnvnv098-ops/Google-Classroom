
package com.spring.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.spring.entity.QuizEntity;
import com.spring.entity.QuizAttemptEntity;

public interface QuizRepository {

    // Quiz CRUD
    String saveQuiz(QuizEntity entity);

    QuizEntity getByQuizId(String quizId);

    List<QuizEntity> getQuizzesByClassroomId(String classroomId);

    void updateQuiz(QuizEntity entity);

    void deleteQuiz(QuizEntity entity);

    // Student Quiz List
    List<QuizEntity> getStudentQuizzesByClassroomId(
            String classroomId);

    // Available Quiz
    List<QuizEntity> getAvailableQuizzesByClassroomId(
            String classroomId,
            LocalDateTime currentDateTime);

    // Quiz Attempt
    String saveQuizAttempt(QuizAttemptEntity entity);

    QuizAttemptEntity getQuizAttemptByQuizIdAndUserId(
            String quizId,
            String userId);

    List<QuizAttemptEntity> getQuizAttemptsByQuizId(
            String quizId);

    QuizAttemptEntity getQuizAttemptById(String attemptId);

    void updateQuizAttempt(QuizAttemptEntity entity);
}
