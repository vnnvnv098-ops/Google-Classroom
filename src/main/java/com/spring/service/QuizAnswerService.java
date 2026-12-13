
package com.spring.service;

import java.math.BigDecimal;
import java.util.List;

import com.spring.dto.QuizAnswerDTO;
import com.spring.dto.StudentQuizAnswerDTO;

public interface QuizAnswerService {

    // Save Student Answer (Auto-save)
    public String saveQuizAnswer(
            String attemptId,
            String quizQuestionId,
            String quizOptionId,
            String answerText);

    // Get Quiz Answer By ID
    public QuizAnswerDTO getByQuizAnswerId(
            String quizAnswerId);

    // Get Answers By Attempt ID
    public List<QuizAnswerDTO> getAnswersByAttemptId(
            String attemptId);

    // Grade Short Answer
    public boolean gradeShortAnswer(
            String quizAnswerId,
            BigDecimal marks,
            Boolean isCorrect,
            String feedback);

    // Finalize Attempt And Release Result If Grading Is Complete
    public boolean finalizeAttempt(String attemptId);
    
 // Get Student Answers By Attempt ID
    public List<StudentQuizAnswerDTO> getStudentAnswersByAttemptId(
            String attemptId);
}
