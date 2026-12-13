
package com.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.ClassroomDTO;
import com.spring.dto.UserDTO;
import com.spring.service.ClassroomService;

import lombok.RequiredArgsConstructor;

import javax.servlet.http.HttpSession;

@RequiredArgsConstructor
@Controller
public class ClassroomController {

    private final ClassroomService classroomService;

    @PostMapping("/create-class")
    public String createClass(
            @ModelAttribute("classroom") ClassroomDTO dto,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            String classroomId = classroomService.createClass(
                    dto, loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Class created successfully!");

            return "redirect:/classroom/" + classroomId;

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            redirectAttributes.addFlashAttribute(
                    "openCreateModal", true);

            redirectAttributes.addFlashAttribute(
                    "classroom", dto);

            return "redirect:/dashboard";
        }
    }
    @PostMapping("/archive-class/{classroomId}")
    public String archiveClass(
            @PathVariable String classroomId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            classroomService.archiveClassroom(
                    classroomId, loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Class archived successfully!");

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/dashboard";
    }
    @PostMapping("/unarchive-class/{classroomId}")
    public String unarchiveClass(
            @PathVariable String classroomId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            classroomService.unarchiveClassroom(
                    classroomId, loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Class restored successfully!");

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/archived-classes";
    }
    @GetMapping("/archived-classes")
    public String showArchivedClasses(
            Model model,
            HttpSession session) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "archivedClassList",
                classroomService.getArchivedClassrooms(
                        loginUser.getUserId()));

        return "classroom/archived-classes";
    }
    @PostMapping("/edit-class/{classroomId}")
    public String editClass(
            @PathVariable String classroomId,
            @ModelAttribute("classroom") ClassroomDTO dto,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser = (UserDTO) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        try {
            classroomService.updateClassroom(
                    classroomId,
                    dto,
                    loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Class updated successfully!");

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/dashboard";
    }
}
