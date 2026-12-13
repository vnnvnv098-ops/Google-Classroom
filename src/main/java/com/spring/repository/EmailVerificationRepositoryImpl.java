package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.EmailVerificationEntity;
import com.spring.entity.UserEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class EmailVerificationRepositoryImpl implements EmailVerificationRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveVerification(EmailVerificationEntity entity) {

        getSession().save(entity);

        return entity.getVerificationId();
    }

    @Override
    public EmailVerificationEntity getByVerificationId(String id) {

        EmailVerificationEntity obj =
                getSession().get(EmailVerificationEntity.class, id);

        if (obj == null) {
            throw new RuntimeException("No Verification Found");
        }

        return obj;
    }

    @Override
    public EmailVerificationEntity getLatestByUserIdAndPurpose(
            String userId, String purpose) {

        List<EmailVerificationEntity> list = getSession()
                .createQuery(
                        "from EmailVerificationEntity e "
                      + "where e.user.userId = :userId "
                      + "and e.purpose = :purpose "
                      + "order by e.createdAt desc",
                        EmailVerificationEntity.class)
                .setParameter("userId", userId)
                .setParameter("purpose", purpose)
                .setMaxResults(1)
                .getResultList();

        if (list.isEmpty()) {
            return null;
        }

        return list.get(0);
    }
    @Override
    public String updateVerification(EmailVerificationEntity entity) {

        EmailVerificationEntity verification =
                (EmailVerificationEntity) getSession().merge(entity);

        return verification.getVerificationId();
    }
    

@Override
public EmailVerificationEntity getLatestByPendingIdAndPurpose(
        String pendingId, String purpose) {

    List<EmailVerificationEntity> list = getSession()
            .createQuery(
                    "from EmailVerificationEntity e "
                  + "where e.pendingRegistration.pendingId = :pendingId "
                  + "and e.purpose = :purpose "
                  + "order by e.createdAt desc",
                    EmailVerificationEntity.class)
            .setParameter("pendingId", pendingId)
            .setParameter("purpose", purpose)
            .setMaxResults(1)
            .getResultList();

    if (list.isEmpty()) {
        return null;
    }

    return list.get(0);
}

@Override
public int movePendingVerificationsToUser(
        String pendingId, UserEntity user) {

    List<EmailVerificationEntity> list = getSession()
            .createQuery(
                    "from EmailVerificationEntity e "
                  + "where e.pendingRegistration.pendingId = :pendingId",
                    EmailVerificationEntity.class)
            .setParameter("pendingId", pendingId)
            .getResultList();

    for (EmailVerificationEntity verification : list) {
        verification.setUser(user);
        verification.setPendingRegistration(null);
    }

    return list.size();
}

}



