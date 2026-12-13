
package com.spring.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.QuizQuestionDTO;
import com.spring.entity.QuizEntity;
import com.spring.entity.QuizQuestionEntity;
import com.spring.mapper.QuizQuestionMapper;
import com.spring.repository.QuizQuestionRepository;
import com.spring.repository.QuizRepository;

import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
@RequiredArgsConstructor
@Service
@Transactional
public class QuizQuestionServiceImpl implements QuizQuestionService {

    private final QuizQuestionRepository quizQuestionRepository;
    private final QuizRepository quizRepository;
    private final QuizQuestionMapper quizQuestionMapper;

    // Create Quiz Question
    @Override
    public String createQuizQuestion(QuizQuestionDTO dto) {

        if (dto == null
                || dto.getQuestionText() == null
                || dto.getQuestionText().trim().isEmpty()
                || dto.getQuestionType() == null
                || dto.getQuestionType().trim().isEmpty()
                || dto.getPoints() == null
                || dto.getQuizId() == null) {

            throw new IllegalArgumentException(
                    "Invalid quiz question data");
        }

        // Validate Question Type
        try {
            QuizQuestionEntity.QuestionType.valueOf(
                    dto.getQuestionType().trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid question type");
        }

        // Get Quiz
        QuizEntity quiz =
                quizRepository.getByQuizId(dto.getQuizId());

        if (quiz == null) {
            throw new IllegalArgumentException("Quiz not found");
        }

        // Convert DTO to Entity
        QuizQuestionEntity entity =
                quizQuestionMapper.toEntity(dto);

        entity.setQuizQuestionId(UUID.randomUUID().toString());
        entity.setQuestionText(dto.getQuestionText().trim());
        entity.setQuiz(quiz);

        return quizQuestionRepository.saveQuizQuestion(entity);
    }

    // Get Quiz Question By ID
    @Override
    @Transactional(readOnly = true)
    public QuizQuestionDTO getByQuizQuestionId(
            String quizQuestionId) {

        QuizQuestionEntity entity =
                quizQuestionRepository.getByQuizQuestionId(
                        quizQuestionId);

        if (entity == null) {
            return null;
        }

        return quizQuestionMapper.toDTO(entity);
    }

    // Get Questions By Quiz ID
    @Override
    @Transactional(readOnly = true)
    public List<QuizQuestionDTO> getQuestionsByQuizId(
            String quizId) {

        List<QuizQuestionEntity> entities =
                quizQuestionRepository.getQuestionsByQuizId(
                        quizId);

        List<QuizQuestionDTO> dtos = new ArrayList<>();

        for (QuizQuestionEntity entity : entities) {
            dtos.add(quizQuestionMapper.toDTO(entity));
        }

        return dtos;
    }

    // Update Quiz Question
    @Override
    public boolean updateQuizQuestion(QuizQuestionDTO dto) {

        if (dto == null
                || dto.getQuizQuestionId() == null
                || dto.getQuestionText() == null
                || dto.getQuestionText().trim().isEmpty()
                || dto.getQuestionType() == null
                || dto.getQuestionType().trim().isEmpty()
                || dto.getPoints() == null
            	|| dto.getPoints().compareTo(BigDecimal.ZERO) <= 0
) 
        {

            return false;
        }

        // Validate Question Type
        QuizQuestionEntity.QuestionType questionType;

        try {
            questionType =
                    QuizQuestionEntity.QuestionType.valueOf(
                            dto.getQuestionType().trim());
        } catch (IllegalArgumentException e) {
            return false;
        }

        // Get Existing Question
        QuizQuestionEntity entity =
                quizQuestionRepository.getByQuizQuestionId(
                        dto.getQuizQuestionId());

        if (entity == null) {
            return false;
        }

        entity.setQuestionText(dto.getQuestionText().trim());
        entity.setQuestionType(questionType);
        entity.setPoints(dto.getPoints());
        entity.setDisplayOrder(dto.getDisplayOrder());

        quizQuestionRepository.updateQuizQuestion(entity);

        return true;
    }

    // Delete Quiz Question
    @Override
    public boolean deleteQuizQuestion(String quizQuestionId) {

        QuizQuestionEntity entity =
                quizQuestionRepository.getByQuizQuestionId(
                        quizQuestionId);

        if (entity == null) {
            return false;
        }

        quizQuestionRepository.deleteQuizQuestion(entity);

        return true;
    }
}
