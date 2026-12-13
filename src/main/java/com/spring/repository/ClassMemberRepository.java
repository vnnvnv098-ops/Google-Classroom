package com.spring.repository;

import java.util.List;

import com.spring.entity.ClassMemberEntity;

public interface ClassMemberRepository {

    public String saveMember(ClassMemberEntity entity);

    public ClassMemberEntity getByMemberId(String memberId);

    public ClassMemberEntity getByClassroomIdAndUserId(
            String classroomId, String userId);

    public List<ClassMemberEntity> getMembersByClassroomId(
            String classroomId);

    public List<ClassMemberEntity> getClassesByUserId(String userId);
    public ClassMemberEntity getActiveMemberByClassroomIdAndUserId(
            String classroomId, String userId);
    
  
    
    public List<ClassMemberEntity> getTeachersByClassroomId(String classroomId);

    public List<ClassMemberEntity> getStudentsByClassroomId(String classroomId);
    public List<ClassMemberEntity> getArchivedClassesByUserId(
            String userId);
}