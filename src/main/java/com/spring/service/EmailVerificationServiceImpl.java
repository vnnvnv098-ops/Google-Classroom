
package com.spring.service;

import java.time.LocalDateTime;
import com.spring.entity.PendingRegistrationEntity;
import com.spring.repository.PendingRegistrationRepository;
import java.security.SecureRandom;
import com.spring.service.EmailService;
import java.util.UUID;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.EmailVerificationDTO;
import com.spring.entity.EmailVerificationEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.EmailVerificationMapper;
import com.spring.repository.EmailVerificationRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EmailVerificationServiceImpl implements EmailVerificationService {

    private final EmailVerificationRepository verificationRepo;
    private final PendingRegistrationRepository pendingRepo;
    private final SessionFactory factory;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private static final SecureRandom random = new SecureRandom();

    @Transactional
    @Override
    public String saveVerification(EmailVerificationDTO dto) {

        Session session = factory.getCurrentSession();

        UserEntity user = session.get(UserEntity.class, dto.getUserId());

        if (user == null) {
            throw new RuntimeException("No User Found");
        }

        EmailVerificationEntity entity =
                EmailVerificationMapper.toEmailVerificationEntity(dto);

        entity.setVerificationId(UUID.randomUUID().toString());
        entity.setOtpHash(passwordEncoder.encode(dto.getOtp()));
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        entity.setUsed(false);
        entity.setUser(user);

        return verificationRepo.saveVerification(entity);
    }

    @Transactional(readOnly = true)
    @Override
    public EmailVerificationDTO getByVerificationId(String id) {

        return EmailVerificationMapper.toEmailVerificationDTO(
                verificationRepo.getByVerificationId(id));
    }

    @Transactional(readOnly = true)
    @Override
    public EmailVerificationDTO getLatestByUserIdAndPurpose(
            String userId, String purpose) {

        EmailVerificationEntity entity =
                verificationRepo.getLatestByUserIdAndPurpose(userId, purpose);

        if (entity == null) {
            return null;
        }

        return EmailVerificationMapper.toEmailVerificationDTO(entity);
    }

    @Transactional
    @Override
    public String updateVerification(EmailVerificationDTO dto) {

        EmailVerificationEntity entity =
                verificationRepo.getByVerificationId(dto.getVerificationId());

        entity.setUsed(dto.isUsed());

        return verificationRepo.updateVerification(entity);
    }
    @Transactional
    @Override
    public boolean verifyOTP(String userId, String purpose, String otp) {

        EmailVerificationEntity entity =
                verificationRepo.getLatestByUserIdAndPurpose(userId, purpose);

        if (entity == null) {
            return false;
        }

        // Check OTP already used
        if (entity.isUsed()) {
            return false;
        }

        // Check OTP expiration
        if (entity.getExpiresAt().isBefore(LocalDateTime.now())) {
            return false;
        }

        // Check OTP match
        if (!passwordEncoder.matches(otp, entity.getOtpHash())) {
            return false;
        }

     // Mark OTP as used
        entity.setUsed(true);

        verificationRepo.updateVerification(entity);

        // Update user verification status
        if ("REGISTER".equals(purpose)) {

            UserEntity user = factory.getCurrentSession()
                    .get(UserEntity.class, userId);

            if (user == null) {
                throw new RuntimeException("No User Found");
            }

            user.setVerified(true);
        }

        return true;
    }
    
    @Transactional
    @Override
    public String generateAndSendOTP(String userId, String purpose) {

        // Get User
        UserEntity user = factory.getCurrentSession()
                .get(UserEntity.class, userId);

        if (user == null) {
            throw new RuntimeException("No User Found");
        }

        // Generate 6-digit OTP
        String otp = String.format("%06d", random.nextInt(1000000));

        // Prepare Verification DTO
        EmailVerificationDTO dto = new EmailVerificationDTO();

        dto.setUserId(userId);
        dto.setOtp(otp);
        dto.setPurpose(purpose);

        // Save OTP into Database
        String verificationId = saveVerification(dto);

        // Send OTP to User Email
        emailService.sendOTP(user.getEmail(), otp);

        return verificationId;
    }
    

    // Get latest OTP by Pending Registration ID
    @Transactional(readOnly = true)
    @Override
    public EmailVerificationDTO getLatestByPendingIdAndPurpose(
            String pendingId, String purpose) {

        EmailVerificationEntity entity =
                verificationRepo.getLatestByPendingIdAndPurpose(
                        pendingId, purpose);

        if (entity == null) {
            return null;
        }

        return EmailVerificationMapper.toEmailVerificationDTO(entity);
    }

    // Generate and Send OTP for Pending Registration
    @Transactional
    @Override
    public String generateAndSendPendingOTP(
            String pendingId, String purpose) {

        PendingRegistrationEntity pending =
                pendingRepo.getById(pendingId);

        if (pending == null) {
            throw new RuntimeException(
                    "Pending Registration Not Found");
        }

        // Generate 6-digit OTP
        String otp = String.format(
                "%06d", random.nextInt(1000000));

        // Create Verification Entity
        EmailVerificationEntity entity =
                new EmailVerificationEntity();

        entity.setVerificationId(UUID.randomUUID().toString());
        entity.setOtpHash(passwordEncoder.encode(otp));
        entity.setPurpose(purpose);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        entity.setUsed(false);
        entity.setPendingRegistration(pending);

        // Save OTP
        verificationRepo.saveVerification(entity);

        // Send OTP to Pending Email
        emailService.sendOTP(pending.getEmail(), otp);

        return entity.getVerificationId();
    }

    // Verify Pending Registration OTP
    @Transactional
    @Override
    public boolean verifyPendingOTP(
            String pendingId, String purpose, String otp) {

        EmailVerificationEntity entity =
                verificationRepo.getLatestByPendingIdAndPurpose(
                        pendingId, purpose);

        if (entity == null) {
            return false;
        }

        // Check OTP already used
        if (entity.isUsed()) {
            return false;
        }

        // Check OTP expiration
        if (entity.getExpiresAt().isBefore(LocalDateTime.now())) {
            return false;
        }

        // Check OTP match
        if (!passwordEncoder.matches(otp, entity.getOtpHash())) {
            return false;
        }

        // Mark OTP as used
        entity.setUsed(true);

        verificationRepo.updateVerification(entity);

        return true;
    }
}
