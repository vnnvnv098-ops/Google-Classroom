
package com.spring.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.spring.entity.TopicEntity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class TopicRepositoryImpl implements TopicRepository {

    private final SessionFactory factory;

    public Session getSession() {
        return factory.getCurrentSession();
    }

    @Override
    public String saveTopic(TopicEntity entity) {

        getSession().save(entity);

        return entity.getTopicId();
    }

    @Override
    public TopicEntity getByTopicId(String topicId) {

        return getSession().get(TopicEntity.class, topicId);
    }

    @Override
    public List<TopicEntity> getTopicsByClassroomId(String classroomId) {

        return getSession()
                .createQuery(
                        "select t from TopicEntity t "
                      + "join fetch t.classroom "
                      + "where t.classroom.classroomId = :classroomId "
                      + "order by t.createdAt ASC",
                        TopicEntity.class)
                .setParameter("classroomId", classroomId)
                .getResultList();
    }

    @Override
    public void updateTopic(TopicEntity entity) {

        getSession().update(entity);
    }

    @Override
    public void deleteTopic(TopicEntity entity) {

        getSession().delete(entity);
    }
}
