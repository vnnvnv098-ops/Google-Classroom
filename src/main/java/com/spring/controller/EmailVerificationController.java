
package com.spring.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.dto.EmailVerificationDTO;
import com.spring.service.EmailVerificationService;
import com.spring.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class EmailVerificationController {

    private final EmailVerificationService verificationService;
    private final UserService userService;

    @GetMapping("/verify-otp")
    public String showVerifyForm(
            @RequestParam("pendingId") String pendingId,
            Model m) {

        LocalDateTime pendingExpiry =
                userService.getPendingRegistrationExpiry(pendingId);

        if (pendingExpiry == null) {
            m.addAttribute("pendingId", pendingId);
            m.addAttribute("expired", true);
            m.addAttribute("error",
                    "Registration not found. Please register again.");

            return "public/verify-otp";
        }

        m.addAttribute("pendingId", pendingId);

        EmailVerificationDTO verification =
                verificationService.getLatestByPendingIdAndPurpose(
                        pendingId, "REGISTER");

        boolean expired = pendingExpiry.isBefore(LocalDateTime.now());

        if (verification == null
                || verification.getExpiresAt() == null
                || verification.getExpiresAt().isBefore(LocalDateTime.now())) {
            expired = true;
        }

        m.addAttribute("expired", expired);

        if (expired) {
            m.addAttribute("error",
                    "OTP has expired. Please register again.");
        }

        return "public/verify-otp";
    }

    @PostMapping("/verify-otp")
    public String verifyOTP(
            @RequestParam("pendingId") String pendingId,
            @RequestParam("otp") String otp,
            Model m) {

        LocalDateTime pendingExpiry =
                userService.getPendingRegistrationExpiry(pendingId);

        if (pendingExpiry == null) {
            m.addAttribute("pendingId", pendingId);
            m.addAttribute("expired", true);
            m.addAttribute("error",
                    "Registration not found. Please register again.");

            return "public/verify-otp";
        }

        EmailVerificationDTO verification =
                verificationService.getLatestByPendingIdAndPurpose(
                        pendingId, "REGISTER");

        boolean expired = pendingExpiry.isBefore(LocalDateTime.now());

        if (verification == null
                || verification.getExpiresAt() == null
                || verification.getExpiresAt().isBefore(LocalDateTime.now())) {
            expired = true;
        }

        m.addAttribute("pendingId", pendingId);

        if (expired) {
            m.addAttribute("expired", true);
            m.addAttribute("error",
                    "OTP has expired. Please register again.");

            return "public/verify-otp";
        }

        boolean verified =
                userService.verifyAndCompleteRegistration(
                        pendingId, otp);

        if (verified) {
            return "redirect:/login?verified=true";
        }

        m.addAttribute("expired", false);
        m.addAttribute("error", "Invalid or expired OTP!");

        return "public/verify-otp";
    }
}
