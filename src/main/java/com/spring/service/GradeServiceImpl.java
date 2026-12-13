
package com.spring.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.GradeDTO;
import com.spring.entity.AssignmentEntity;
import com.spring.entity.AssignmentSubmissionEntity;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.GradeEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.GradeMapper;
import com.spring.repository.AssignmentSubmissionRepository;
import com.spring.repository.GradeRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final AssignmentSubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final ClassMemberService classMemberService;
    
    
    
    // Create Grade
    @Override
    public String createGrade(GradeDTO dto, String teacherId) {

        AssignmentSubmissionEntity submission =
                submissionRepository.findBySubmissionId(dto.getSubmissionId());

        if (submission == null) {
            throw new RuntimeException("Submission not found");
        }

        checkTeacherPermission(submission, teacherId);

        if (submission.getStatus()
                != AssignmentSubmissionEntity.SubmissionStatus.TURNED_IN) {
            throw new RuntimeException("Student has not turned in this assignment");
        }

        GradeEntity existingGrade =
                gradeRepository.getBySubmissionId(dto.getSubmissionId());

        if (existingGrade != null) {
            throw new RuntimeException("Grade already exists for this submission");
        }

        validatePoints(dto.getPoints(), submission.getAssignment());

        UserEntity teacher = userRepository.getByUserId(teacherId);

        GradeEntity grade = new GradeEntity();

        grade.setGradeId(UUID.randomUUID().toString());
        grade.setPoints(dto.getPoints());
        grade.setFeedback(dto.getFeedback());
        grade.setUser(teacher);
        grade.setSubmission(submission);

        return gradeRepository.saveGrade(grade);
    }

    // Get Grade By ID
    @Override
    @Transactional(readOnly = true)
    public GradeDTO getGradeById(String gradeId) {

        GradeEntity grade = gradeRepository.getByGradeId(gradeId);

        return GradeMapper.toDTO(grade);
    }

    // Get Grade By Submission ID
    @Override
    @Transactional(readOnly = true)
    public GradeDTO getGradeBySubmissionId(String submissionId) {

        GradeEntity grade =
                gradeRepository.getBySubmissionId(submissionId);

        if (grade == null) {
            return null;
        }

        return GradeMapper.toDTO(grade);
    }

    // Get All Grades
    @Override
    @Transactional(readOnly = true)
    public List<GradeDTO> getAllGrades() {

        List<GradeEntity> grades = gradeRepository.getAllGrades();

        List<GradeDTO> dtoList = new ArrayList<>();

        for (GradeEntity grade : grades) {
            dtoList.add(GradeMapper.toDTO(grade));
        }

        return dtoList;
    }

    // Update Grade
    @Override
    public String updateGrade(GradeDTO dto, String teacherId) {

        GradeEntity grade =
                gradeRepository.getByGradeId(dto.getGradeId());

        AssignmentSubmissionEntity submission = grade.getSubmission();

        checkTeacherPermission(submission, teacherId);

        validatePoints(dto.getPoints(), submission.getAssignment());

        grade.setPoints(dto.getPoints());
        grade.setFeedback(dto.getFeedback());

        // Updated Grade must be returned again
        if (grade.isReturned()) {
            grade.setReturned(false);
            grade.setReturnedAt(null);

            submission.setStatus(
                AssignmentSubmissionEntity.SubmissionStatus.TURNED_IN
            );

            submission.setReturnedAt(null);
        }

        return gradeRepository.updateGrade(grade);
    }

    // Delete Grade
    @Override
    public String deleteGrade(String gradeId, String teacherId) {

        GradeEntity grade =
                gradeRepository.getByGradeId(gradeId);

        checkTeacherPermission(grade.getSubmission(), teacherId);

        if (grade.isReturned()) {
            throw new RuntimeException(
                "Returned grade cannot be deleted"
            );
        }

        return gradeRepository.deleteGrade(gradeId);
    }

    // Return Grade
    @Override
    public void returnGrade(String gradeId, String teacherId) {

        GradeEntity grade =
                gradeRepository.getByGradeId(gradeId);

        AssignmentSubmissionEntity submission = grade.getSubmission();

        checkTeacherPermission(submission, teacherId);

        if (grade.isReturned()) {
            throw new RuntimeException("Grade has already been returned");
        }

        LocalDateTime now = LocalDateTime.now();

        grade.setReturned(true);
        grade.setReturnedAt(now);

        submission.setStatus(
            AssignmentSubmissionEntity.SubmissionStatus.RETURNED
        );

        submission.setReturnedAt(now);
    }

    // Check Teacher Permission
    private void checkTeacherPermission(
            AssignmentSubmissionEntity submission,
            String teacherId) {

        String classroomId = submission.getAssignment()
                .getClassroom()
                .getClassroomId();

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        teacherId
                );

        if (member == null) {
            throw new RuntimeException(
                    "You are not allowed to manage this grade.");
        }

        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            throw new RuntimeException(
                    "You are not allowed to manage this grade.");
        }
    }

    // Validate Grade Points
    private void validatePoints(
            BigDecimal points,
            AssignmentEntity assignment) {

        if (points == null) {
            throw new RuntimeException("Points are required");
        }

        if (points.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Points cannot be negative");
        }

        BigDecimal maxPoints = assignment.getPoints();

        if (maxPoints == null) {
            throw new RuntimeException(
                "Maximum assignment points are not configured"
            );
        }

        if (points.compareTo(maxPoints) > 0) {
            throw new RuntimeException(
                "Points cannot exceed maximum assignment points: "
                + maxPoints
            );
        }
    }
    
}
