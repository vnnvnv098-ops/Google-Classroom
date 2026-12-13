
package com.spring.repository;

import java.util.List;

import com.spring.entity.TopicEntity;

public interface TopicRepository {

    String saveTopic(TopicEntity entity);

    TopicEntity getByTopicId(String topicId);

    List<TopicEntity> getTopicsByClassroomId(String classroomId);

    void updateTopic(TopicEntity entity);

    void deleteTopic(TopicEntity entity);
}
