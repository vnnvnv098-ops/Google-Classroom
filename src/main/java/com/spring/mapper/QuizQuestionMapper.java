
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuizQuestionDTO;
import com.spring.entity.QuizQuestionEntity;

@Component
public class QuizQuestionMapper {

    // Entity -> DTO
    public QuizQuestionDTO toDTO(QuizQuestionEntity entity) {

        if (entity == null) {
            return null;
        }

        QuizQuestionDTO dto = new QuizQuestionDTO();

        dto.setQuizQuestionId(entity.getQuizQuestionId());
        dto.setQuestionText(entity.getQuestionText());

        if (entity.getQuestionType() != null) {
            dto.setQuestionType(
                    entity.getQuestionType().name());
        }

        dto.setPoints(entity.getPoints());
        dto.setDisplayOrder(entity.getDisplayOrder());
        dto.setCreatedAt(entity.getCreatedAt());

        if (entity.getQuiz() != null) {
            dto.setQuizId(entity.getQuiz().getQuizId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuizQuestionEntity toEntity(QuizQuestionDTO dto) {

        if (dto == null) {
            return null;
        }

        QuizQuestionEntity entity = new QuizQuestionEntity();

        entity.setQuizQuestionId(dto.getQuizQuestionId());
        entity.setQuestionText(dto.getQuestionText());

        if (dto.getQuestionType() != null
                && !dto.getQuestionType().isEmpty()) {

            entity.setQuestionType(
                    QuizQuestionEntity.QuestionType.valueOf(
                            dto.getQuestionType()));
        }

        entity.setPoints(dto.getPoints());
        entity.setDisplayOrder(dto.getDisplayOrder());

        return entity;
    }
}
