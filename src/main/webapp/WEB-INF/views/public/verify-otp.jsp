
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Email Verification - Classroom</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">
</head>

<body class="verify-body">

    <%@ include file="/WEB-INF/views/fragment/public-header.jsp" %>

    <main class="verify-page">

        <div class="verify-container">

            <div class="verify-card">

                <h2>Email Verification</h2>

                <p class="verify-description">
                    Enter the 6-digit OTP sent to your email.
                </p>

                <c:if test="${not empty error}">
                    <div class="verify-error">
                        ${error}
                    </div>
                </c:if>

             <c:if test="${not expired}">
    <form action="${pageContext.request.contextPath}/verify-otp"
          method="post">

        <input type="hidden"
               name="pendingId"
               value="${pendingId}">

        <div class="verify-form-group">
            <label for="otp">OTP Code</label>
            <input type="text"
                   id="otp"
                   name="otp"
                   placeholder="Enter 6-digit OTP"
                   maxlength="6"
                   pattern="[0-9]{6}"
                   inputmode="numeric"
                   required>
        </div>

        <button type="submit" class="verify-submit-btn">
            Verify Email
        </button>
    </form>
</c:if>
<c:if test="${expired}">
    <div class="verify-expired">
        <p>
            Your OTP has expired.
            Please request a new OTP to reset your password.
        </p>

        <a href="${pageContext.request.contextPath}/"
           class="verify-submit-btn">
            Back to Home
        </a>

        <a href="${pageContext.request.contextPath}/forgot-password"
           class="verify-submit-btn">
            Request New OTP
        </a>
    </div>
</c:if>

            </div>

        </div>

    </main>

    <%@ include file="/WEB-INF/views/fragment/public-footer.jsp" %>

</body>
</html>
