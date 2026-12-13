
package com.spring.repository;

import java.util.List;

import com.spring.entity.AssignmentSubmissionEntity;

public interface AssignmentSubmissionRepository {

    Integer saveSubmission(AssignmentSubmissionEntity submission);

    AssignmentSubmissionEntity findBySubmissionId(String submissionId);

    AssignmentSubmissionEntity findByAssignmentAndUser(
        String assignmentId, String userId);

    List<AssignmentSubmissionEntity> findByAssignmentId(String assignmentId);

    List<AssignmentSubmissionEntity> findByUserId(String userId);

    Integer updateSubmission(AssignmentSubmissionEntity submission);

    Integer deleteSubmission(String submissionId);
    
    List<AssignmentSubmissionEntity> findTurnedInByClassroomId(
            String classroomId);
    
    List<AssignmentSubmissionEntity> findReturnedByClassroomId(
            String classroomId);
}
