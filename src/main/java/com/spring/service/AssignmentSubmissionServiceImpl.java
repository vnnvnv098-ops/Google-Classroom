
package com.spring.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.entity.AssignmentEntity;
import com.spring.entity.AssignmentSubmissionEntity;
import com.spring.entity.AssignmentSubmissionEntity.SubmissionStatus;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.SubmissionAttachmentEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.AssignmentSubmissionMapper;
import com.spring.repository.AssignmentRepository;
import com.spring.repository.AssignmentSubmissionRepository;
import com.spring.repository.SubmissionAttachmentRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
@Transactional
public class AssignmentSubmissionServiceImpl
        implements AssignmentSubmissionService {

    private final AssignmentSubmissionRepository submissionRepository;
    private final SubmissionAttachmentRepository attachmentRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final ClassMemberService classMemberService;
    private final AssignmentSubmissionMapper submissionMapper;

    private static final Path UPLOAD_DIRECTORY = Paths.get(
            "D:/eclipse-workspace1/Google-Classroom/src/main/webapp/uploads/submissions");

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(
            "txt", "pdf", "jpg", "jpeg", "png",
            "doc", "docx", "ppt", "pptx", "xls", "xlsx");

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;
    private static final long MAX_TOTAL_SIZE = 10 * 1024 * 1024;

    // Check Student Permission
    private boolean isStudentMember(String classroomId, String userId) {

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, userId);

        return member != null
                && "STUDENT".equals(member.getMemberRole());
    }

    // Check Teacher Permission
    private boolean canManageSubmission(String classroomId, String userId) {

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, userId);

        if (member == null) {
            return false;
        }

        String role = member.getMemberRole();

        return "OWNER".equals(role)
                || "CO_TEACHER".equals(role)
                || "TEACHER".equals(role);
    }

    // Get Assignment and Check Student Membership
    private AssignmentEntity getAssignmentForStudent(
            String assignmentId, String userId) {

        AssignmentEntity assignment =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (assignment == null) {
            throw new IllegalArgumentException("Assignment not found.");
        }

        if (assignment.isArchived() || assignment.isDeleted()) {
            throw new IllegalArgumentException(
                    "This assignment is not available.");
        }

        String classroomId =
                assignment.getClassroom().getClassroomId();

        if (!isStudentMember(classroomId, userId)) {
            throw new IllegalArgumentException(
                    "You are not a student in this classroom.");
        }

        return assignment;
    }

    // Get Submission and Check Owner
    private AssignmentSubmissionEntity getStudentSubmission(
            String submissionId, String userId) {

        AssignmentSubmissionEntity submission =
                submissionRepository.findBySubmissionId(submissionId);

        if (submission == null) {
            throw new IllegalArgumentException(
                    "Submission not found.");
        }

        if (submission.getUser() == null
                || !Objects.equals(
                        userId,
                        submission.getUser().getUserId())) {

            throw new IllegalArgumentException(
                    "You cannot access this submission.");
        }

        return submission;
    }

    // Get Submission and Check Teacher Permission
    private AssignmentSubmissionEntity getTeacherSubmission(
            String submissionId, String teacherId) {

        AssignmentSubmissionEntity submission =
                submissionRepository.findBySubmissionId(submissionId);

        if (submission == null) {
            throw new IllegalArgumentException(
                    "Submission not found.");
        }

        String classroomId =
                submission.getAssignment()
                        .getClassroom()
                        .getClassroomId();

        if (!canManageSubmission(classroomId, teacherId)) {
            throw new IllegalArgumentException(
                    "You cannot manage this submission.");
        }

        return submission;
    }

    // Get or Create Student Submission
    @Override
    public AssignmentSubmissionDTO getSubmission(
            String assignmentId, String userId) {

        AssignmentEntity assignment =
                getAssignmentForStudent(assignmentId, userId);

        AssignmentSubmissionEntity submission =
                submissionRepository.findByAssignmentAndUser(
                        assignmentId, userId);

        if (submission == null) {

            UserEntity user =
                    userRepository.getByUserId(userId);

            if (user == null) {
                throw new IllegalArgumentException("User not found.");
            }

            submission = new AssignmentSubmissionEntity();

            submission.setSubmissionId(UUID.randomUUID().toString());
            submission.setAssignment(assignment);
            submission.setUser(user);

            submission.setStatus(
                    AssignmentSubmissionEntity.SubmissionStatus.DRAFT);

            submissionRepository.saveSubmission(submission);
        }

        return submissionMapper.toDTO(submission);
    }

    @Override
    public Integer saveDraft(
            AssignmentSubmissionDTO dto,
            String userId,
            MultipartFile[] files) {

        if (dto == null || dto.getAssignmentId() == null) {
            throw new IllegalArgumentException("Invalid assignment.");
        }

        // Check assignment and student membership
        AssignmentEntity assignment =
                getAssignmentForStudent(dto.getAssignmentId(), userId);

        // Find existing submission
        AssignmentSubmissionEntity submission =
                submissionRepository.findByAssignmentAndUser(
                        dto.getAssignmentId(),
                        userId
                );

        boolean isNew = false;

        // Create new submission if not exists
        if (submission == null) {

            submission = new AssignmentSubmissionEntity();

            submission.setSubmissionId(UUID.randomUUID().toString());
            submission.setAssignment(assignment);
            submission.setUser(userRepository.getByUserId(userId));
            submission.setStatus(SubmissionStatus.DRAFT);

            isNew = true;

        } else {

            // Only DRAFT submission can be edited
            if (submission.getStatus() != SubmissionStatus.DRAFT) {
                throw new IllegalArgumentException(
                        "You cannot edit this submission."
                );
            }
        }

        // Update text response
        submission.setTextResponse(dto.getTextResponse());
        submission.setStatus(SubmissionStatus.DRAFT);

        // Save submission first
        if (isNew) {
            submissionRepository.saveSubmission(submission);
        } else {
            submissionRepository.updateSubmission(submission);
        }

        // Upload attachments if files are selected
        if (files != null && files.length > 0) {

            uploadAttachments(
                    submission.getSubmissionId(),
                    userId,
                    files
            );
        }

        return 1;
    }
    // Turn In Assignment
    @Override
    public Integer turnInAssignment(
            String submissionId, String userId) {

        AssignmentSubmissionEntity submission =
                getStudentSubmission(submissionId, userId);

        if (submission.getStatus()
                != AssignmentSubmissionEntity.SubmissionStatus.DRAFT) {

            throw new IllegalArgumentException(
                    "Only draft submissions can be turned in.");
        }

        submission.setStatus(
                AssignmentSubmissionEntity.SubmissionStatus.TURNED_IN);

        submission.setSubmittedAt(
                java.time.LocalDateTime.now());

        submission.setUnsubmittedAt(null);

        submissionRepository.updateSubmission(submission);

        return 1;
    }

    // Unsubmit Assignment
    @Override
    public Integer unsubmitAssignment(
            String submissionId, String userId) {

        AssignmentSubmissionEntity submission =
                getStudentSubmission(submissionId, userId);

        if (submission.getStatus()
                != AssignmentSubmissionEntity.SubmissionStatus.TURNED_IN) {

            throw new IllegalArgumentException(
                    "Only turned-in submissions can be unsubmitted.");
        }

        submission.setStatus(
                AssignmentSubmissionEntity.SubmissionStatus.DRAFT);

        submission.setUnsubmittedAt(
                java.time.LocalDateTime.now());

        submission.setSubmittedAt(null);

        submissionRepository.updateSubmission(submission);

        return 1;
    }

    // Upload Submission Attachments
    @Override
    public Integer uploadAttachments(
            String submissionId,
            String userId,
            MultipartFile[] files) {

        AssignmentSubmissionEntity submission =
                getStudentSubmission(submissionId, userId);

        if (submission.getStatus()
                != AssignmentSubmissionEntity.SubmissionStatus.DRAFT) {

            throw new IllegalArgumentException(
                    "Please unsubmit before uploading files.");
        }

        if (files == null || files.length == 0) {
            return 0;
        }

        List<Path> uploadedFiles = new ArrayList<>();

        try {

            Files.createDirectories(UPLOAD_DIRECTORY);

            long totalSize = 0;
            int savedCount = 0;

            for (MultipartFile file : files) {

                if (file == null || file.isEmpty()) {
                    continue;
                }

                // Maximum 5MB per file
                if (file.getSize() > MAX_FILE_SIZE) {
                    throw new IllegalArgumentException(
                            "File size must not exceed 5MB.");
                }

                totalSize += file.getSize();

                // Maximum 10MB total
                if (totalSize > MAX_TOTAL_SIZE) {
                    throw new IllegalArgumentException(
                            "Total file size must not exceed 10MB.");
                }

                String originalName = file.getOriginalFilename();

                if (originalName == null
                        || originalName.trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Invalid filename.");
                }

                originalName = Paths.get(originalName)
                        .getFileName().toString();

                int dotIndex = originalName.lastIndexOf(".");

                if (dotIndex < 0) {
                    throw new IllegalArgumentException(
                            "Invalid file extension.");
                }

                String extension = originalName
                        .substring(dotIndex + 1).toLowerCase();

                if (!ALLOWED_EXTENSIONS.contains(extension)) {
                    throw new IllegalArgumentException(
                            "File type is not allowed.");
                }

                // Generate unique filename
                String newFileName =
                        UUID.randomUUID().toString()
                                + "." + extension;

                Path filePath =
                        UPLOAD_DIRECTORY.resolve(newFileName);

                Files.copy(file.getInputStream(), filePath);

                uploadedFiles.add(filePath);

                // Create Attachment Entity
                SubmissionAttachmentEntity attachment =
                        new SubmissionAttachmentEntity();

                attachment.setAttachmentId(
                        UUID.randomUUID().toString());

                attachment.setFileName(originalName);

                attachment.setFilePath(
                        "/uploads/submissions/" + newFileName);

                attachment.setSubmission(submission);

                attachmentRepository.saveAttachment(attachment);

                savedCount++;
            }

            return savedCount;

        } catch (Exception e) {

            // Remove uploaded physical files if upload fails
            for (Path path : uploadedFiles) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            throw new IllegalArgumentException(
                    "Unable to upload submission attachments.", e);
        }
    }

    // Delete Submission Attachment
    @Override
    public Integer deleteAttachment(
            String attachmentId, String userId) {

        SubmissionAttachmentEntity attachment =
                attachmentRepository.findByAttachmentId(attachmentId);

        if (attachment == null
                || attachment.getSubmission() == null) {

            return 0;
        }

        AssignmentSubmissionEntity submission =
                attachment.getSubmission();

        if (submission.getUser() == null
                || !Objects.equals(
                        userId,
                        submission.getUser().getUserId())) {

            throw new IllegalArgumentException(
                    "You cannot delete this attachment.");
        }

        if (submission.getStatus()
                != AssignmentSubmissionEntity.SubmissionStatus.DRAFT) {

            throw new IllegalArgumentException(
                    "Please unsubmit before deleting files.");
        }

        String filePath = attachment.getFilePath();

        attachmentRepository.deleteAttachment(attachmentId);

        // Delete physical file
        if (filePath != null && !filePath.trim().isEmpty()) {

            Path oldFile = UPLOAD_DIRECTORY
                    .resolve(Paths.get(filePath).getFileName())
                    .normalize();

            if (oldFile.startsWith(UPLOAD_DIRECTORY.normalize())) {
                try {
                    Files.deleteIfExists(oldFile);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return 1;
    }

    // Get All Submissions By Assignment ID (Teacher)
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionDTO> getSubmissionsByAssignment(
            String assignmentId, String teacherId) {

        AssignmentEntity assignment =
                assignmentRepository.getByAssignmentId(assignmentId);

        if (assignment == null) {
            throw new IllegalArgumentException(
                    "Assignment not found.");
        }

        String classroomId =
                assignment.getClassroom().getClassroomId();

        if (!canManageSubmission(classroomId, teacherId)) {
            throw new IllegalArgumentException(
                    "You cannot view these submissions.");
        }

        List<AssignmentSubmissionEntity> submissions =
                submissionRepository.findByAssignmentId(assignmentId);

        List<AssignmentSubmissionDTO> dtos = new ArrayList<>();

        for (AssignmentSubmissionEntity submission : submissions) {
            dtos.add(submissionMapper.toDTO(submission));
        }

        return dtos;
    }

    // Get Submission By ID (Teacher)
    @Override
    @Transactional(readOnly = true)
    public AssignmentSubmissionDTO getSubmissionById(
            String submissionId, String teacherId) {

        AssignmentSubmissionEntity submission =
                getTeacherSubmission(submissionId, teacherId);

        return submissionMapper.toDTO(submission);
    }

    // Grade and Return Submission

    // Grade and Return Submission
    @Override
    public Integer returnSubmission(
            String submissionId,
            String teacherId,
            AssignmentSubmissionDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Invalid grading data.");
        }

        AssignmentSubmissionEntity submission =
                getTeacherSubmission(submissionId, teacherId);

        // Allow both TURNED_IN and RETURNED submissions
        if (submission.getStatus() != SubmissionStatus.TURNED_IN
                && submission.getStatus() != SubmissionStatus.RETURNED) {

            throw new IllegalArgumentException(
                    "Only turned-in or returned submissions can be graded.");
        }

        // Validate marks
        if (dto.getMarks() == null
                || dto.getMarks().signum() < 0) {

            throw new IllegalArgumentException(
                    "Invalid marks.");
        }

        BigDecimalCheck.validate(
                dto.getMarks(),
                submission.getAssignment().getPoints());

        // Update grade and private feedback
        submission.setMarks(dto.getMarks());
        submission.setPrivateFeedback(dto.getPrivateFeedback());

        // Keep submission status as RETURNED
        submission.setStatus(SubmissionStatus.RETURNED);

        submission.setReturnedAt(
                java.time.LocalDateTime.now());

        submissionRepository.updateSubmission(submission);

        return 1;
    }

    // Validate Marks
    private static class BigDecimalCheck {

        private static void validate(
                java.math.BigDecimal marks,
                java.math.BigDecimal totalPoints) {

            if (totalPoints != null
                    && marks.compareTo(totalPoints) > 0) {

                throw new IllegalArgumentException(
                        "Marks cannot exceed assignment points.");
            }
        }
    }
 // Get Turned In Submissions By Classroom (Teacher)
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionDTO> getTurnedInByClassroom(
            String classroomId, String teacherId) {

        // Check Teacher Permission
        if (!canManageSubmission(classroomId, teacherId)) {
            throw new IllegalArgumentException(
                    "You cannot view these submissions.");
        }

        // Get TURNED_IN submissions
        List<AssignmentSubmissionEntity> submissions =
                submissionRepository.findTurnedInByClassroomId(classroomId);

        // Convert Entity to DTO
        List<AssignmentSubmissionDTO> dtos = new ArrayList<>();

        for (AssignmentSubmissionEntity submission : submissions) {
            dtos.add(submissionMapper.toDTO(submission));
        }

        return dtos;
    }
 // Get Returned Submissions By Classroom (Teacher)
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionDTO> getReturnedByClassroom(
            String classroomId, String teacherId) {

        // Check Teacher Permission
        if (!canManageSubmission(classroomId, teacherId)) {
            throw new IllegalArgumentException(
                    "You cannot view these submissions.");
        }

        // Get RETURNED submissions
        List<AssignmentSubmissionEntity> submissions =
                submissionRepository.findReturnedByClassroomId(classroomId);

        // Convert Entity to DTO
        List<AssignmentSubmissionDTO> dtos = new ArrayList<>();

        for (AssignmentSubmissionEntity submission : submissions) {
            dtos.add(submissionMapper.toDTO(submission));
        }

        return dtos;
    }
 // Get Student Submissions By Classroom
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentSubmissionDTO> getStudentSubmissionsByClassroom(
            String classroomId,
            String userId) {

        // Check Student Permission
        if (!isStudentMember(classroomId, userId)) {
            throw new IllegalArgumentException(
                    "You cannot view these submissions.");
        }

        // Get all submissions of this student
        List<AssignmentSubmissionEntity> submissions =
                submissionRepository.findByUserId(userId);

        List<AssignmentSubmissionDTO> dtos = new ArrayList<>();

        for (AssignmentSubmissionEntity submission : submissions) {

            // Only get submissions belonging to this classroom
            if (submission.getAssignment() != null
                    && submission.getAssignment()
                            .getClassroom() != null
                    && classroomId.equals(
                            submission.getAssignment()
                                    .getClassroom()
                                    .getClassroomId())) {

                dtos.add(submissionMapper.toDTO(submission));
            }
        }

        return dtos;
    }
}
