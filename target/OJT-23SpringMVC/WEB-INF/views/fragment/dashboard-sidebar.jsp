
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<aside class="dashboard-sidebar">

    <nav class="sidebar-nav">

        <a href="${pageContext.request.contextPath}/dashboard"
           class="sidebar-link active">
            <span class="sidebar-icon">⌂</span>
            <span>Home</span>
        </a>

        <a href="${pageContext.request.contextPath}/my-classes"
           class="sidebar-link">
            <span class="sidebar-icon">▣</span>
            <span>My Classes</span>
        </a>

        <a href="${pageContext.request.contextPath}/calendar"
           class="sidebar-link">
            <span class="sidebar-icon">▦</span>
            <span>Calendar</span>
        </a>

        <div class="sidebar-divider"></div>

        <a href="${pageContext.request.contextPath}/archived-classes"
           class="sidebar-link">
            <span class="sidebar-icon">▤</span>
            <span>Archived Classes</span>
        </a>

        <a href="${pageContext.request.contextPath}/settings"
           class="sidebar-link">
            <span class="sidebar-icon">⚙</span>
            <span>Settings</span>
        </a>

    </nav>

</aside>
