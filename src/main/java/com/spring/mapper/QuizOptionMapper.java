
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuizOptionDTO;
import com.spring.dto.StudentQuizOptionDTO;
import com.spring.entity.QuizOptionEntity;

@Component
public class QuizOptionMapper {

    // Entity -> Teacher DTO
    public QuizOptionDTO toDTO(QuizOptionEntity entity) {

        if (entity == null) {
            return null;
        }

        QuizOptionDTO dto = new QuizOptionDTO();

        dto.setQuizOptionId(entity.getQuizOptionId());
        dto.setOptionText(entity.getOptionText());
        dto.setCorrect(entity.isCorrect());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getQuizQuestion() != null) {
            dto.setQuizQuestionId(
                    entity.getQuizQuestion().getQuizQuestionId());
        }

        return dto;
    }

    // Entity -> Student DTO (No Correct Answer)
    public StudentQuizOptionDTO toStudentDTO(
            QuizOptionEntity entity) {

        if (entity == null) {
            return null;
        }

        StudentQuizOptionDTO dto = new StudentQuizOptionDTO();

        dto.setQuizOptionId(entity.getQuizOptionId());
        dto.setOptionText(entity.getOptionText());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getQuizQuestion() != null) {
            dto.setQuizQuestionId(
                    entity.getQuizQuestion().getQuizQuestionId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuizOptionEntity toEntity(QuizOptionDTO dto) {

        if (dto == null) {
            return null;
        }

        QuizOptionEntity entity = new QuizOptionEntity();

        entity.setQuizOptionId(dto.getQuizOptionId());
        entity.setOptionText(dto.getOptionText());
        entity.setCorrect(dto.isCorrect());
        entity.setDisplayOrder(dto.getDisplayOrder());

        return entity;
    }
}
