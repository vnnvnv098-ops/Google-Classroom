
package com.spring.mapper;

import java.util.stream.Collectors;

import com.spring.dto.MaterialDTO;
import com.spring.dto.MaterialAttachmentDTO;
import com.spring.entity.MaterialEntity;
import com.spring.entity.MaterialAttachmentEntity;

public class MaterialMapper {

    // Entity -> DTO
    public static MaterialDTO toDTO(MaterialEntity material) {

        if (material == null) {
            return null;
        }

        MaterialDTO dto = new MaterialDTO();

        dto.setMaterialId(material.getMaterialId());
        dto.setTitle(material.getTitle());
        dto.setDescription(material.getDescription());

        if (material.getClassroom() != null) {
            dto.setClassroomId(
                material.getClassroom().getClassroomId()
            );
        }

        if (material.getTopic() != null) {
            dto.setTopicId(
                material.getTopic().getTopicId()
            );
        }

        if (material.getUser() != null) {
            dto.setUserId(
                material.getUser().getUserId()
            );
        }

        dto.setCreatedAt(material.getCreatedAt());
        dto.setUpdatedAt(material.getUpdatedAt());

        if (material.getAttachments() != null) {
            dto.setAttachments(
                material.getAttachments()
                    .stream()
                    .map(MaterialMapper::toAttachmentDTO)
                    .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // DTO -> Entity (scalar fields only)
    public static MaterialEntity toEntity(MaterialDTO dto) {

        if (dto == null) {
            return null;
        }

        MaterialEntity material = new MaterialEntity();

        material.setMaterialId(dto.getMaterialId());
        material.setTitle(dto.getTitle());
        material.setDescription(dto.getDescription());

        return material;
    }

    // Attachment Entity -> Attachment DTO
    public static MaterialAttachmentDTO toAttachmentDTO(
            MaterialAttachmentEntity attachment) {

        if (attachment == null) {
            return null;
        }

        MaterialAttachmentDTO dto = new MaterialAttachmentDTO();

        dto.setAttachmentId(attachment.getAttachmentId());
        dto.setAttachmentType(
            attachment.getAttachmentType().name()
        );
        dto.setAttachmentName(attachment.getAttachmentName());
        dto.setAttachmentUrl(attachment.getAttachmentUrl());

        return dto;
    }
}
