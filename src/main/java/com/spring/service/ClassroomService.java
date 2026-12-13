package com.spring.service;

import java.util.List;

import com.spring.dto.ClassroomDTO;

public interface ClassroomService {

    public String createClass(ClassroomDTO dto, String userId);
    public ClassroomDTO getClassroomById(String classroomId);

    public void archiveClassroom(String classroomId, String userId);

    public void unarchiveClassroom(String classroomId, String userId);

    public List<ClassroomDTO> getArchivedClassrooms(String userId);
    public void updateClassroom(
            String classroomId,
            ClassroomDTO dto,
            String userId);
}