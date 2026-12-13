
package com.spring.service;

import java.util.List;

import com.spring.dto.AssignmentDTO;
import com.spring.entity.AssignmentAttachmentEntity;

public interface AssignmentService {

    // Create Assignment
    public String createAssignment(AssignmentDTO dto);

    // Create Assignment With Attachments
    public String createAssignmentWithAttachments(
            AssignmentDTO dto,
            List<AssignmentAttachmentEntity> attachments);

    // Get Assignment By ID
    public AssignmentDTO getByAssignmentId(String assignmentId);

    // Get Assignments By Classroom ID
    public List<AssignmentDTO> getAssignmentsByClassroomId(
            String classroomId);

    // Update Assignment
    public boolean updateAssignment(AssignmentDTO dto);

    // Delete Assignment
    public boolean deleteAssignment(String assignmentId);
 // Get Upcoming Assignments By Classroom ID
    public List<AssignmentDTO> getUpcomingAssignmentsByClassroomId(
            String classroomId);
    List<AssignmentDTO> getStudentAssignmentsByClassroomId(
            String classroomId);
}
