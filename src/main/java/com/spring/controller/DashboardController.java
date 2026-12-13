package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.spring.dto.ClassroomDTO;
import com.spring.dto.UserDTO;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class DashboardController {

    private final ClassMemberService classMemberService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {

        // 1. Get logged-in user
        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        // 2. Check login session
        if (loginUser == null) {
            return "redirect:/login";
        }

        // 3. Get user's active classes
        model.addAttribute("classList",
                classMemberService.getClassesByUserId(loginUser.getUserId()));

        // 4. Keep classroom DTO for Create Class modal
        model.addAttribute("classroom", new ClassroomDTO());

        return "dashboard/dashboard";
    }
}