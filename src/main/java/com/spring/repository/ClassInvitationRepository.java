package com.spring.repository;

import java.util.List;

import com.spring.entity.ClassInvitationEntity;

public interface ClassInvitationRepository {

    String saveInvitation(ClassInvitationEntity invitation);

    ClassInvitationEntity getByInvitationId(String invitationId);

    ClassInvitationEntity getByInvitationCode(String invitationCode);

    ClassInvitationEntity getPendingInvitationByEmailAndClassroomId(
            String email, String classroomId);
    
    List<ClassInvitationEntity> getPendingInvitationsByEmail(String email);
}