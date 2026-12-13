
package com.spring.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
    name = "class_invitations",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "invitation_code_UNIQUE",
            columnNames = "invitation_code"
        )
    }
)
public class ClassInvitationEntity {

    @Id
    @Column(name = "invitation_id", length = 36, nullable = false)
    private String invitationId;

    @Column(name = "invited_email", length = 150, nullable = false)
    private String invitedEmail;

    @Column(name = "invitation_role", length = 20, nullable = false)
    private String invitationRole;

    @Column(name = "invitation_code", length = 100, nullable = false, unique = true)
    private String invitationCode;

    @Column(name = "status", length = 45, nullable = false)
    private String status;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classrooms_id", nullable = false)
    private ClassroomEntity classroom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id", nullable = false)
    private UserEntity user;
}
