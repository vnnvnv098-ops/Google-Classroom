
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuizAnswerDTO;
import com.spring.dto.StudentQuizAnswerDTO;
import com.spring.entity.QuizAnswerEntity;
import com.spring.entity.QuizQuestionEntity;
import com.spring.entity.QuizOptionEntity;

@Component
public class QuizAnswerMapper {

    // Entity -> Teacher DTO
    public QuizAnswerDTO toDTO(QuizAnswerEntity entity) {

        if (entity == null) {
            return null;
        }

        QuizAnswerDTO dto = new QuizAnswerDTO();

        dto.setQuizAnswerId(entity.getQuizAnswerId());
        dto.setAnswerText(entity.getAnswerText());
        dto.setMarks(entity.getMarks());
        dto.setIsCorrect(entity.getIsCorrect());
        dto.setFeedback(entity.getFeedback());

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getQuizAttempt() != null) {
            dto.setAttemptId(
                    entity.getQuizAttempt().getAttemptId());
        }

        QuizQuestionEntity question = entity.getQuizQuestion();

        if (question != null) {
            dto.setQuizQuestionId(question.getQuizQuestionId());
            dto.setQuestionText(question.getQuestionText());
            dto.setQuestionType(
                    question.getQuestionType().name());
            dto.setQuestionPoints(question.getPoints());

            // Find correct option
            if (question.getOptions() != null) {
                for (QuizOptionEntity option : question.getOptions()) {

                    if (option.isCorrect()) {
                        dto.setCorrectOptionText(
                                option.getOptionText());
                        break;
                    }
                }
            }
        }

        if (entity.getQuizOption() != null) {
            dto.setQuizOptionId(
                    entity.getQuizOption().getQuizOptionId());

            dto.setSelectedOptionText(
                    entity.getQuizOption().getOptionText());
        }

        return dto;
    }

    // Entity -> Student DTO (No Marks or Correct Answer)
    public StudentQuizAnswerDTO toStudentDTO(
            QuizAnswerEntity entity) {

        if (entity == null) {
            return null;
        }

        StudentQuizAnswerDTO dto = new StudentQuizAnswerDTO();

        dto.setQuizAnswerId(entity.getQuizAnswerId());
        dto.setAnswerText(entity.getAnswerText());

        if (entity.getQuizAttempt() != null) {
            dto.setAttemptId(
                    entity.getQuizAttempt().getAttemptId());
        }

        if (entity.getQuizQuestion() != null) {
            dto.setQuizQuestionId(
                    entity.getQuizQuestion().getQuizQuestionId());
        }

        if (entity.getQuizOption() != null) {
            dto.setQuizOptionId(
                    entity.getQuizOption().getQuizOptionId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuizAnswerEntity toEntity(QuizAnswerDTO dto) {

        if (dto == null) {
            return null;
        }

        QuizAnswerEntity entity = new QuizAnswerEntity();

        entity.setQuizAnswerId(dto.getQuizAnswerId());
        entity.setAnswerText(dto.getAnswerText());
        entity.setMarks(dto.getMarks());
        entity.setIsCorrect(dto.getIsCorrect());
        entity.setFeedback(dto.getFeedback());

        return entity;
    }
}
