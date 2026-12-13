
package com.spring.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.spring.entity.AssignmentEntity;

public interface AssignmentRepository {

    String saveAssignment(AssignmentEntity entity);

    AssignmentEntity getByAssignmentId(String assignmentId);

    List<AssignmentEntity> getAssignmentsByClassroomId(String classroomId);

    
    List<AssignmentEntity> getUpcomingAssignmentsByClassroomId(
            String classroomId, LocalDateTime currentDateTime);

    void updateAssignment(AssignmentEntity entity);

    void deleteAssignment(AssignmentEntity entity);
    List<AssignmentEntity> getStudentAssignmentsByClassroomId(
            String classroomId);
}
