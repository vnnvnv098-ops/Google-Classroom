package com.spring.service;
import java.util.List;

import com.spring.dto.ClassMemberDTO;
import com.spring.entity.ClassMemberEntity;
public interface ClassMemberService {

    public String joinClass(String classCode, String userId);

    public List<ClassMemberEntity> getClassesByUserId(String userId);
    
    public ClassMemberEntity getActiveMemberByClassroomIdAndUserId(
            String classroomId, String userId);
    
    public List<ClassMemberDTO> getTeachersByClassroomId(String classroomId);

    public List<ClassMemberDTO> getStudentsByClassroomId(String classroomId);
    
    public List<ClassMemberEntity> getArchivedClassesByUserId(
            String userId);
}