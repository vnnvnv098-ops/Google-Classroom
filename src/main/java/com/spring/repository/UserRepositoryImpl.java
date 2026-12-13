package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.UserEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class UserRepositoryImpl implements UserRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveUser(UserEntity entity) {
        getSession().save(entity);
        return entity.getUserId();
    }

    @Override
    public UserEntity getByUserId(String userId) {

        UserEntity entity = getSession().get(UserEntity.class, userId);

        if (entity == null) {
            throw new RuntimeException("No User Found");
        }

        return entity;
    }

    @Override
    public UserEntity getByEmail(String email) {

        List<UserEntity> list = getSession()
                .createQuery(
                    "from UserEntity u where u.email = :email",
                    UserEntity.class)
                .setParameter("email", email)
                .getResultList();

        if (list.isEmpty()) {
            return null;
        }

        return list.get(0);
    }
}