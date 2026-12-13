
package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.UserDTO;
import com.spring.service.ClassInvitationService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class StudentInvitationController {

    private final ClassInvitationService invitationService;

    @GetMapping("/student/invitations")
    public String showInvitations(Model model, HttpSession session) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "invitationList",
                invitationService.getPendingInvitationsByEmail(
                        loginUser.getEmail()));

        return "student/invitations";
    }
    @PostMapping("/invitation/{code}/decline")
    public String declineInvitation(
            @PathVariable("code") String code,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            invitationService.declineInvitation(
                    code,
                    loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Invitation declined successfully.");

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage());
        }

        return "redirect:/student/invitations";
    }
    @GetMapping("/student/invitations/count")
    @ResponseBody
    public int getPendingInvitationCount(HttpSession session) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return 0;
        }

        return invitationService
                .getPendingInvitationsByEmail(loginUser.getEmail())
                .size();
    }
}
