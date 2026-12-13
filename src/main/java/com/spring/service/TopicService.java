
package com.spring.service;

import java.util.List;

import com.spring.dto.TopicDTO;

public interface TopicService {

    public String createTopic(TopicDTO dto);

    public TopicDTO getByTopicId(String topicId);

    public List<TopicDTO> getTopicsByClassroomId(String classroomId);

    public boolean updateTopic(TopicDTO dto);

    public boolean deleteTopic(String topicId);
}
