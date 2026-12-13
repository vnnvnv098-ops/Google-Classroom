
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Login - Classroom</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">

    <style>
        .forgot-password-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #1a73e8;
            font-size: 14px;
            font-weight: 600;
            text-decoration: none;
            cursor: pointer;
        }

        .forgot-password-link:hover {
            color: #1558b0;
            text-decoration: underline;
        }

        /* Field Validation Error */
        .field-error {
            display: block;
            color: #dc3545;
            font-size: 13px;
            margin-top: 5px;
        }

        /* Highlight invalid input */
        .register-form-group input.input-error {
            border-color: #dc3545;
        }

        .register-form-group input.input-error:focus {
            border-color: #dc3545;
            box-shadow: 0 0 0 2px rgba(220, 53, 69, 0.1);
        }
    </style>

</head>

<body>

    <%@ include file="/WEB-INF/views/fragment/public-header.jsp" %>

    <main class="register-page">

        <div class="register-container">

            <div class="register-card">

                <div class="register-card-body">

                    <h2>Welcome Back</h2>

                    <p class="register-subtitle">
                        Login to continue your learning journey.
                    </p>

                    <!-- Email Verified Success -->
                    <c:if test="${param.verified == 'true'}">
                        <div class="register-success">
                            Email verified successfully. You can now login.
                        </div>
                    </c:if>

                    <!-- General Error -->
                    <c:if test="${not empty generalError}">
                        <div class="register-error">
                            ${generalError}
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/login"
                          method="post">

                        <!-- Email -->
                        <div class="register-form-group">

                            <label for="email">Email</label>

                            <input type="email"
                                   id="email"
                                   name="email"
                                   value="${email}"
                                   class="${not empty emailError ? 'input-error' : ''}"
                                   required>

                            <c:if test="${not empty emailError}">
                                <small class="field-error">
                                    ${emailError}
                                </small>
                            </c:if>

                        </div>

                        <!-- Password -->
                        <div class="register-form-group">

                            <label for="password">Password</label>

                            <input type="password"
                                   id="password"
                                   name="password"
                                   autocomplete="current-password"
                                   class="${not empty passwordError ? 'input-error' : ''}"
                                   required>

                            <c:if test="${not empty passwordError}">
                                <small class="field-error">
                                    ${passwordError}
                                </small>
                            </c:if>

                        </div>

                        <button type="submit" class="register-submit-btn">
                            Login
                        </button>

                    </form>

                    <!-- Forgot Password -->
                    <div>
                        <a href="${pageContext.request.contextPath}/forgot-password"
                           class="forgot-password-link">
                            Forgot Password?
                        </a>
                    </div>

                    <p class="register-login-text">
                        Don't have an account?

                        <a href="${pageContext.request.contextPath}/register">
                            Create Account
                        </a>
                    </p>

                </div>

            </div>

        </div>

    </main>

    <%@ include file="/WEB-INF/views/fragment/public-footer.jsp" %>

</body>
</html>
