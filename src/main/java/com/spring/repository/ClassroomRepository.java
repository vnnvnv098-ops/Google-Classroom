package com.spring.repository;

import com.spring.entity.ClassroomEntity;

public interface ClassroomRepository {

    public String saveClassroom(ClassroomEntity entity);

    public ClassroomEntity getByClassroomId(String classroomId);

    public ClassroomEntity getByClassCode(String classCode);
}