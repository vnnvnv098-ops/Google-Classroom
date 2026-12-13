
package com.spring.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@ControllerAdvice
public class GlobalModelAdvice {

    private final ClassMemberService classMemberService;

    @ModelAttribute
    public void addGlobalAttributes(Model model, HttpSession session) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        // User is not logged in
        if (loginUser == null) {
            return;
        }

        // Get user's active classes
        List<ClassMemberEntity> classList =
                classMemberService.getClassesByUserId(
                        loginUser.getUserId());

        List<ClassMemberEntity> teachingClasses =
                new ArrayList<>();

        List<ClassMemberEntity> enrolledClasses =
                new ArrayList<>();

        // Separate classes by member role
        for (ClassMemberEntity member : classList) {

            if ("TEACHER".equals(member.getMemberRole())) {
                teachingClasses.add(member);
            }

            else if ("STUDENT".equals(member.getMemberRole())) {
                enrolledClasses.add(member);
            }
        }

        model.addAttribute("teachingClasses", teachingClasses);
        model.addAttribute("enrolledClasses", enrolledClasses);
    }
}
