
package com.spring.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuizEntity;
import com.spring.entity.QuizAttemptEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuizRepositoryImpl implements QuizRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    // Save Quiz
    @Override
    public String saveQuiz(QuizEntity entity) {

        getSession().save(entity);

        return entity.getQuizId();
    }

    // Get Quiz By ID
    @Override
    public QuizEntity getByQuizId(String quizId) {

        return getSession()
                .createQuery(
                        "select q from QuizEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.quizId = :quizId "
                      + "and q.isDeleted = false",
                        QuizEntity.class)
                .setParameter("quizId", quizId)
                .uniqueResult();
    }

    // Get Quizzes By Classroom ID
    @Override
    public List<QuizEntity> getQuizzesByClassroomId(
            String classroomId) {

        return getSession()
                .createQuery(
                        "select q from QuizEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and q.isDeleted = false "
                      + "order by q.createdAt ASC",
                        QuizEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }

    // Update Quiz
    @Override
    public void updateQuiz(QuizEntity entity) {

        getSession().update(entity);
    }

    // Delete Quiz (Soft Delete)
    @Override
    public void deleteQuiz(QuizEntity entity) {

        entity.setDeleted(true);

        getSession().update(entity);
    }

    // Get Student Quizzes By Classroom ID
    @Override
    public List<QuizEntity> getStudentQuizzesByClassroomId(
            String classroomId) {

        return getSession()
                .createQuery(
                        "select q from QuizEntity q "
                      + "join fetch q.classroom "
                      + "join fetch q.user "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and q.isArchived = false "
                      + "and q.isDeleted = false "
                      + "order by q.dueDate ASC",
                        QuizEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }

    // Get Available Quizzes
    @Override
    public List<QuizEntity> getAvailableQuizzesByClassroomId(
            String classroomId,
            LocalDateTime currentDateTime) {

        return getSession()
                .createQuery(
                        "select q from QuizEntity q "
                      + "where q.classroom.classroomId = :classroomId "
                      + "and (q.dueDate is null "
                      + "or q.dueDate > :currentDateTime) "
                      + "and q.isArchived = false "
                      + "and q.isDeleted = false "
                      + "order by q.dueDate ASC",
                        QuizEntity.class)
                .setParameter("classroomId", classroomId)
                .setParameter("currentDateTime", currentDateTime)
                .getResultList();
    }

    // Save Quiz Attempt
    @Override
    public String saveQuizAttempt(QuizAttemptEntity entity) {

        getSession().save(entity);

        return entity.getAttemptId();
    }

    // Get Student Attempt By Quiz ID And User ID
    @Override
    public QuizAttemptEntity getQuizAttemptByQuizIdAndUserId(
            String quizId,
            String userId) {

        return getSession()
                .createQuery(
                        "select a from QuizAttemptEntity a "
                      + "join fetch a.quiz "
                      + "join fetch a.user "
                      + "where a.quiz.quizId = :quizId "
                      + "and a.user.userId = :userId",
                        QuizAttemptEntity.class)
                .setParameter("quizId", quizId)
                .setParameter("userId", userId)
                .uniqueResult();
    }

    // Get All Attempts By Quiz ID
    @Override
    public List<QuizAttemptEntity> getQuizAttemptsByQuizId(
            String quizId) {

        return getSession()
                .createQuery(
                        "select a from QuizAttemptEntity a "
                      + "join fetch a.user "
                      + "join fetch a.quiz "
                      + "where a.quiz.quizId = :quizId "
                      + "order by a.attemptNumber ASC",
                        QuizAttemptEntity.class)
                .setParameter("quizId", quizId)
                .getResultList();
    }

    // Get Quiz Attempt By ID
    @Override
    public QuizAttemptEntity getQuizAttemptById(String attemptId) {

        return getSession()
                .createQuery(
                        "select a from QuizAttemptEntity a "
                      + "join fetch a.quiz "
                      + "join fetch a.user "
                      + "where a.attemptId = :attemptId",
                        QuizAttemptEntity.class)
                .setParameter("attemptId", attemptId)
                .uniqueResult();
    }

    // Update Quiz Attempt
    @Override
    public void updateQuizAttempt(QuizAttemptEntity entity) {

        getSession().update(entity);
    }
}
