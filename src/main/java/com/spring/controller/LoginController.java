
package com.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.UserDTO;
import com.spring.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class LoginController {

    private final UserService userService;

    // Show Login Form
    @GetMapping("/login")
    public String showLoginForm() {

        return "public/login";
    }

    // Receive Login Data
    @PostMapping("/login")
    public String loginUser(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session,
            Model m) {

        try {

            // Check email and password
            UserDTO user = userService.login(email, password);

            // Store user information in session
            session.setAttribute("loginUser", user);

            // Redirect after successful login
            return "redirect:/dashboard";

        } catch (RuntimeException e) {

            String error = e.getMessage();

            // Email validation errors
            if (error.equals("Email is required.")
                    || error.equals("Please enter a valid email address.")
                    || error.equals("Email not found.")) {

                m.addAttribute("emailError", error);

            }
            // Password validation errors
            else if (error.equals("Password is required.")
                    || error.equals("Incorrect password.")) {

                m.addAttribute("passwordError", error);

            }
            // Other errors (email verification)
            else {

                m.addAttribute("generalError", error);
            }

            m.addAttribute("email", email);

            return "public/login";
        }
    }
    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
