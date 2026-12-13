
package com.spring.repository;

import com.spring.entity.PendingRegistrationEntity;

public interface PendingRegistrationRepository {

    public String save(PendingRegistrationEntity entity);

    public PendingRegistrationEntity getById(String pendingId);

    public PendingRegistrationEntity getByEmail(String email);

    public String delete(String pendingId);
}