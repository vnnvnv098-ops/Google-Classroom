
package com.spring.repository;

import java.util.List;

import com.spring.entity.SubmissionAttachmentEntity;

public interface SubmissionAttachmentRepository {

    Integer saveAttachment(SubmissionAttachmentEntity attachment);

    List<SubmissionAttachmentEntity> findBySubmissionId(String submissionId);

    SubmissionAttachmentEntity findByAttachmentId(String attachmentId);

    Integer deleteAttachment(String attachmentId);
}
