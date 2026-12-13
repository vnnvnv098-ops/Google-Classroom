package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuestionOptionDTO;
import com.spring.entity.QuestionOptionEntity;

@Component
public class QuestionOptionMapper {

    // Entity -> DTO
    public QuestionOptionDTO toDTO(QuestionOptionEntity entity) {

        if (entity == null) {
            return null;
        }

        QuestionOptionDTO dto = new QuestionOptionDTO();

        dto.setOptionId(entity.getOptionId());
        dto.setOptionText(entity.getOptionText());
        dto.setCorrect(entity.isCorrect());
        dto.setDisplayOrder(entity.getDisplayOrder());

        if (entity.getQuestion() != null) {
            dto.setQuestionId(
                    entity.getQuestion().getQuestionId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuestionOptionEntity toEntity(QuestionOptionDTO dto) {

        if (dto == null) {
            return null;
        }

        QuestionOptionEntity entity = new QuestionOptionEntity();

        entity.setOptionId(dto.getOptionId());
        entity.setOptionText(dto.getOptionText());
        entity.setCorrect(dto.isCorrect());
        entity.setDisplayOrder(dto.getDisplayOrder());

        return entity;
    }
}