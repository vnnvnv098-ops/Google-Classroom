
package com.spring.mapper;

import com.spring.dto.AssignmentAttachmentDTO;
import com.spring.entity.AssignmentAttachmentEntity;

public class AssignmentAttachmentMapper {

    public static AssignmentAttachmentDTO toDTO(
            AssignmentAttachmentEntity entity) {

        if (entity == null) {
            return null;
        }

        AssignmentAttachmentDTO dto =
                new AssignmentAttachmentDTO();

        dto.setAttachmentId(entity.getAttachmentId());
        dto.setAttachmentName(entity.getAttachmentName());

        dto.setAttachmentType(
                entity.getAttachmentType() != null
                    ? entity.getAttachmentType().name()
                    : null
        );

        dto.setAttachmentUrl(entity.getAttachmentUrl());
        dto.setCreatedAt(entity.getCreatedAt());

        dto.setAssignmentId(
                entity.getAssignment() != null
                    ? entity.getAssignment().getAssignmentId()
                    : null
        );

        return dto;
    }

    public static AssignmentAttachmentEntity toEntity(
            AssignmentAttachmentDTO dto) {

        if (dto == null) {
            return null;
        }

        AssignmentAttachmentEntity entity =
                new AssignmentAttachmentEntity();

        entity.setAttachmentId(dto.getAttachmentId());
        entity.setAttachmentName(dto.getAttachmentName());

        entity.setAttachmentType(
                dto.getAttachmentType() != null
                    ? AssignmentAttachmentEntity.AttachmentType.valueOf(
                            dto.getAttachmentType().toUpperCase())
                    : null
        );

        entity.setAttachmentUrl(dto.getAttachmentUrl());
        entity.setCreatedAt(dto.getCreatedAt());

        return entity;
    }
}
