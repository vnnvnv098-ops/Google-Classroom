
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Reset Password - Classroom</title>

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

                <h2>Reset Password</h2>

                <p class="verify-description">
                    Enter your new password below.
                </p>

                <c:if test="${not empty error}">
                    <div class="verify-error">
                        ${error}
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/reset-password"
                    method="post">

                    <div class="verify-form-group">

                        <label for="password">New Password</label>

                        <input type="password"
                            id="password"
                            name="password"
                            placeholder="Enter new password"
                            minlength="8"
                            autocomplete="new-password"
                            required>

                    </div>

                    <div class="verify-form-group">

                        <label for="confirmPassword">
                            Confirm New Password
                        </label>

                        <input type="password"
                            id="confirmPassword"
                            name="confirmPassword"
                            placeholder="Confirm new password"
                            minlength="8"
                            autocomplete="new-password"
                            required>

                    </div>

                    <button type="submit" class="verify-submit-btn">
                        Reset Password
                    </button>

                </form>

            </div>

        </div>

    </main>

    <%@ include file="/WEB-INF/views/fragment/public-footer.jsp" %>

</body>
</html>
