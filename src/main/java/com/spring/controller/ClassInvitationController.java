
package com.spring.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.ClassInvitationDTO;
import com.spring.dto.UserDTO;
import com.spring.service.ClassInvitationService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ClassInvitationController {

    private final ClassInvitationService invitationService;

    // CREATE INVITATION
    @PostMapping("/classroom/{classroomId}/invite")
    public String createInvitation(
            @PathVariable("classroomId") String classroomId,
            HttpServletRequest request,
            @RequestParam("invitedEmail") String invitedEmail,
            @RequestParam("invitationRole") String invitationRole,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            String invitationCode =
                    invitationService.createInvitation(
                            classroomId,
                            loginUser.getUserId(),
                            invitedEmail,
                            invitationRole);

            String invitationLink =
                    request.getScheme() + "://"
                    + request.getServerName();

            if (request.getServerPort() != 80
                    && request.getServerPort() != 443) {
                invitationLink += ":" + request.getServerPort();
            }

            invitationLink += request.getContextPath()
                    + "/invitation/" + invitationCode;

         // Send invitation email
            invitationService.sendInvitationEmail(
                    invitationCode,
                    invitationLink
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Invitation email sent successfully to " + invitedEmail
            );
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage());
        }

        return "redirect:/classroom/" + classroomId + "/people";
    }


    // VIEW INVITATION
    @GetMapping("/invitation/{code}")
    public String viewInvitation(
            @PathVariable("code") String code,
            HttpSession session,
            Model model) {

        try {
            ClassInvitationDTO invitation =
                    invitationService.getInvitationByCode(code);

            model.addAttribute("invitation", invitation);

            UserDTO loginUser =
                    (UserDTO) session.getAttribute("loginUser");

            model.addAttribute("loggedIn", loginUser != null);

            boolean emailMatches = false;

            if (loginUser != null
                    && loginUser.getEmail() != null
                    && invitation.getInvitedEmail() != null) {

                emailMatches = loginUser.getEmail().equalsIgnoreCase(
                        invitation.getInvitedEmail());
            }

            model.addAttribute("emailMatches", emailMatches);

        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }

        return "invitation";
    }


    // ACCEPT INVITATION
    @PostMapping("/invitation/{code}/accept")
    public String acceptInvitation(
            @PathVariable("code") String code,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            String classroomId =
                    invitationService.acceptInvitation(
                            code,
                            loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "You have joined the classroom successfully.");

            return "redirect:/classroom/" + classroomId + "/people";

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage());

            return "redirect:/invitation/" + code;
        }
    }
}
