
package com.spring.mapper;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.spring.dto.AssignmentDTO;
import com.spring.entity.AssignmentEntity;

@Component
public class AssignmentMapper {

	
	   private static final DateTimeFormatter DATE_FORMATTER =
	            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Entity -> DTO
    public AssignmentDTO toDTO(AssignmentEntity entity) {

        if (entity == null) {
            return null;
        }

        AssignmentDTO dto = new AssignmentDTO();

        dto.setAssignmentId(entity.getAssignmentId());
        dto.setTitle(entity.getTitle());
        dto.setInstruction(entity.getInstruction());
        dto.setPoints(entity.getPoints());
        dto.setDueDate(entity.getDueDate());
        // Due Date Display
        if (entity.getDueDate() != null) {
            dto.setDueDateDisplay(
                    entity.getDueDate().format(DATE_FORMATTER));
        }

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
    public AssignmentEntity toEntity(AssignmentDTO dto) {

        if (dto == null) {
            return null;
        }

        AssignmentEntity entity = new AssignmentEntity();

        entity.setAssignmentId(dto.getAssignmentId());
        entity.setTitle(dto.getTitle());
        entity.setInstruction(dto.getInstruction());
        entity.setPoints(dto.getPoints());
        entity.setDueDate(dto.getDueDate());

        entity.setArchived(dto.isArchived());
        entity.setDeleted(dto.isDeleted());

        entity.setCreatedAt(dto.getCreatedAt());
        entity.setUpdatedAt(dto.getUpdatedAt());

        return entity;
    }
}
