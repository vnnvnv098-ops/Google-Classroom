
package com.spring.mapper;

import org.springframework.stereotype.Component;

import com.spring.dto.SubmissionAttachmentDTO;
import com.spring.entity.SubmissionAttachmentEntity;

@Component
public class SubmissionAttachmentMapper {

    public SubmissionAttachmentDTO toDTO(SubmissionAttachmentEntity entity) {

        if (entity == null) {
            return null;
        }

        SubmissionAttachmentDTO dto = new SubmissionAttachmentDTO();

        dto.setAttachmentId(entity.getAttachmentId());
        dto.setFileName(entity.getFileName());
        dto.setFilePath(entity.getFilePath());
        dto.setUploadAt(entity.getUploadAt());

        return dto;
    }
}
