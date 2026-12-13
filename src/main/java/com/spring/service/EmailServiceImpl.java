package com.spring.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendOTP(String toEmail, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Email Verification OTP");
        message.setText(
            "Your OTP is: " + otp
            + "\n\nThis OTP will expire in 5 minutes."
        );

        mailSender.send(message);
    }
    @Override
    public void sendInvitation(
            String toEmail,
            String classroomName,
            String inviterName,
            String invitationRole,
            String invitationLink) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "You are invited to join " + classroomName
        );

        message.setText(
                "Hello,\n\n"
                + inviterName + " has invited you to join the classroom: "
                + classroomName + ".\n\n"
                + "Invitation Role: " + invitationRole + "\n\n"
                + "Click the link below to accept your invitation:\n"
                + invitationLink + "\n\n"
                + "Please login using the email address that received this invitation.\n\n"
                + "Best Regards,\n"
                + "Google Classroom Team"
        );

        mailSender.send(message);
    }
}