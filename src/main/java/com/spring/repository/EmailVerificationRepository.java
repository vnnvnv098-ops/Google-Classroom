package com.spring.repository;

import com.spring.entity.EmailVerificationEntity;
import com.spring.entity.UserEntity;

public interface EmailVerificationRepository {

    public String saveVerification(EmailVerificationEntity entity);

    public EmailVerificationEntity getByVerificationId(String id);

    public EmailVerificationEntity getLatestByUserIdAndPurpose(
            String userId, String purpose);

    public String updateVerification(EmailVerificationEntity entity);
    
    public EmailVerificationEntity getLatestByPendingIdAndPurpose(
            String pendingId, String purpose);
    
    public int movePendingVerificationsToUser(
            String pendingId, UserEntity user);
}