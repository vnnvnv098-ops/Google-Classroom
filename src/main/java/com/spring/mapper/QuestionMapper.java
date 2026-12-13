package com.spring.mapper;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.spring.dto.QuestionDTO;
import com.spring.entity.QuestionEntity;

@Component
public class QuestionMapper {

	
	private static final DateTimeFormatter DATE_FORMATTER =
	        DateTimeFormatter.ofPattern("dd/MM/yyyy");
    // Entity -> DTO
    public QuestionDTO toDTO(QuestionEntity entity) {

        if (entity == null) {
            return null;
        }

        QuestionDTO dto = new QuestionDTO();

        dto.setQuestionId(entity.getQuestionId());
        dto.setTitle(entity.getTitle());
        dto.setInstructions(entity.getInstructions());

        if (entity.getQuestionType() != null) {
            dto.setQuestionType(
                    entity.getQuestionType().name());
        }

        dto.setPoints(entity.getPoints());

        if (entity.getVisibility() != null) {
            dto.setVisibility(
                    entity.getVisibility().name());
        }

        dto.setDueDate(entity.getDueDate());
        
     // Due Date Display
        if (entity.getDueDate() != null) {
            dto.setDueDateDisplay(
                    entity.getDueDate().format(DATE_FORMATTER));
        }

        dto.setGraded(entity.isGraded());
        dto.setArchived(entity.isArchived());
        dto.setDeleted(entity.isDeleted());

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getClassroom() != null) {
            dto.setClassroomId(
                    entity.getClassroom().getClassroomId());
        }

        if (entity.getUser() != null) {
            dto.setUserId(
                    entity.getUser().getUserId());
        }
        if (entity.getTopic() != null) {
            dto.setTopicId(
                    entity.getTopic().getTopicId());
        }

        return dto;
    }

    // DTO -> Entity
    public QuestionEntity toEntity(QuestionDTO dto) {

        if (dto == null) {
            return null;
        }

        QuestionEntity entity = new QuestionEntity();

        entity.setQuestionId(dto.getQuestionId());
        entity.setTitle(dto.getTitle());
        entity.setInstructions(dto.getInstructions());

        if (dto.getQuestionType() != null
                && !dto.getQuestionType().trim().isEmpty()) {

            entity.setQuestionType(
                    QuestionEntity.QuestionType.valueOf(
                            dto.getQuestionType().trim()));
        }

        entity.setPoints(dto.getPoints());

        if (dto.getVisibility() != null
                && !dto.getVisibility().trim().isEmpty()) {

            entity.setVisibility(
                    QuestionEntity.Visibility.valueOf(
                            dto.getVisibility().trim()));
        }

        entity.setDueDate(dto.getDueDate());

        entity.setGraded(dto.isGraded());
        entity.setArchived(dto.isArchived());
        entity.setDeleted(dto.isDeleted());

        entity.setCreatedAt(dto.getCreatedAt());
        entity.setUpdatedAt(dto.getUpdatedAt());

        return entity;
    }
}