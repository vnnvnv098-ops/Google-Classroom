
package com.spring.service;

import java.util.List;

import com.spring.dto.QuizAttemptDTO;

public interface QuizAttemptService {

    // Start Quiz Attempt
    public String startQuizAttempt(String quizId, String userId);

    // Get Quiz Attempt By ID
    public QuizAttemptDTO getQuizAttemptById(String attemptId);

    // Get Quiz Attempt By Quiz ID And User ID
    public QuizAttemptDTO getQuizAttemptByQuizIdAndUserId(
            String quizId,
            String userId);

    // Get Quiz Attempts By Quiz ID
    public List<QuizAttemptDTO> getQuizAttemptsByQuizId(
            String quizId);

    // Submit Quiz Attempt
    public boolean submitQuizAttempt(String attemptId);
}
