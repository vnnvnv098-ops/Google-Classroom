
package com.spring.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.AssignmentSubmissionDTO;

public interface AssignmentSubmissionService {

    // Student
    AssignmentSubmissionDTO getSubmission(
        String assignmentId, String userId);

    Integer saveDraft(
    	    AssignmentSubmissionDTO dto,
    	    String userId,
    	    MultipartFile[] files
    	);

    Integer turnInAssignment(
        String submissionId, String userId);

    Integer unsubmitAssignment(
        String submissionId, String userId);

    Integer uploadAttachments(
        String submissionId, String userId, MultipartFile[] files);

    Integer deleteAttachment(
        String attachmentId, String userId);

    // Teacher
    List<AssignmentSubmissionDTO> getSubmissionsByAssignment(
        String assignmentId, String teacherId);

    AssignmentSubmissionDTO getSubmissionById(
        String submissionId, String teacherId);

    Integer returnSubmission(
        String submissionId,
        String teacherId,
        AssignmentSubmissionDTO dto);
    
 // Get Turned In Submissions By Classroom (Teacher)
    List<AssignmentSubmissionDTO> getTurnedInByClassroom(
            String classroomId, String teacherId);
    
 // Get Returned Submissions By Classroom (Teacher)
    List<AssignmentSubmissionDTO> getReturnedByClassroom(
            String classroomId, String teacherId);
    
    List<AssignmentSubmissionDTO> getStudentSubmissionsByClassroom(
            String classroomId,
            String userId);
}
