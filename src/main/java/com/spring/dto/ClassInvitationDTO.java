
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassInvitationDTO {

    private String invitationId;
    private String invitedEmail;
    private String invitationRole;
    private String invitationCode;
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

    private String classroomId;
    private String classroomName;

    private String inviterId;
    private String inviterName;
}
