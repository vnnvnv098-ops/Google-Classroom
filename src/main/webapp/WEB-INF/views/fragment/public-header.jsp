
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- Navigation Bar -->
<header class="navbar">

    <div class="navbar-container">

        <div class="brand">
            <span class="brand-icon">C</span>
            <span class="brand-name">Classroom</span>
        </div>

        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/#home">Home</a>
            <a href="${pageContext.request.contextPath}/#features">Features</a>
            <a href="${pageContext.request.contextPath}/#about">About</a>
        </nav>

        <div class="nav-actions">

            <c:choose>

                <%-- User is logged in --%>
               <c:when test="${not empty sessionScope.loginUser}">
    <span class="user-name">
        Hello, ${sessionScope.loginUser.name}
    </span>

    <a href="${pageContext.request.contextPath}/dashboard"
       class="login-btn">
        Dashboard
    </a>

    <a href="${pageContext.request.contextPath}/logout"
       class="login-btn">
        Logout
    </a>
</c:when>

                <%-- User is not logged in --%>
                <c:otherwise>

                    <a href="${pageContext.request.contextPath}/login"
                       class="login-btn">
                        Login
                    </a>

                    <a href="${pageContext.request.contextPath}/register"
                       class="signup-btn">
                        Sign up
                    </a>

                </c:otherwise>

            </c:choose>

        </div>

    </div>

</header>
