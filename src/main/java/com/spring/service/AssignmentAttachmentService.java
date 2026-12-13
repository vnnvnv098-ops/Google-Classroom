
package com.spring.service;

import java.util.List;

import com.spring.dto.AssignmentAttachmentDTO;
import com.spring.entity.AssignmentAttachmentEntity;

public interface AssignmentAttachmentService {

    void createAssignmentAttachments(
            String assignmentId,
            List<AssignmentAttachmentEntity> attachments);

    List<AssignmentAttachmentDTO> getAttachmentsByAssignmentId(
            String assignmentId);

    List<String> updateAttachments(
            String assignmentId,
            String userId,
            List<String> deleteAttachmentIds,
            List<AssignmentAttachmentEntity> newAttachments);

    String deleteAttachment(
            String assignmentId,
            String attachmentId,
            String userId);

    AssignmentAttachmentEntity getAttachmentById(String attachmentId);
}
