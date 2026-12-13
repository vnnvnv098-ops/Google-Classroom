
package com.spring.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.PendingRegistrationEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class PendingRegistrationRepositoryImpl
        implements PendingRegistrationRepository {

    private final SessionFactory factory;

    private Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String save(PendingRegistrationEntity entity) {

        getSession().save(entity);

        return entity.getPendingId();
    }

    @Override
    public PendingRegistrationEntity getById(String pendingId) {

        return getSession().get(
                PendingRegistrationEntity.class, pendingId);
    }
    @Override
    public PendingRegistrationEntity getByEmail(String email) {

        return getSession()
                .createQuery(
                        "from PendingRegistrationEntity p "
                      + "where p.email = :email",
                        PendingRegistrationEntity.class)
                .setParameter("email", email)
                .uniqueResult();
    }
    @Override
    public String delete(String pendingId) {

        PendingRegistrationEntity entity = getById(pendingId);

        if (entity != null) {
            getSession().delete(entity);
            return pendingId;
        }

        return null;
    }
}