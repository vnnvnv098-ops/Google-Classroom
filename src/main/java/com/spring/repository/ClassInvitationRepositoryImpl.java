package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.ClassInvitationEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class ClassInvitationRepositoryImpl implements ClassInvitationRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveInvitation(ClassInvitationEntity invitation) {
        getSession().save(invitation);
        return invitation.getInvitationId();
    }

    @Override
    public ClassInvitationEntity getByInvitationId(String invitationId) {
        return getSession().get(ClassInvitationEntity.class, invitationId);
    }

    @Override
    public ClassInvitationEntity getByInvitationCode(String invitationCode) {

        return getSession()
            .createQuery(
                "select i from ClassInvitationEntity i "
              + "join fetch i.classroom "
              + "join fetch i.user "
              + "where i.invitationCode = :code",
                ClassInvitationEntity.class)
            .setParameter("code", invitationCode)
            .uniqueResult();
    }

    @Override
    public ClassInvitationEntity getPendingInvitationByEmailAndClassroomId(
            String email, String classroomId) {

        return getSession()
            .createQuery(
                "select i from ClassInvitationEntity i "
              + "where lower(i.invitedEmail) = lower(:email) "
              + "and i.classroom.classroomId = :classroomId "
              + "and i.status = :status",
                ClassInvitationEntity.class)
            .setParameter("email", email)
            .setParameter("classroomId", classroomId)
            .setParameter("status", "PENDING")
            .uniqueResult();
    }
    @Override
    public List<ClassInvitationEntity> getPendingInvitationsByEmail(String email) {

        return getSession()
                .createQuery(
                    "select i from ClassInvitationEntity i "
                    + "join fetch i.classroom "
                    + "join fetch i.user "
                    + "where lower(i.invitedEmail) = lower(:email) "
                    + "and i.status = :status "
                    + "and i.expiresAt > :now "
                    + "order by i.createdAt desc",
                    ClassInvitationEntity.class)
                .setParameter("email", email)
                .setParameter("status", "PENDING")
                .setParameter("now", java.time.LocalDateTime.now())
                .getResultList();
    }
}