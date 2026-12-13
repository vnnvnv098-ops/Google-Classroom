
package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.TopicDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.ClassMemberService;
import com.spring.service.TopicService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
@RequestMapping("/topic")
public class TopicController {

    private final TopicService topicService;
    private final ClassMemberService classMemberService;

    // Check whether user can manage topics
    private boolean canManageTopic(String classroomId, String userId) {
        ClassMemberEntity member =
            classMemberService.getActiveMemberByClassroomIdAndUserId(
                classroomId, userId);

        if (member == null) {
            return false;
        }

        return "OWNER".equals(member.getMemberRole())
            || "CO_TEACHER".equals(member.getMemberRole())
            || "TEACHER".equals(member.getMemberRole());
    }

    // Create Topic
    @PostMapping("/create")
    public String createTopic(
            @RequestParam("classroomId") String classroomId,
            @RequestParam("topicName") String topicName,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageTopic(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Validate topic name
        if (topicName == null || topicName.trim().isEmpty()) {
            return "redirect:/classroom/" + classroomId;
        }

        // 4. Prepare Topic DTO
        TopicDTO dto = new TopicDTO();

        dto.setTopicName(topicName.trim());
        dto.setClassroomId(classroomId);

        // 5. Create topic
        topicService.createTopic(dto);

        return "redirect:/classroom/" + classroomId + "/classwork";
    }

    // Update Topic
    @PostMapping("/update")
    public String updateTopic(
            @RequestParam("topicId") String topicId,
            @RequestParam("classroomId") String classroomId,
            @RequestParam("topicName") String topicName,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageTopic(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Validate topic name
        if (topicName == null || topicName.trim().isEmpty()) {
            return "redirect:/classroom/" + classroomId;
        }

        // 4. Check topic belongs to this classroom
        TopicDTO existingTopic =
                topicService.getByTopicId(topicId);

        if (existingTopic == null
                || !classroomId.equals(existingTopic.getClassroomId())) {

            return "redirect:/classroom/" + classroomId;
        }

        // 5. Prepare Topic DTO
        TopicDTO dto = new TopicDTO();

        dto.setTopicId(topicId);
        dto.setTopicName(topicName.trim());

        // 6. Update topic
        topicService.updateTopic(dto);

        // 7. Redirect to classroom
        return "redirect:/classroom/" + classroomId+ "/classwork";
    }

    // Delete Topic
    @PostMapping("/delete")
    public String deleteTopic(
            @RequestParam("topicId") String topicId,
            @RequestParam("classroomId") String classroomId,
            HttpSession session) {

        // 1. Check login user
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // 2. Check classroom permission
        if (!canManageTopic(classroomId, loginUser.getUserId())) {
            return "redirect:/dashboard";
        }

        // 3. Check topic belongs to this classroom
        TopicDTO existingTopic =
                topicService.getByTopicId(topicId);

        if (existingTopic == null
                || !classroomId.equals(existingTopic.getClassroomId())) {

            return "redirect:/classroom/" + classroomId;
        }

        // 4. Delete topic
        topicService.deleteTopic(topicId);

        // 5. Redirect to classroom
        return "redirect:/classroom/" + classroomId+ "/classwork";
    }
}
