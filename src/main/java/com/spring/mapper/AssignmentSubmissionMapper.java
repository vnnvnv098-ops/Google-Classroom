
package com.spring.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.entity.AssignmentSubmissionEntity;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AssignmentSubmissionMapper {

    private final SubmissionAttachmentMapper attachmentMapper;

    public AssignmentSubmissionDTO toDTO(AssignmentSubmissionEntity entity) {

        if (entity == null) {
            return null;
        }

        AssignmentSubmissionDTO dto = new AssignmentSubmissionDTO();

        dto.setSubmissionId(entity.getSubmissionId());
        dto.setTextResponse(entity.getTextResponse());

        dto.setStatus(
            entity.getStatus() != null
                ? entity.getStatus().name()
                : null
        );

        dto.setSubmittedAt(entity.getSubmittedAt());
        dto.setUnsubmittedAt(entity.getUnsubmittedAt());
        dto.setMarks(entity.getMarks());
        dto.setPrivateFeedback(entity.getPrivateFeedback());
        dto.setReturnedAt(entity.getReturnedAt());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        // Assignment information
        if (entity.getAssignment() != null) {
            dto.setAssignmentId(entity.getAssignment().getAssignmentId());
            dto.setAssignmentTitle(entity.getAssignment().getTitle());
            dto.setAssignmentPoints(entity.getAssignment().getPoints());
            dto.setDueDate(entity.getAssignment().getDueDate());
        }

        // Student information
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getUserId());
            dto.setUserName(entity.getUser().getName());
        }

        // Attachment information
        if (entity.getAttachments() != null) {
            dto.setAttachments(
                entity.getAttachments().stream()
                    .map(attachmentMapper::toDTO)
                    .collect(Collectors.toList())
            );
        }

        return dto;
    }
}
