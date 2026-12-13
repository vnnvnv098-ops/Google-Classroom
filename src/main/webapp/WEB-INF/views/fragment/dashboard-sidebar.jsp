<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<style>
    .dashboard-sidebar {
        position: fixed !important;
        top: 64px;
        left: 0;
        width: 230px !important;
        min-width: 230px !important;
        max-width: 230px !important;
        height: calc(100vh - 64px);
        overflow-y: auto;
        overflow-x: hidden;
        box-sizing: border-box;
        flex: 0 0 230px;
        z-index: 1000;
    }

    .dashboard-sidebar,
    .dashboard-sidebar * {
        box-sizing: border-box;
    }

    .dashboard-sidebar .sidebar-nav,
    .dashboard-sidebar .sidebar-dropdown,
    .dashboard-sidebar .sidebar-sub-dropdown {
        width: 100%;
        min-width: 0;
        max-width: 100%;
    }

    .dashboard-sidebar .sidebar-link {
        display: flex;
        align-items: center;
        width: 100%;
        min-width: 0;
        max-width: 100%;
        overflow: hidden;
    }

    .dashboard-sidebar .sidebar-link span:not(.sidebar-icon) {
        min-width: 0;
        overflow: hidden;
        white-space: nowrap;
        text-overflow: ellipsis;
    }

    .dashboard-sidebar .sidebar-icon {
        flex-shrink: 0;
    }

    body:has(.dashboard-sidebar) .dashboard-main,
    body:has(.dashboard-sidebar) .main-content,
    body:has(.dashboard-sidebar) .dashboard-layout > .container-fluid {
        margin-left: 230px !important;
        width: calc(100% - 230px) !important;
        max-width: calc(100% - 230px) !important;
        box-sizing: border-box;
    }

    body:has(.dashboard-sidebar) .dashboard-navbar ~ .dashboard-layout,
    body:has(.dashboard-sidebar) .dashboard-navbar ~ main,
    body:has(.dashboard-sidebar) .dashboard-navbar ~ .main-content {
        padding-top: 64px;
    }
</style>

<aside class="dashboard-sidebar">

    <nav class="sidebar-nav">

        <a href="${pageContext.request.contextPath}/dashboard"
           class="sidebar-link active">
            <span class="sidebar-icon">⌂</span>
            <span>Home</span>
        </a>

        <!-- My Classes -->
        <details class="sidebar-dropdown">

            <summary class="sidebar-link">
                <span class="sidebar-icon">▣</span>
                <span>My Classes</span>
                <i class="bi bi-chevron-down ms-auto"></i>
            </summary>

            <!-- Teaching Classes -->
            <c:if test="${not empty teachingClasses}">

                <details class="sidebar-sub-dropdown">

                    <summary class="sidebar-link">
                        <i class="bi bi-person-video3"></i>
                        <span>Teaching</span>
                        <i class="bi bi-chevron-down ms-auto"></i>
                    </summary>

                    <c:forEach var="member" items="${teachingClasses}">

                        <a href="${pageContext.request.contextPath}/classroom/${member.classroom.classroomId}"
                           class="sidebar-link sidebar-class-link">

                            <span class="sidebar-icon">▣</span>
                            <span>${member.classroom.name}</span>

                        </a>

                    </c:forEach>

                </details>

            </c:if>

            <!-- Enrolled Classes -->
            <c:if test="${not empty enrolledClasses}">

                <details class="sidebar-sub-dropdown">

                    <summary class="sidebar-link">
                        <i class="bi bi-mortarboard"></i>
                        <span>Enrolled</span>
                        <i class="bi bi-chevron-down ms-auto"></i>
                    </summary>

                    <c:forEach var="member" items="${enrolledClasses}">

                        <a href="${pageContext.request.contextPath}/classroom/${member.classroom.classroomId}"
                           class="sidebar-link sidebar-class-link">

                            <span class="sidebar-icon">▣</span>
                            <span>${member.classroom.name}</span>

                        </a>

                    </c:forEach>

                </details>

            </c:if>

        </details>

      

        <div class="sidebar-divider"></div>

        <a href="${pageContext.request.contextPath}/archived-classes"
           class="sidebar-link">
            <i class="bi bi-archive"></i>
            <span>Archived Classes</span>
        </a>

       

    </nav>

</aside>