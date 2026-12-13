package com.spring.entity;

import java.io.Serializable;
import java.util.Objects;

public class NotificationRecipientId implements Serializable {

    private String userId;
    private String notificationId;
    private String recipientId;

    public NotificationRecipientId() {
    }

    public NotificationRecipientId(String userId, String notificationId,
                                   String recipientId) {
        this.userId = userId;
        this.notificationId = notificationId;
        this.recipientId = recipientId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof NotificationRecipientId)) return false;

        NotificationRecipientId that = (NotificationRecipientId) obj;

        return Objects.equals(userId, that.userId)
                && Objects.equals(notificationId, that.notificationId)
                && Objects.equals(recipientId, that.recipientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, notificationId, recipientId);
    }
}