
package com.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring.dto.UserDTO;
import com.spring.dto.AnnouncementDTO;
import com.spring.dto.AssignmentDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.AnnouncementService;
import com.spring.service.AssignmentService;
import com.spring.service.ClassMemberService;
import com.spring.service.CommentService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class ClassroomDetailController {

    private final ClassMemberService classMemberService;
    private final AnnouncementService announcementService;
    private final CommentService commentService;
    private final AssignmentService assignmentService;

    @GetMapping("/classroom/{classroomId}")
    public String showClassroom(
            @PathVariable("classroomId") String classroomId,
            HttpSession session,
            Model model) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId, loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("member", member);
        model.addAttribute("classroom", member.getClassroom());

        // Get announcements
        List<AnnouncementDTO> announcements =
                announcementService.getAnnouncementsByClassroomId(
                        classroomId);

        // Get comments for each announcement
        for (AnnouncementDTO announcement : announcements) {

            announcement.setComments(
                    commentService.getCommentsByAnnouncementId(
                            announcement.getAnnouncementId()));
        }

        model.addAttribute("announcements", announcements);

        // Get Upcoming Assignments
        List<AssignmentDTO> upcomingAssignments =
                assignmentService.getUpcomingAssignmentsByClassroomId(
                        classroomId);

        model.addAttribute(
                "upcomingAssignments", upcomingAssignments);

        if ("TEACHER".equals(member.getMemberRole())) {
            return "teacher/classroom-detail";
        }

        if ("STUDENT".equals(member.getMemberRole())) {
            return "student/classroom-detail";
        }

        return "redirect:/dashboard";
    }
}
