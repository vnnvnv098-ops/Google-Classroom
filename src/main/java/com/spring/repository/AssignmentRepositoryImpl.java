
package com.spring.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.AssignmentEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class AssignmentRepositoryImpl implements AssignmentRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveAssignment(AssignmentEntity entity) {

        getSession().save(entity);

        return entity.getAssignmentId();
    }

    @Override
    public AssignmentEntity getByAssignmentId(String assignmentId) {

        return getSession()
                .createQuery(
                        "select a from AssignmentEntity a "
                      + "join fetch a.classroom "
                      + "join fetch a.user "
                      + "left join fetch a.topic "
                      + "where a.assignmentId = :assignmentId "
                      + "and a.isDeleted = false",
                        AssignmentEntity.class)
                .setParameter("assignmentId", assignmentId)
                .uniqueResult();
    }
    @Override
    public List<AssignmentEntity> getAssignmentsByClassroomId(String classroomId) {

        return getSession()
                .createQuery(
                        "select a from AssignmentEntity a "
                      + "join fetch a.classroom "
                      + "join fetch a.user "
                      + "left join fetch a.topic "
                      + "where a.classroom.classroomId = :classroomId "
                      + "and a.isDeleted = false "
                      + "order by a.createdAt ASC",
                        AssignmentEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }
    @Override
    public void updateAssignment(AssignmentEntity entity) {

        getSession().update(entity);
    }

    @Override
    public void deleteAssignment(AssignmentEntity entity) {

        entity.setDeleted(true);

        getSession().update(entity);
    }

@Override
public List<AssignmentEntity> getUpcomingAssignmentsByClassroomId(
        String classroomId, LocalDateTime currentDateTime) {

    return getSession()
            .createQuery(
                    "select a from AssignmentEntity a "
                  + "where a.classroom.classroomId = :classroomId "
                  + "and a.dueDate > :currentDateTime "
                  + "and a.isArchived = false "
                  + "and a.isDeleted = false "
                  + "order by a.dueDate ASC",
                    AssignmentEntity.class)
            .setParameter("classroomId", classroomId)
            .setParameter("currentDateTime", currentDateTime)
            .getResultList();
}
@Override
public List<AssignmentEntity> getStudentAssignmentsByClassroomId(
        String classroomId) {

    return getSession()
            .createQuery(
                    "select a from AssignmentEntity a "
                  + "join fetch a.classroom "
                  + "join fetch a.user "
                  + "left join fetch a.topic "
                  + "where a.classroom.classroomId = :classroomId "
                  + "and a.isArchived = false "
                  + "and a.isDeleted = false "
                  + "order by a.dueDate ASC",
                    AssignmentEntity.class)
            .setParameter("classroomId", classroomId)
            .getResultList();
}
}
