package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.ClassMemberEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class ClassMemberRepositoryImpl implements ClassMemberRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveMember(ClassMemberEntity entity) {

        getSession().save(entity);

        return entity.getMemberId();
    }

    @Override
    public ClassMemberEntity getByMemberId(String memberId) {

        return getSession().get(ClassMemberEntity.class, memberId);
    }

    @Override
    public ClassMemberEntity getByClassroomIdAndUserId(
            String classroomId, String userId) {

        return getSession()
                .createQuery(
                        "from ClassMemberEntity m "
                      + "where m.classroom.classroomId = :classroomId "
                      + "and m.user.userId = :userId",
                        ClassMemberEntity.class)
                .setParameter("classroomId", classroomId)
                .setParameter("userId", userId)
                .uniqueResult();
    }

    @Override
    public List<ClassMemberEntity> getMembersByClassroomId(
            String classroomId) {

        return getSession()
                .createQuery(
                        "from ClassMemberEntity m "
                      + "where m.classroom.classroomId = :classroomId "
                      + "and m.status = 'ACTIVE'",
                        ClassMemberEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }
    @Override
    public List<ClassMemberEntity> getClassesByUserId(String userId) {

        return getSession()
                .createQuery(
                        "select m from ClassMemberEntity m "
                      + "join fetch m.classroom c "
                      + "join fetch c.user "
                      + "where m.user.userId = :userId "
                      + "and m.status = 'ACTIVE' "
                      + "and c.archived = false",
                        ClassMemberEntity.class)
                .setParameter("userId", userId)
                .getResultList();
    }

@Override
public ClassMemberEntity getActiveMemberByClassroomIdAndUserId(
        String classroomId, String userId) {

    return getSession()
            .createQuery(
                    "select m from ClassMemberEntity m "
                  + "join fetch m.classroom "
                  + "join fetch m.user "
                  + "where m.classroom.classroomId = :classroomId "
                  + "and m.user.userId = :userId "
                  + "and m.status = :status",
                    ClassMemberEntity.class)
            .setParameter("classroomId", classroomId)
            .setParameter("userId", userId)
            .setParameter("status", "ACTIVE")
            .uniqueResult();
}



@Override
public List<ClassMemberEntity> getTeachersByClassroomId(String classroomId) {

    return getSession()
        .createQuery(
            "select m from ClassMemberEntity m "
          + "join fetch m.user "
          + "where m.classroom.classroomId = :classroomId "
          + "and m.memberRole = :role "
          + "and m.status = :status "
          + "order by m.user.name asc",
            ClassMemberEntity.class)
        .setParameter("classroomId", classroomId)
        .setParameter("role", "TEACHER")
        .setParameter("status", "ACTIVE")
        .getResultList();
}

@Override
public List<ClassMemberEntity> getStudentsByClassroomId(String classroomId) {

    return getSession()
        .createQuery(
            "select m from ClassMemberEntity m "
          + "join fetch m.user "
          + "where m.classroom.classroomId = :classroomId "
          + "and m.memberRole = :role "
          + "and m.status = :status "
          + "order by m.user.name asc",
            ClassMemberEntity.class)
        .setParameter("classroomId", classroomId)
        .setParameter("role", "STUDENT")
        .setParameter("status", "ACTIVE")
        .getResultList();
}
@Override
public List<ClassMemberEntity> getArchivedClassesByUserId(
        String userId) {

    return getSession()
            .createQuery(
                    "select m from ClassMemberEntity m "
                  + "join fetch m.classroom c "
                  + "where m.user.userId = :userId "
                  + "and m.status = 'ACTIVE' "
                  + "and c.archived = true",
                    ClassMemberEntity.class)
            .setParameter("userId", userId)
            .getResultList();
}
}