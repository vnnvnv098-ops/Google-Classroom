
package com.spring.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;
import com.spring.entity.EmailVerificationEntity;
import com.spring.repository.EmailVerificationRepository;

import org.hibernate.SessionFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.UserDTO;
import com.spring.entity.PendingRegistrationEntity;
import com.spring.entity.RoleEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.UserMapper;
import com.spring.repository.UserRepository;
import com.spring.repository.PendingRegistrationRepository;

import lombok.RequiredArgsConstructor;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final PendingRegistrationRepository pendingRepo;
    private final SessionFactory factory;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailVerificationService emailVerificationService;
    private final EmailVerificationRepository verificationRepo;


@Transactional
@Override
public String register(UserDTO dto) {

    // 1. Collect all validation errors
    Map<String, String> errors = new LinkedHashMap<>();

    String name = dto.getName() == null ? "" : dto.getName().trim();
    String email = dto.getEmail() == null ? "" : dto.getEmail().trim();
    String password = dto.getPassword() == null ? "" : dto.getPassword();

    // 2. Validate Name
    if (name.isEmpty()) {
        errors.put("nameError", "Name is required.");
    } else if (name.length() > 45) {
        errors.put("nameError", "Name must not exceed 45 characters.");
    }

    // 3. Validate Email
    if (email.isEmpty()) {
        errors.put("emailError", "Email is required.");
    } else if (email.length() > 254) {
        errors.put("emailError", "Email must not exceed 254 characters.");
    } else if (!email.matches(
            "^[A-Za-z0-9!#$%&'*+/=?^_`{|}~.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) {
        errors.put("emailError", "Please enter a valid email address.");
    } else if (userRepo.getByEmail(email) != null) {
        errors.put("emailError", "This email is already registered.");
    }

    // 4. Validate Password
    if (password.isEmpty()) {
        errors.put("passwordError", "Password is required.");
    } else if (password.length() < 8) {
        errors.put("passwordError", "Password must be at least 8 characters.");
    } else if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
        errors.put("passwordError", "Password must not exceed 72 bytes.");
    }

    // 5. Return all validation errors together
    if (!errors.isEmpty()) {
        throw new RegisterValidationException(errors);
    }

    // 6. Continue existing registration flow
    dto.setName(name);
    dto.setEmail(email);

    LocalDateTime now = LocalDateTime.now();

    PendingRegistrationEntity pending =
            pendingRepo.getByEmail(email);

    if (pending != null) {

        if (pending.getExpiresAt().isAfter(now)) {
            throw new RuntimeException(
                    "Registration already pending. Please verify your email.");
        }

        pending.setName(name);
        pending.setPassword(passwordEncoder.encode(password));
        pending.setCreatedAt(now);
        pending.setExpiresAt(now.plusMinutes(5));

        factory.getCurrentSession().merge(pending);

    } else {

        pending = new PendingRegistrationEntity();

        pending.setPendingId(UUID.randomUUID().toString());
        pending.setName(name);
        pending.setEmail(email);
        pending.setPassword(passwordEncoder.encode(password));
        pending.setCreatedAt(now);
        pending.setExpiresAt(now.plusMinutes(5));

        pendingRepo.save(pending);
    }

    // 7. Generate and send OTP
    emailVerificationService.generateAndSendPendingOTP(
            pending.getPendingId(), "REGISTER");

    return pending.getPendingId();
}

    @Transactional(readOnly = true)
    @Override
    public UserDTO login(String email, String password) {

        // 1. Validate email
        if (email == null || email.trim().isEmpty()) {
            throw new RuntimeException("Email is required.");
        }

        email = email.trim();

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new RuntimeException("Please enter a valid email address.");
        }

        // 2. Validate password
        if (password == null || password.isEmpty()) {
            throw new RuntimeException("Password is required.");
        }

        // 3. Find user by email
        UserEntity entity = userRepo.getByEmail(email);

        if (entity == null) {
            throw new RuntimeException("Email not found.");
        }

        // 4. Check password
        if (!passwordEncoder.matches(password, entity.getPassword())) {
            throw new RuntimeException("Incorrect password.");
        }

        // 5. Check email verification
        if (!entity.isVerified()) {
            throw new RuntimeException("Please verify your email first.");
        }

        // 6. Convert Entity to DTO
        return UserMapper.toUserDTO(entity);
    }
@Transactional
@Override
public boolean verifyAndCompleteRegistration(
        String pendingId, String otp) {

    // 1. Find pending registration
    PendingRegistrationEntity pending =
            pendingRepo.getById(pendingId);

    if (pending == null) {
        return false;
    }

    // 2. Check pending registration expiration
    if (pending.getExpiresAt().isBefore(LocalDateTime.now())) {
        return false;
    }

    // 3. Verify OTP
    boolean verified = emailVerificationService.verifyPendingOTP(
            pendingId, "REGISTER", otp);

    if (!verified) {
        return false;
    }

    // 4. Find latest verification record
    EmailVerificationEntity verification =
            verificationRepo.getLatestByPendingIdAndPurpose(
                    pendingId, "REGISTER");

    if (verification == null) {
        throw new RuntimeException("Verification Record Not Found");
    }

    // 5. Find default role
    RoleEntity role = factory.getCurrentSession()
            .createQuery(
                    "from RoleEntity r where r.roleName = :roleName",
                    RoleEntity.class)
            .setParameter("roleName", "USER")
            .uniqueResult();

    if (role == null) {
        throw new RuntimeException("Default Role Not Found");
    }

    // 6. Create verified user
    UserEntity user = new UserEntity();

    user.setUserId(UUID.randomUUID().toString());
    user.setName(pending.getName());
    user.setEmail(pending.getEmail());
    user.setPassword(pending.getPassword());
    user.setCreatedAt(LocalDateTime.now());
    user.setVerified(true);
    user.setRole(role);

 // 7. Save user into users table
    userRepo.saveUser(user);

    // 8. Move all verification records to the new user
    verificationRepo.movePendingVerificationsToUser(
            pendingId, user);

    // 9. Apply database changes
    factory.getCurrentSession().flush();

    // 10. Delete pending registration
    pendingRepo.delete(pendingId);

    return true;

    
}

@Override
@Transactional(readOnly = true)
public LocalDateTime getPendingRegistrationExpiry(String pendingId) {

    PendingRegistrationEntity pending =
            pendingRepo.getById(pendingId);

    if (pending == null) {
        return null;
    }

    return pending.getExpiresAt();
}
@Transactional
@Override
public String sendPasswordResetOTP(String email) {

    // 1. Find user by email
    UserEntity user = userRepo.getByEmail(email);

    // 2. Do not reveal whether the email exists
    if (user == null || !user.isVerified()) {
        return "If your account exists, an OTP has been sent to your email.";
    }

    // 3. Generate and send RESET_PASSWORD OTP
    emailVerificationService.generateAndSendOTP(
            user.getUserId(),
            "RESET_PASSWORD"
    );

    return "If your account exists, an OTP has been sent to your email.";
}
@Transactional
@Override
public String verifyPasswordResetOTP(String email, String otp) {

    // 1. Find user by email
    UserEntity user = userRepo.getByEmail(email);

    if (user == null || !user.isVerified()) {
        return null;
    }

    // 2. Verify RESET_PASSWORD OTP
    boolean verified = emailVerificationService.verifyOTP(
            user.getUserId(),
            "RESET_PASSWORD",
            otp
    );

    if (!verified) {
        return null;
    }

    // 3. Return user ID after successful verification
    return user.getUserId();
}

@Transactional
@Override
public boolean resetPassword(String userId, String newPassword) {

    // 1. Find user
    UserEntity user = userRepo.getByUserId(userId);

    if (user == null) {
        return false;
    }

    // 2. Encode new password
    String encodedPassword = passwordEncoder.encode(newPassword);

    // 3. Update password
    user.setPassword(encodedPassword);

    // 4. Hibernate automatically updates managed entity
    return true;
}
}