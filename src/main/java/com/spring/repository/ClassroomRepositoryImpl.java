package com.spring.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.ClassroomEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class ClassroomRepositoryImpl implements ClassroomRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveClassroom(ClassroomEntity entity) {

        getSession().save(entity);

        return entity.getClassroomId();
    }

    @Override
    public ClassroomEntity getByClassroomId(String classroomId) {

        ClassroomEntity obj = getSession()
                .get(ClassroomEntity.class, classroomId);

        return obj;
    }

    @Override
    public ClassroomEntity getByClassCode(String classCode) {

        ClassroomEntity obj = getSession()
                .createQuery(
                        "from ClassroomEntity c where c.classCode = :classCode",
                        ClassroomEntity.class)
                .setParameter("classCode", classCode)
                .uniqueResult();

        return obj;
    }
}