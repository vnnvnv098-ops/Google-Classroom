
package com.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.AssignmentSubmissionDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.AssignmentSubmissionService;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AssignmentReviewController {

    private final ClassMemberService classMemberService;
    private final AssignmentSubmissionService submissionService;

    @GetMapping("/teacher/assignment-review/{classroomId}")
    public String showAssignmentReview(
            @PathVariable("classroomId") String classroomId,
            @RequestParam(value = "tab", defaultValue = "to-review") String tab,
            HttpSession session,
            Model model) {

        // Check Login
        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        // Check Classroom Membership
        ClassMemberEntity member =
                classMemberService.getActiveMemberByClassroomIdAndUserId(
                        classroomId,
                        loginUser.getUserId());

        if (member == null) {
            return "redirect:/dashboard";
        }

        // Check Teacher Permission
        String role = member.getMemberRole();

        if (!"OWNER".equals(role)
                && !"CO_TEACHER".equals(role)
                && !"TEACHER".equals(role)) {

            return "redirect:/dashboard";
        }

        // Set Classroom Information
        model.addAttribute("classroom", member.getClassroom());
        model.addAttribute("member", member);

        // Set Active Tab
        if (!"reviewed".equals(tab)) {
            tab = "to-review";
        }

        model.addAttribute("activeTab", tab);

     // Get To Review Submissions
        if ("to-review".equals(tab)) {

            List<AssignmentSubmissionDTO> submissions =
                    submissionService.getTurnedInByClassroom(
                            classroomId,
                            loginUser.getUserId());

            model.addAttribute("submissions", submissions);

        }

        // Get Reviewed Submissions
        else if ("reviewed".equals(tab)) {

            List<AssignmentSubmissionDTO> submissions =
                    submissionService.getReturnedByClassroom(
                            classroomId,
                            loginUser.getUserId());

            model.addAttribute("submissions", submissions);
        }
        return "teacher/assignment-review";
    }
}
