
package com.spring.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dto.ClassInvitationDTO;
import com.spring.entity.ClassInvitationEntity;
import com.spring.entity.ClassMemberEntity;
import com.spring.entity.UserEntity;
import com.spring.mapper.ClassInvitationMapper;
import com.spring.repository.ClassInvitationRepository;
import com.spring.repository.ClassMemberRepository;
import com.spring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ClassInvitationServiceImpl
        implements ClassInvitationService {

    private final ClassInvitationRepository invitationRepository;
    private final ClassMemberRepository memberRepository;
    private final UserRepository userRepository;
    
    private final EmailService emailService;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    // CREATE INVITATION
    @Override
    @Transactional
    public String createInvitation(
            String classroomId,
            String inviterId,
            String invitedEmail,
            String invitationRole) {

        if (invitedEmail == null || invitedEmail.trim().isEmpty()) {
            throw new RuntimeException(
                    "Please enter an email address");
        }

        invitedEmail = invitedEmail.trim().toLowerCase();

        if (!EMAIL_PATTERN.matcher(invitedEmail).matches()) {
            throw new RuntimeException("Invalid email address");
        }

        if (!"STUDENT".equals(invitationRole)
                && !"TEACHER".equals(invitationRole)) {
            throw new RuntimeException("Invalid invitation role");
        }

        UserEntity inviter = userRepository.getByUserId(inviterId);

        if (inviter == null) {
            throw new RuntimeException("User not found");
        }

        ClassMemberEntity inviterMember =
                memberRepository.getActiveMemberByClassroomIdAndUserId(
                        classroomId, inviterId);

        if (inviterMember == null
                || !"TEACHER".equals(inviterMember.getMemberRole())) {

            throw new RuntimeException(
                    "Only classroom teachers can invite people");
        }

        if ("TEACHER".equals(invitationRole)) {

            String ownerId = inviterMember.getClassroom()
                    .getUser().getUserId();

            if (!ownerId.equals(inviterId)) {
                throw new RuntimeException(
                        "Only the classroom owner can invite another teacher");
            }
        }

        if (inviter.getEmail().equalsIgnoreCase(invitedEmail)) {
            throw new RuntimeException(
                    "You cannot invite yourself");
        }

        ClassInvitationEntity existingInvitation =
                invitationRepository.getPendingInvitationByEmailAndClassroomId(
                        invitedEmail, classroomId);

        if (existingInvitation != null) {
            throw new RuntimeException(
                    "An invitation has already been sent to this email");
        }

        ClassInvitationEntity invitation =
                new ClassInvitationEntity();

        invitation.setInvitationId(UUID.randomUUID().toString());
        invitation.setInvitedEmail(invitedEmail);
        invitation.setInvitationRole(invitationRole);
        invitation.setInvitationCode(UUID.randomUUID().toString());
        invitation.setStatus("PENDING");

        invitation.setCreatedAt(LocalDateTime.now());
        invitation.setExpiresAt(LocalDateTime.now().plusDays(7));

        invitation.setClassroom(inviterMember.getClassroom());
        invitation.setUser(inviter);

        invitationRepository.saveInvitation(invitation);

        // Return invitation code for sharing the invitation link
        return invitation.getInvitationCode();
    }

    // GET INVITATION DETAILS
    @Override
    @Transactional(readOnly = true)
    public ClassInvitationDTO getInvitationByCode(
            String invitationCode) {

        if (invitationCode == null || invitationCode.trim().isEmpty()) {
            throw new RuntimeException("Invalid invitation link");
        }

        ClassInvitationEntity invitation =
                invitationRepository.getByInvitationCode(
                        invitationCode);

        if (invitation == null) {
            throw new RuntimeException("Invitation not found");
        }

        return ClassInvitationMapper.toDTO(invitation);
    }

    // ACCEPT INVITATION
    @Override
    @Transactional
    public String acceptInvitation(
            String invitationCode,
            String userId) {

        ClassInvitationEntity invitation =
                invitationRepository.getByInvitationCode(
                        invitationCode);

        if (invitation == null) {
            throw new RuntimeException("Invitation not found");
        }

        if (!"PENDING".equals(invitation.getStatus())) {
            throw new RuntimeException(
                    "This invitation is no longer available");
        }

        if (invitation.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException(
                    "This invitation has expired");
        }

        UserEntity user = userRepository.getByUserId(userId);

        if (!user.getEmail().equalsIgnoreCase(
                invitation.getInvitedEmail())) {

            throw new RuntimeException(
                    "Your account email does not match the invited email");
        }

        // Check existing membership
        ClassMemberEntity existingMember =
                memberRepository.getByClassroomIdAndUserId(
                        invitation.getClassroom().getClassroomId(),
                        userId);

        if (existingMember != null) {

            if ("ACTIVE".equals(existingMember.getStatus())) {
                throw new RuntimeException(
                        "You are already a member of this classroom");
            }

            // Reactivate an existing inactive membership
            existingMember.setStatus("ACTIVE");
            existingMember.setMemberRole(
                    invitation.getInvitationRole());
            existingMember.setJoinedAt(LocalDateTime.now());

        } else {

            // Create new classroom membership
            ClassMemberEntity member =
                    new ClassMemberEntity();

            member.setMemberId(UUID.randomUUID().toString());
            member.setMemberRole(invitation.getInvitationRole());
            member.setJoinedAt(LocalDateTime.now());
            member.setStatus("ACTIVE");

            member.setClassroom(invitation.getClassroom());
            member.setUser(user);

            memberRepository.saveMember(member);
        }

        // Mark invitation as accepted
        invitation.setStatus("ACCEPTED");

        return invitation.getClassroom().getClassroomId();
    }
    @Override
    @Transactional(readOnly = true)
    public List<ClassInvitationDTO> getPendingInvitationsByEmail(String email) {

        List<ClassInvitationEntity> invitations =
                invitationRepository.getPendingInvitationsByEmail(email);

        List<ClassInvitationDTO> invitationDTOs = new ArrayList<>();

        for (ClassInvitationEntity invitation : invitations) {

            invitationDTOs.add(
                    ClassInvitationMapper.toDTO(invitation)
            );
        }

        return invitationDTOs;
    }
    @Override
    @Transactional
    public String declineInvitation(String invitationCode, String userId) {

        ClassInvitationEntity invitation =
                invitationRepository.getByInvitationCode(invitationCode);

        if (invitation == null) {
            throw new RuntimeException("Invitation not found.");
        }

        if (!"PENDING".equals(invitation.getStatus())) {
            throw new RuntimeException("Invitation is no longer pending.");
        }

        if (invitation.getExpiresAt().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Invitation has expired.");
        }

        UserEntity user = userRepository.getByUserId(userId);

        if (!user.getEmail().equalsIgnoreCase(invitation.getInvitedEmail())) {
            throw new RuntimeException("This invitation is not for your account.");
        }

        invitation.setStatus("DECLINED");

        return invitation.getInvitationId();
    }
 // SEND INVITATION EMAIL
    @Override
    @Transactional(readOnly = true)
    public void sendInvitationEmail(
            String invitationCode,
            String invitationLink) {

        ClassInvitationEntity invitation =
                invitationRepository.getByInvitationCode(invitationCode);

        if (invitation == null) {
            throw new RuntimeException("Invitation not found");
        }

        emailService.sendInvitation(
                invitation.getInvitedEmail(),
                invitation.getClassroom().getName(),
                invitation.getUser().getName(),
                invitation.getInvitationRole(),
                invitationLink
        );
    }
}
