
package com.spring.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.AssignmentAttachmentDTO;
import com.spring.entity.AssignmentAttachmentEntity;
import com.spring.entity.AssignmentEntity;
import com.spring.mapper.AssignmentAttachmentMapper;
import com.spring.repository.AssignmentAttachmentRepository;
import com.spring.repository.AssignmentRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AssignmentAttachmentServiceImpl
        implements AssignmentAttachmentService {

    private final AssignmentRepository assignmentRepository;
    private final AssignmentAttachmentRepository attachmentRepository;

    // Create Assignment With Attachments
    @Override
    @Transactional
    public void createAssignmentAttachments(
            String assignmentId,
            List<AssignmentAttachmentEntity> attachments) {

        if (attachments == null || attachments.isEmpty()) {
            return;
        }

        AssignmentEntity assignment =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (assignment == null) {
            throw new IllegalArgumentException(
                    "Assignment not found.");
        }

        for (AssignmentAttachmentEntity attachment : attachments) {

            attachment.setAssignment(assignment);

            attachmentRepository.saveAttachment(attachment);
        }
    }

    // Get Attachments By Assignment ID
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentAttachmentDTO> getAttachmentsByAssignmentId(
            String assignmentId) {

        List<AssignmentAttachmentEntity> attachments =
                attachmentRepository
                        .getAttachmentsByAssignmentId(assignmentId);

        return attachments.stream()
                .map(AssignmentAttachmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Update Assignment Attachments
    @Override
    @Transactional
    public List<String> updateAttachments(
            String assignmentId,
            String userId,
            List<String> deleteAttachmentIds,
            List<AssignmentAttachmentEntity> newAttachments) {

        // 1. Find Assignment
        AssignmentEntity assignment =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (assignment == null) {
            return null;
        }

        // 2. Check Assignment Owner
        if (assignment.getUser() == null
                || !Objects.equals(
                        userId,
                        assignment.getUser().getUserId())) {
            return null;
        }

        // 3. Handle null deleteAttachmentIds
        if (deleteAttachmentIds == null) {
            deleteAttachmentIds = new ArrayList<>();
        }

        // 4. Remove duplicate attachment IDs
        Set<String> uniqueIds = new HashSet<>(deleteAttachmentIds);

        if (uniqueIds.size() != deleteAttachmentIds.size()) {
            throw new IllegalArgumentException(
                    "Duplicate attachment IDs.");
        }

        List<String> filePaths = new ArrayList<>();

        // 5. Validate Existing Attachments First
        if (!deleteAttachmentIds.isEmpty()) {

            for (String attachmentId : deleteAttachmentIds) {

                AssignmentAttachmentEntity attachment =
                        attachmentRepository.getAttachmentById(attachmentId);

                if (attachment == null
                        || attachment.getAssignment() == null
                        || !Objects.equals(
                                assignmentId,
                                attachment.getAssignment().getAssignmentId())) {

                    throw new IllegalArgumentException(
                            "Invalid attachment ID.");
                }
            }

            // 6. Delete Selected Existing Attachments
            for (String attachmentId : deleteAttachmentIds) {

                AssignmentAttachmentEntity attachment =
                        attachmentRepository.getAttachmentById(attachmentId);

                if (attachment.getAttachmentType()
                        == AssignmentAttachmentEntity.AttachmentType.FILE) {

                    filePaths.add(attachment.getAttachmentUrl());
                }

                attachmentRepository.deleteAttachment(attachmentId);
            }
        }

        // 7. Add New Attachments
        if (newAttachments != null
                && !newAttachments.isEmpty()) {

            for (AssignmentAttachmentEntity attachment : newAttachments) {

                attachment.setAssignment(assignment);

                attachmentRepository.saveAttachment(attachment);
            }
        }

        // 8. Return deleted physical file paths
        return filePaths;
    }

    // Delete Attachment
    @Override
    @Transactional
    public String deleteAttachment(
            String assignmentId,
            String attachmentId,
            String userId) {

        AssignmentEntity assignment =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (assignment == null) {
            return null;
        }

        // Check Assignment Owner
        if (assignment.getUser() == null
                || !Objects.equals(
                        userId,
                        assignment.getUser().getUserId())) {
            return null;
        }

        AssignmentAttachmentEntity attachment =
                attachmentRepository.getAttachmentById(attachmentId);

        if (attachment == null) {
            return null;
        }

        // Check Assignment
        if (attachment.getAssignment() == null
                || !Objects.equals(
                        assignmentId,
                        attachment.getAssignment()
                                .getAssignmentId())) {
            return null;
        }
        String filePath = null;

        if (attachment.getAttachmentType()
                == AssignmentAttachmentEntity.AttachmentType.FILE) {

            filePath = attachment.getAttachmentUrl();
        }

        attachmentRepository.deleteAttachment(attachmentId);

        return filePath;
    }

    // Get Attachment By ID
    @Override
    @Transactional(readOnly = true)
    public AssignmentAttachmentEntity getAttachmentById(
            String attachmentId) {

        return attachmentRepository.getAttachmentById(attachmentId);
    }

}
