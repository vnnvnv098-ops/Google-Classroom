
package com.spring.service;

import java.math.BigDecimal;
import java.util.List;

import com.spring.dto.QuizDTO;

public interface QuizService {

    // Create Quiz
    public String createQuiz(QuizDTO dto);

    // Get Quiz By ID
    public QuizDTO getByQuizId(String quizId);

    // Get Quizzes By Classroom ID
    public List<QuizDTO> getQuizzesByClassroomId(
            String classroomId);

    // Update Quiz
    public boolean updateQuiz(QuizDTO dto);
    
    // Update Quiz Total Points
    public boolean updateTotalPoints(
            String quizId, BigDecimal totalPoints);

    // Delete Quiz
    public boolean deleteQuiz(String quizId);

    // Get Student Quizzes By Classroom ID
    public List<QuizDTO> getStudentQuizzesByClassroomId(
            String classroomId);

    // Get Available Quizzes By Classroom ID
    public List<QuizDTO> getAvailableQuizzesByClassroomId(
            String classroomId);
}
