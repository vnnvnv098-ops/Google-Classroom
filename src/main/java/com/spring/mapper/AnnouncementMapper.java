
package com.spring.mapper;

import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.spring.dto.AnnouncementDTO;
import com.spring.dto.AnnouncementAttachmentDTO;
import com.spring.entity.AnnouncementEntity;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AnnouncementMapper {

    private final AnnouncementAttachmentMapper attachmentMapper;

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Entity to DTO
    public AnnouncementDTO toDTO(AnnouncementEntity entity) {

        if (entity == null) {
            return null;
        }

        AnnouncementDTO dto = new AnnouncementDTO();

        dto.setAnnouncementId(entity.getAnnouncementId());
        dto.setTitle(entity.getTitle());
        dto.setContent(entity.getContent());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        // Date Display
        if (entity.getCreatedAt() != null) {
            dto.setCreatedAtDisplay(
                    entity.getCreatedAt().format(DATE_FORMATTER));
        }

        if (entity.getUpdatedAt() != null) {
            dto.setUpdatedAtDisplay(
                    entity.getUpdatedAt().format(DATE_FORMATTER));
        }

        // Classroom Information
        if (entity.getClassroom() != null) {
            dto.setClassroomId(
                    entity.getClassroom().getClassroomId());
        }

        // User Information
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setUserName(entity.getUser().getName());
        }

        // Attachment Information
        if (entity.getAttachments() != null) {

            List<AnnouncementAttachmentDTO> attachmentDTOs =
                    entity.getAttachments()
                          .stream()
                          .map(attachmentMapper::toDTO)
                          .collect(Collectors.toList());

            dto.setAttachments(attachmentDTOs);

        } else {
            dto.setAttachments(Collections.emptyList());
        }

        return dto;
    }

    // Update DTO data into existing Entity
    public void updateEntityFromDTO(
            AnnouncementDTO dto,
            AnnouncementEntity entity) {

        entity.setTitle(dto.getTitle());
        entity.setContent(dto.getContent());
    }
}
