package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.QuestionOptionEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class QuestionOptionRepositoryImpl implements QuestionOptionRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveOption(QuestionOptionEntity entity) {

        getSession().save(entity);

        return entity.getOptionId();
    }

    @Override
    public QuestionOptionEntity getByOptionId(String optionId) {

        return getSession()
                .createQuery(
                        "select o from QuestionOptionEntity o "
                      + "join fetch o.question "
                      + "where o.optionId = :optionId",
                        QuestionOptionEntity.class)
                .setParameter("optionId", optionId)
                .uniqueResult();
    }

    @Override
    public List<QuestionOptionEntity> getOptionsByQuestionId(
            String questionId) {

        return getSession()
                .createQuery(
                        "select o from QuestionOptionEntity o "
                      + "join fetch o.question "
                      + "where o.question.questionId = :questionId "
                      + "order by o.displayOrder ASC",
                        QuestionOptionEntity.class)
                .setParameter("questionId", questionId)
                .getResultList();
    }

    @Override
    public void updateOption(QuestionOptionEntity entity) {

        getSession().update(entity);
    }

    @Override
    public void deleteOption(QuestionOptionEntity entity) {

        getSession().delete(entity);
    }
}