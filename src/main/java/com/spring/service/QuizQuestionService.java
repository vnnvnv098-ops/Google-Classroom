
package com.spring.service;

import java.util.List;

import com.spring.dto.QuizQuestionDTO;

public interface QuizQuestionService {

    // Create Quiz Question
    public String createQuizQuestion(QuizQuestionDTO dto);

    // Get Quiz Question By ID
    public QuizQuestionDTO getByQuizQuestionId(
            String quizQuestionId);

    // Get Questions By Quiz ID
    public List<QuizQuestionDTO> getQuestionsByQuizId(
            String quizId);

    // Update Quiz Question
    public boolean updateQuizQuestion(QuizQuestionDTO dto);

    // Delete Quiz Question
    public boolean deleteQuizQuestion(
            String quizQuestionId);
}
