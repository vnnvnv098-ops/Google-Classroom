
package com.spring.service;

import java.util.List;

import com.spring.dto.ClassInvitationDTO;

public interface ClassInvitationService {

    String createInvitation(
            String classroomId,
            String inviterId,
            String invitedEmail,
            String invitationRole);

    ClassInvitationDTO getInvitationByCode(
            String invitationCode);

    String acceptInvitation(
            String invitationCode,
            String userId);
    
    List<ClassInvitationDTO> getPendingInvitationsByEmail(String email);
    String declineInvitation(String invitationCode, String userId);
    
    public void sendInvitationEmail(
            String invitationCode,
            String invitationLink);
}
