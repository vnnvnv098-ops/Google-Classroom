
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

                    <c:if test="${param.verified == 'true'}">
                        <div class="register-success">
                            Email verified successfully. You can now login.
                        </div>
                    </c:if>

                    <c:if test="${not empty error}">
                        <div class="register-error">
                            ${error}
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/login"
                          method="post">

                        <div class="register-form-group">
                            <label for="email">Email</label>

                            <input type="email"
                                   id="email"
                                   name="email"
                                   value="${email}"
                                   required>
                        </div>

                        <div class="register-form-group">
                            <label for="password">Password</label>

                            <input type="password"
                                   id="password"
                                   name="password"
                                   required>
                        </div>

                        <button type="submit" class="register-submit-btn">
                            Login
                        </button>

                    </form>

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
