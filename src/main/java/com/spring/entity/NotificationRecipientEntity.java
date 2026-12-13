package com.spring.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "notification_recipients")
@IdClass(NotificationRecipientId.class)
public class NotificationRecipientEntity {

    @Id
    @Column(name = "users_id", length = 36, nullable = false)
    private String userId;

    @Id
    @Column(name = "notifications_id", length = 36, nullable = false)
    private String notificationId;

    @Id
    @Column(name = "recipient_id", length = 36, nullable = false)
    private String recipientId;

    @Column(name = "is_read", nullable = false, insertable = false)
    private boolean isRead;

    @Column(name = "read_at")
    private LocalDateTime readAt;

    @Column(name = "email_sent", nullable = false, insertable = false)
    private boolean emailSent;

    @Column(name = "email_sent_at")
    private LocalDateTime emailSentAt;

    @Column(name = "created_at", nullable = false,
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id", referencedColumnName = "user_id",
                insertable = false, updatable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "notifications_id",
                referencedColumnName = "notification_id",
                insertable = false, updatable = false)
    private NotificationEntity notification;
}