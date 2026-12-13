
package com.spring.service;

import java.util.List;

import com.spring.dto.QuizOptionDTO;
import com.spring.dto.StudentQuizOptionDTO;

public interface QuizOptionService {

    // Create Quiz Option
    public String createQuizOption(QuizOptionDTO dto);

    // Get Quiz Option By ID
    public QuizOptionDTO getByQuizOptionId(
            String quizOptionId);

    // Get Options By Question ID
    public List<QuizOptionDTO> getOptionsByQuestionId(
            String quizQuestionId);

    // Update Quiz Option
    public boolean updateQuizOption(QuizOptionDTO dto);

    // Delete Quiz Option
    public boolean deleteQuizOption(
            String quizOptionId);
    
 // Get Student Options By Question ID
    public List<StudentQuizOptionDTO> getStudentOptionsByQuestionId(
            String quizQuestionId);
}
