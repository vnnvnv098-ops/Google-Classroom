
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Register - Classroom</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">

    <style>
        /* Input error border */
        .register-form-group input.input-error {
            border: 1px solid #dc3545 !important;
            outline: none;
        }

        /* Field error message */
        .field-error {
            color: #dc3545;
            font-size: 13px;
            margin-top: 5px;
            display: block;
        }

        /* General registration error */
        .register-error {
            color: #dc3545;
            background-color: #f8d7da;
            border: 1px solid #f5c2c7;
            padding: 10px 12px;
            border-radius: 6px;
            margin-bottom: 15px;
            font-size: 14px;
        }
    </style>
</head>

<body>

    <%@ include file="/WEB-INF/views/fragment/public-header.jsp"%>

    <main class="register-page">

        <div class="register-container">

            <div class="register-card">

                <div class="register-card-body">

                    <h2>Create Account</h2>

                    <p class="register-subtitle">
                        Join our classroom and start learning together.
                    </p>

                    <%-- General registration error --%>
                    <c:if test="${not empty error}">
                        <div class="register-error">
                            <c:out value="${error}" />
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/register"
                        method="post"  novalidate>

                        <%-- Name --%>
                        <div class="register-form-group">

                            <label for="name">Name</label>

                            <input type="text"
                                id="name"
                                name="name"
                                value="<c:out value='${userObj.name}'/>"
                                maxlength="45"
                                class="${not empty nameError ? 'input-error' : ''}"
                                required>

                            <c:if test="${not empty nameError}">
                                <span class="field-error">
                                    <c:out value="${nameError}" />
                                </span>
                            </c:if>

                        </div>

                        <%-- Email --%>
                        <div class="register-form-group">

                            <label for="email">Email</label>

                            <input type="email"
                                id="email"
                                name="email"
                                value="<c:out value='${userObj.email}'/>"
                                maxlength="254"
                                class="${not empty emailError ? 'input-error' : ''}"
                                required>

                            <c:if test="${not empty emailError}">
                                <span class="field-error">
                                    <c:out value="${emailError}" />
                                </span>
                            </c:if>

                        </div>

                        <%-- Password --%>
                        <div class="register-form-group">

                            <label for="password">Password</label>

                            <input type="password"
                                id="password"
                                name="password"
                                class="${not empty passwordError ? 'input-error' : ''}"
                                required>

                            <c:if test="${not empty passwordError}">
                                <span class="field-error">
                                    <c:out value="${passwordError}" />
                                </span>
                            </c:if>

                        </div>

                        <button type="submit"
                            class="register-submit-btn">
                            Create Account
                        </button>

                    </form>

                    <p class="register-login-text">

                        Already have an account?

                        <a href="${pageContext.request.contextPath}/login">
                            Login
                        </a>

                    </p>

                </div>

            </div>

        </div>

    </main>

    <%@ include file="/WEB-INF/views/fragment/public-footer.jsp"%>

</body>
</html>
