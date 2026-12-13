<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Forgot Password - Classroom</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">
        
        <style>
    html, body {
        min-height: 100%;
        margin: 0;
    }

    body {
        min-height: 100vh;
        display: flex;
        flex-direction: column;
    }

    .register-page {
        flex: 1;
    }
</style>
</head>
<body>

    <%@ include file="/WEB-INF/views/fragment/public-header.jsp" %>

    <main class="register-page">
        <div class="register-container">
            <div class="register-card">
                <div class="register-card-body">

                    <h2>Forgot Password?</h2>

                    <p class="register-subtitle">
                        Enter your registered email address.
                        We will send you an OTP to reset your password.
                    </p>

                    <c:if test="${not empty error}">
                        <div class="register-error">
                            ${error}
                        </div>
                    </c:if>

                    <c:if test="${not empty success}">
                        <div class="register-success">
                            ${success}
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/forgot-password"
                        method="post">

                        <div class="register-form-group">
                            <label for="email">Email</label>

                            <input type="email"
                                id="email"
                                name="email"
                                value="${email}"
                                required>
                        </div>

                        <button type="submit" class="register-submit-btn">
                            Send OTP
                        </button>

                    </form>

                    <p class="register-login-text">
                        Remember your password?

                        <a href="${pageContext.request.contextPath}/login">
                            Back to Login
                        </a>
                    </p>

                </div>
            </div>
        </div>
    </main>

    <%@ include file="/WEB-INF/views/fragment/public-footer.jsp" %>

</body>
</html>
