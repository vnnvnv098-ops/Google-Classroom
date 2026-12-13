
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuizAnswerEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuizAnswerRepositoryImpl implements QuizAnswerRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    // Save Quiz Answer
    @Override
    public String saveQuizAnswer(QuizAnswerEntity entity) {

        getSession().save(entity);

        return entity.getQuizAnswerId();
    }

    // Get Answer By ID
    @Override
    public QuizAnswerEntity getByQuizAnswerId(String quizAnswerId) {

        return getSession()
                .createQuery(
                        "select a from QuizAnswerEntity a "
                      + "join fetch a.quizAttempt "
                      + "join fetch a.quizQuestion "
                      + "left join fetch a.quizOption "
                      + "where a.quizAnswerId = :quizAnswerId",
                        QuizAnswerEntity.class)
                .setParameter("quizAnswerId", quizAnswerId)
                .uniqueResult();
    }

    // Get Answer By Attempt ID And Question ID
    @Override
    public QuizAnswerEntity getAnswerByAttemptIdAndQuestionId(
            String attemptId,
            String quizQuestionId) {

        return getSession()
                .createQuery(
                        "select a from QuizAnswerEntity a "
                      + "join fetch a.quizAttempt "
                      + "join fetch a.quizQuestion "
                      + "left join fetch a.quizOption "
                      + "where a.quizAttempt.attemptId = :attemptId "
                      + "and a.quizQuestion.quizQuestionId = :quizQuestionId",
                        QuizAnswerEntity.class)
                .setParameter("attemptId", attemptId)
                .setParameter("quizQuestionId", quizQuestionId)
                .uniqueResult();
    }

 // Get All Answers By Attempt ID
    @Override
    public List<QuizAnswerEntity> getAnswersByAttemptId(String attemptId) {

        return getSession()
                .createQuery(
                        "select distinct a from QuizAnswerEntity a "
                      + "join fetch a.quizAttempt "
                      + "join fetch a.quizQuestion q "
                      + "left join fetch q.options "
                      + "left join fetch a.quizOption "
                      + "where a.quizAttempt.attemptId = :attemptId "
                      + "order by q.displayOrder ASC",
                        QuizAnswerEntity.class)
                .setParameter("attemptId", attemptId)
                .getResultList();
    }
    // Update Quiz Answer
    @Override
    public void updateQuizAnswer(QuizAnswerEntity entity) {

        getSession().update(entity);
    }

    // Delete Quiz Answer
    @Override
    public void deleteQuizAnswer(QuizAnswerEntity entity) {

        getSession().delete(entity);
    }
    
}
