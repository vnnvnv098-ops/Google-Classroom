
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Password Reset Verification - Classroom</title>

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

                <h2>Password Reset</h2>

                <p class="verify-description">
                    Enter the 6-digit OTP sent to your email
                    to reset your password.
                </p>

                <c:if test="${not empty success}">
                    <div class="verify-success">
                        ${success}
                    </div>
                </c:if>

                <c:if test="${not empty error}">
                    <div class="verify-error">
                        ${error}
                    </div>
                </c:if>

               <c:if test="${empty expired}">
    <div id="otpForm">

        <div id="otpCountdown"
             style="text-align:center; margin-bottom:15px; color:#d9534f;">
            OTP expires in: <span id="timer">05:00</span>
        </div>

        <form action="${pageContext.request.contextPath}/verify-reset-otp"
              method="post">

            <div class="verify-form-group">
                <label for="otp">OTP Code</label>

                <input type="text"
                       id="otp"
                       name="otp"
                       placeholder="Enter 6-digit OTP"
                       maxlength="6"
                       pattern="[0-9]{6}"
                       inputmode="numeric"
                       autocomplete="one-time-code"
                       required>
            </div>

            <button type="submit" class="verify-submit-btn">
                Verify OTP
            </button>
        </form>
    </div>

    <div id="expiredMessage"
         class="verify-expired"
         style="display:none;">

        <p>
            Your OTP has expired.
            Please request a new OTP.
        </p>

        <a href="${pageContext.request.contextPath}/home"
           class="verify-submit-btn">
            Back to Home
        </a>

        <a href="${pageContext.request.contextPath}/forgot-password"
           class="verify-submit-btn">
            Request New OTP
        </a>
    </div>
</c:if>

<c:if test="${not empty expired}">
    <div class="verify-expired">

        <p>
            Your OTP has expired.
            Please request a new OTP.
        </p>

        <a href="${pageContext.request.contextPath}/home"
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
<c:if test="${empty expired}">
    <script>
        const expiryTime = ${otpExpiryMillis};

        const timerElement = document.getElementById("timer");
        const otpForm = document.getElementById("otpForm");
        const expiredMessage = document.getElementById("expiredMessage");

        function updateCountdown() {

            const remaining = expiryTime - Date.now();

            if (remaining <= 0) {
                document.getElementById("otpCountdown").style.display = "none";
                otpForm.style.display = "none";
                expiredMessage.style.display = "block";
                return;
            }

            const minutes = Math.floor(remaining / 60000);
            const seconds = Math.floor((remaining % 60000) / 1000);

            timerElement.textContent =
                String(minutes).padStart(2, '0') + ":" +
                String(seconds).padStart(2, '0');

            setTimeout(updateCountdown, 1000);
        }

        updateCountdown();
    </script>
</c:if>
</body>
</html>
