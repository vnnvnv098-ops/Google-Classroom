package com.spring.service;

import java.util.List;

import com.spring.dto.QuestionDTO;
import com.spring.entity.QuestionOptionEntity;

public interface QuestionService {

    // Create Question
    public String createQuestion(QuestionDTO dto);

    // Create Question With Options
    public String createQuestionWithOptions(
            QuestionDTO dto,
            List<QuestionOptionEntity> options);

    // Get Question By ID
    public QuestionDTO getByQuestionId(String questionId);

    // Get Questions By Classroom ID
    public List<QuestionDTO> getQuestionsByClassroomId(
            String classroomId);

    // Get Student Questions By Classroom ID
    public List<QuestionDTO> getStudentQuestionsByClassroomId(
            String classroomId);

    // Update Question
    public boolean updateQuestion(QuestionDTO dto);

    // Delete Question
    public boolean deleteQuestion(String questionId);

}