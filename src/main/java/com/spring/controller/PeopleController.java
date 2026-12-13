
package com.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring.dto.ClassMemberDTO;
import com.spring.dto.ClassroomDTO;
import com.spring.dto.PeopleDTO;
import com.spring.dto.UserDTO;
import com.spring.entity.ClassMemberEntity;
import com.spring.mapper.PeopleMapper;
import com.spring.service.ClassMemberService;
import com.spring.service.ClassroomService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class PeopleController {

    private final ClassMemberService classMemberService;
    private final PeopleMapper peopleMapper;
    private final ClassroomService classroomService;

    @GetMapping("/classroom/{classroomId}/people")
    public String showPeople(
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
                        classroomId,
                        loginUser.getUserId()
                );

        if (member == null) {
            return "redirect:/dashboard";
        }

        List<ClassMemberDTO> teachers =
                classMemberService.getTeachersByClassroomId(classroomId);

        List<ClassMemberDTO> students =
                classMemberService.getStudentsByClassroomId(classroomId);

        ClassroomDTO classroom =
                classroomService.getClassroomById(classroomId);

        model.addAttribute("member", member);
        model.addAttribute("classroom", classroom);
        model.addAttribute("teachers", teachers);
        model.addAttribute("students", students);

        if ("STUDENT".equals(member.getMemberRole())) {
            return "student/people";
        }

        if ("TEACHER".equals(member.getMemberRole())) {
            return "teacher/people";
        }

        return "redirect:/dashboard";
    }
}
