
package com.spring.mapper;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.spring.dto.QuizDTO;
import com.spring.entity.QuizEntity;

@Component
public class QuizMapper {
	
	private static final DateTimeFormatter DATE_FORMATTER =
	        DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Entity -> DTO
    public QuizDTO toDTO(QuizEntity entity) {

        if (entity == null) {
            return null;
        }

        QuizDTO dto = new QuizDTO();

        dto.setQuizId(entity.getQuizId());
        dto.setTitle(entity.getTitle());
        dto.setInstructions(entity.getInstructions());
        dto.setTotalPoints(entity.getTotalPoints());
        dto.setDueDate(entity.getDueDate());
        
     // Due Date Display
        if (entity.getDueDate() != null) {
            dto.setDueDateDisplay(
                    entity.getDueDate().format(DATE_FORMATTER));
        }
        dto.setTimeLimitMinutes(entity.getTimeLimitMinutes());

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

        return dto;
    }

    // DTO -> Entity
    public QuizEntity toEntity(QuizDTO dto) {

        if (dto == null) {
            return null;
        }

        QuizEntity entity = new QuizEntity();

        entity.setQuizId(dto.getQuizId());
        entity.setTitle(dto.getTitle());
        entity.setInstructions(dto.getInstructions());
        entity.setDueDate(dto.getDueDate());
        entity.setTimeLimitMinutes(dto.getTimeLimitMinutes());

        return entity;
    }
}
