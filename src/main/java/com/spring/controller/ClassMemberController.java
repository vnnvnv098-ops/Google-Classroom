
package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.dto.UserDTO;
import com.spring.service.ClassMemberService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class ClassMemberController {

    private final ClassMemberService memberService;

    @PostMapping("/join-class")
    public String joinClass(
            @RequestParam("classCode") String classCode,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UserDTO loginUser =
                (UserDTO) session.getAttribute("loginUser");

        try {

            memberService.joinClass(
                    classCode, loginUser.getUserId());

            redirectAttributes.addFlashAttribute(
                    "success", "Joined class successfully!");

            return "redirect:/dashboard";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            // Dashboard ပြန်ရောက်တဲ့အခါ Join Modal ကို ပြန်ဖွင့်ရန်
            redirectAttributes.addFlashAttribute(
                    "openJoinModal", true);

            return "redirect:/dashboard";
        }
    }
}
