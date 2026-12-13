
package com.spring.repository;

import java.util.List;

import com.spring.entity.AssignmentAttachmentEntity;

public interface AssignmentAttachmentRepository {

    Integer saveAttachment(AssignmentAttachmentEntity attachment);

    AssignmentAttachmentEntity getAttachmentById(String attachmentId);

    List<AssignmentAttachmentEntity> getAttachmentsByAssignmentId(String assignmentId);

    Integer updateAttachment(AssignmentAttachmentEntity attachment);

    Integer deleteAttachment(String attachmentId);

}
