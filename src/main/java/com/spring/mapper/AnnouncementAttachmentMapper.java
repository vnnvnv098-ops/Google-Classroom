
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.AnnouncementAttachmentDTO;
import com.spring.entity.AnnouncementAttachmentEntity;

@Component
public class AnnouncementAttachmentMapper {

    public AnnouncementAttachmentDTO toDTO(
            AnnouncementAttachmentEntity entity) {

        if (entity == null) {
            return null;
        }

        AnnouncementAttachmentDTO dto =
                new AnnouncementAttachmentDTO();

        dto.setAttachmentId(entity.getAttachmentId());
        dto.setFileName(entity.getFileName());
        dto.setFilePath(entity.getFilePath());
        dto.setFileType(entity.getFileType());
        dto.setFileSize(entity.getFileSize());
        dto.setUploadedAt(entity.getUploadedAt());

        return dto;
    }
}
