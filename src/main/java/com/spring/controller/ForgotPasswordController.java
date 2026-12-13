
package com.spring.controller;

import java.time.LocalDateTime;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class ForgotPasswordController {

    private final UserService userService;

    // Show Forgot Password Form
    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "public/forgot-password";
    }

    // Send OTP to Email
    @PostMapping("/forgot-password")
    public String sendResetOTP(
            @RequestParam("email") String email,
            HttpSession session,
            Model m) {

        try {
            String message = userService.sendPasswordResetOTP(email);

            // Store email in session
            session.setAttribute("passwordResetEmail", email);

            // Set OTP expiry time (5 minutes)
            LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

            session.setAttribute("passwordResetOtpExpiry", expiry);

            // Clear previous expired status
            session.removeAttribute("passwordResetOtpExpired");

            m.addAttribute("success", message);

            // Send expiry time to JSP for countdown
            m.addAttribute(
                    "otpExpiryMillis",
                    expiry.atZone(java.time.ZoneId.systemDefault())
                         .toInstant()
                         .toEpochMilli());

            return "public/verify-reset-otp";

        } catch (RuntimeException e) {

            m.addAttribute("error", e.getMessage());
            m.addAttribute("email", email);

            return "public/forgot-password";
        }
    }

    // Show OTP Verification Form
    @GetMapping("/verify-reset-otp")
    public String showResetOTPForm(
            HttpSession session,
            Model m) {

        String email = (String) session.getAttribute(
                "passwordResetEmail");

        LocalDateTime expiry = (LocalDateTime) session.getAttribute(
                "passwordResetOtpExpiry");

        Boolean expired = (Boolean) session.getAttribute(
                "passwordResetOtpExpired");

        // Check OTP expiry
        if (Boolean.TRUE.equals(expired)
                || (expiry != null && !expiry.isAfter(LocalDateTime.now()))) {

            session.setAttribute("passwordResetOtpExpired", true);

            m.addAttribute("expired", true);

            return "public/verify-reset-otp";
        }

        // Check session
        if (email == null || expiry == null) {
            return "redirect:/forgot-password";
        }

        // Send expiry time to JSP
        m.addAttribute(
                "otpExpiryMillis",
                expiry.atZone(java.time.ZoneId.systemDefault())
                     .toInstant()
                     .toEpochMilli());

        return "public/verify-reset-otp";
    }

    // Verify Password Reset OTP
    @PostMapping("/verify-reset-otp")
    public String verifyResetOTP(
            @RequestParam("otp") String otp,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        String email = (String) session.getAttribute(
                "passwordResetEmail");

        LocalDateTime expiry = (LocalDateTime) session.getAttribute(
                "passwordResetOtpExpiry");

        // Check email session
        if (email == null) {
            return "redirect:/forgot-password";
        }

        // Check OTP expiry before verification
        if (expiry == null || !expiry.isAfter(LocalDateTime.now())) {

            session.setAttribute("passwordResetOtpExpired", true);

            redirectAttributes.addFlashAttribute(
                    "expired", true);

            return "redirect:/verify-reset-otp";
        }

        try {

            String userId = userService.verifyPasswordResetOTP(
                    email, otp);

            // Invalid or expired OTP
            if (userId == null) {

                redirectAttributes.addFlashAttribute(
                        "error",
                        "Invalid or expired OTP. Please try again.");

                return "redirect:/verify-reset-otp";
            }

            // Grant password reset permission for 5 minutes
            session.setAttribute("resetPasswordUserId", userId);

            session.setAttribute(
                    "resetPasswordExpiry",
                    LocalDateTime.now().plusMinutes(5));

            // Remove OTP verification session data
            session.removeAttribute("passwordResetEmail");
            session.removeAttribute("passwordResetOtpExpiry");
            session.removeAttribute("passwordResetOtpExpired");

            return "redirect:/reset-password";

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            return "redirect:/verify-reset-otp";
        }
    }

    // Show New Password Form
    @GetMapping("/reset-password")
    public String showResetPasswordForm(
            HttpSession session) {

        String userId = (String) session.getAttribute(
                "resetPasswordUserId");

        LocalDateTime expiry = (LocalDateTime) session.getAttribute(
                "resetPasswordExpiry");

        if (userId == null || expiry == null
                || !expiry.isAfter(LocalDateTime.now())) {

            session.removeAttribute("resetPasswordUserId");
            session.removeAttribute("resetPasswordExpiry");

            return "redirect:/forgot-password";
        }

        return "public/reset-password";
    }

    // Update New Password
    @PostMapping("/reset-password")
    public String resetPassword(
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword,
            HttpSession session,
            Model m) {

        // Get reset authorization
        String userId = (String) session.getAttribute(
                "resetPasswordUserId");

        LocalDateTime expiry = (LocalDateTime) session.getAttribute(
                "resetPasswordExpiry");

        // Check reset authorization
        if (userId == null || expiry == null
                || !expiry.isAfter(LocalDateTime.now())) {

            session.removeAttribute("resetPasswordUserId");
            session.removeAttribute("resetPasswordExpiry");

            return "redirect:/forgot-password";
        }

        // Check password length
        if (password.length() < 8) {

            m.addAttribute(
                    "error",
                    "Password must be at least 8 characters.");

            return "public/reset-password";
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            m.addAttribute(
                    "error",
                    "Passwords do not match.");

            return "public/reset-password";
        }

        try {

            // Update password
            boolean updated = userService.resetPassword(
                    userId, password);

            if (!updated) {

                m.addAttribute(
                        "error",
                        "Unable to reset password. Please try again.");

                return "public/reset-password";
            }

            // Remove reset authorization
            session.removeAttribute("resetPasswordUserId");
            session.removeAttribute("resetPasswordExpiry");

            // Redirect to Login
            return "redirect:/login?reset=true";

        } catch (RuntimeException e) {

            m.addAttribute("error", e.getMessage());

            return "public/reset-password";
        }
    }
}
