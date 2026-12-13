
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.QuestionResponseDTO;
import com.spring.entity.QuestionResponseEntity;
import com.spring.entity.QuestionResponseEntity.ResponseStatus;

@Component
public class QuestionResponseMapper {

    public QuestionResponseDTO toDTO(QuestionResponseEntity entity) {

        if (entity == null) {
            return null;
        }

        QuestionResponseDTO dto = new QuestionResponseDTO();

        dto.setResponseId(entity.getResponseId());
        dto.setAnswerText(entity.getAnswerText());
        dto.setMarks(entity.getMarks());
        dto.setFeedback(entity.getFeedback());

        if (entity.getStatus() != null) {
            dto.setStatus(entity.getStatus().name());
        }

        dto.setSubmittedAt(entity.getSubmittedAt());
        dto.setReturnedAt(entity.getReturnedAt());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getQuestion() != null) {
            dto.setQuestionId(entity.getQuestion().getQuestionId());
            dto.setQuestionTitle(entity.getQuestion().getTitle());
            dto.setQuestionPoints(entity.getQuestion().getPoints());

            if (entity.getQuestion().getQuestionType() != null) {
                dto.setQuestionType(
                        entity.getQuestion().getQuestionType().name());
            }

            if (entity.getQuestion().getClassroom() != null) {
                dto.setClassroomId(
                        entity.getQuestion().getClassroom().getClassroomId());
            }
        }
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setUserName(entity.getUser().getName());
        }

        if (entity.getQuestionOption() != null) {
            dto.setOptionId(entity.getQuestionOption().getOptionId());
            dto.setOptionText(entity.getQuestionOption().getOptionText());
        }

        return dto;
    }

    public QuestionResponseEntity toEntity(QuestionResponseDTO dto) {

        if (dto == null) {
            return null;
        }

        QuestionResponseEntity entity = new QuestionResponseEntity();

        entity.setResponseId(dto.getResponseId());
        entity.setAnswerText(dto.getAnswerText());
        entity.setMarks(dto.getMarks());
        entity.setFeedback(dto.getFeedback());

        if (dto.getStatus() != null && !dto.getStatus().isEmpty()) {
            entity.setStatus(ResponseStatus.valueOf(dto.getStatus()));
        }

        entity.setSubmittedAt(dto.getSubmittedAt());
        entity.setReturnedAt(dto.getReturnedAt());
        entity.setCreatedAt(dto.getCreatedAt());
        entity.setUpdatedAt(dto.getUpdatedAt());

        return entity;
    }
    
}
