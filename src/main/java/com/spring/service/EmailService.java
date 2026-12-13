package com.spring.service;

public interface EmailService {

    public void sendOTP(String toEmail, String otp);

    public void sendInvitation(
            String toEmail,
            String classroomName,
            String inviterName,
            String invitationRole,
            String invitationLink
    );
}