
package com.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.spring.dto.UserDTO;
import com.spring.service.UserService;
import com.spring.service.RegisterValidationException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class RegisterController {

    private final UserService userService;

    // Show register form
    @GetMapping("/register")
    public String showRegisterForm(Model m) {

        m.addAttribute("userObj", new UserDTO());

        return "public/register";
    }

    // Receive registration data
    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("userObj") UserDTO dto,
            Model m) {

        try {

            String pendingId = userService.register(dto);

            return "redirect:/verify-otp?pendingId=" + pendingId;

        } catch (RegisterValidationException e) {

            // Send all field validation errors to JSP
            m.addAllAttributes(e.getErrors());

            // Keep previously entered values
            m.addAttribute("userObj", dto);

            return "public/register";

        } catch (RuntimeException e) {

            // Handle other registration errors
            m.addAttribute("error", e.getMessage());
            m.addAttribute("userObj", dto);

            return "public/register";
        }
    }
}
