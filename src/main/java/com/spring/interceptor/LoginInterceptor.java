
package com.spring.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        String path = request.getRequestURI()
                .substring(request.getContextPath().length());

        HttpSession session = request.getSession(false);

        boolean loggedIn = session != null
                && session.getAttribute("loginUser") != null;

     // Public pages
        if (path.equals("/")
                || path.equals("/home")
                || path.equals("/login")
                || path.equals("/register")
                || path.equals("/verify-otp")
                || path.equals("/forgot-password")
                || path.equals("/verify-reset-otp")
                || path.equals("/reset-password")) {

            // Already logged-in user should not access login page
            if (loggedIn && path.equals("/login")) {
                response.sendRedirect(request.getContextPath() + "/");
                return false;
            }

            return true;
        }
        // Allow static resources
        if (path.startsWith("/resources/")) {
            return true;
        }

        // Protect other pages
        if (!loggedIn) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        return true;
    }
}
