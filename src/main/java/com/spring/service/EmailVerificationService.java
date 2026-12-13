package com.spring.service;

import com.spring.dto.EmailVerificationDTO;

public interface EmailVerificationService {

    public String saveVerification(EmailVerificationDTO dto);

    public EmailVerificationDTO getByVerificationId(String id);

    public EmailVerificationDTO getLatestByUserIdAndPurpose(
            String userId, String purpose);

    public String updateVerification(EmailVerificationDTO dto);
    public boolean verifyOTP(String userId, String purpose, String otp);
    public String generateAndSendOTP(String userId, String purpose);
    
    public EmailVerificationDTO getLatestByPendingIdAndPurpose(
            String pendingId, String purpose);

    public boolean verifyPendingOTP(
            String pendingId, String purpose, String otp);

    public String generateAndSendPendingOTP(
            String pendingId, String purpose);
    
    
}