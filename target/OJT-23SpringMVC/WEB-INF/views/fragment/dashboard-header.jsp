
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="dashboard-navbar">
    <div class="dashboard-navbar-left">
        <div class="dashboard-brand">
            <span class="dashboard-brand-icon">C</span>
            <span class="dashboard-brand-name">Classroom</span>
        </div>
    </div>

    <div class="dashboard-navbar-right">
        <c:if test="${not empty sessionScope.loginUser}">
            <span class="dashboard-user-name">
                ${sessionScope.loginUser.name}
            </span>

            <a href="${pageContext.request.contextPath}/logout"
               class="dashboard-logout-btn">
                Logout
            </a>
        </c:if>
    </div>
</header>
