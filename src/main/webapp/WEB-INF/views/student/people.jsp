<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title><c:out value="${classroom.name}" /> - People</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        :root {
            --gc-blue: #1a73e8;
            --gc-blue-soft: #e8f0fe;
            --gc-border: #dadce0;
            --gc-text: #202124;
            --gc-muted: #5f6368;
        }

        .top-navbar {
            min-height: 64px;
            z-index: 1020;
        }

        .people-layout {
            max-width: 960px;
            margin: 0 auto;
        }

        .gc-panel {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 22px;
            margin-bottom: 20px;
        }

        .people-section-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding-bottom: 14px;
            margin-bottom: 12px;
            border-bottom: 1px solid var(--gc-border);
        }

        .people-section-header h4 {
            color: var(--gc-blue);
            font-size: 1.2rem;
            font-weight: 500;
            margin: 0;
        }

        .people-count {
            color: var(--gc-muted);
            font-size: 0.875rem;
            font-weight: 500;
        }

        .person-row {
            display: flex;
            align-items: center;
            padding: 12px 10px;
            border-bottom: 1px solid #f1f3f4;
            border-radius: 6px;
            transition: background-color 0.15s ease;
        }

        .person-row:hover {
            background-color: #f8f9fa;
        }

        .person-row:last-child {
            border-bottom: none;
        }

        .person-avatar {
            width: 40px;
            height: 40px;
            min-width: 40px;
            border-radius: 50%;
            background-color: var(--gc-blue-soft);
            color: var(--gc-blue);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 0.95rem;
            font-weight: 600;
            margin-right: 14px;
        }

        .student-avatar {
            background-color: #e6f4ea;
            color: #188038;
        }

        .person-name {
            font-size: 0.95rem;
            font-weight: 500;
            color: var(--gc-text);
            margin: 0;
        }

        .empty-state {
            padding: 28px 16px;
            text-align: center;
            color: var(--gc-muted);
            font-size: 0.9rem;
        }

        .empty-state i {
            font-size: 28px;
            color: var(--gc-muted);
            display: block;
            margin-bottom: 8px;
        }

        @media (max-width: 576px) {
            .gc-panel {
                padding: 16px;
            }
        }
    </style>
</head>

<body class="dashboard-body">

    <%-- Top Navbar --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <%-- Main Content --%>
        <main class="dashboard-main">

            <%-- Classroom Tabs --%>
            <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                <jsp:param name="activeTab" value="people" />
            </jsp:include>

            <div class="container py-4">
<div class="people-layout">
                    <%-- Teachers Section --%>
                    <div class="gc-panel">

                        <div class="people-section-header">
                            <h4>
                                <i class="bi bi-person-badge me-2"></i>Teachers
                            </h4>

                            <span class="people-count">
                                ${fn:length(teachers)}
                                <c:choose>
                                    <c:when test="${fn:length(teachers) == 1}">
                                        teacher
                                    </c:when>
                                    <c:otherwise>
                                        teachers
                                    </c:otherwise>
                                </c:choose>
                            </span>
                        </div>

                        <c:choose>
                            <c:when test="${not empty teachers}">
                                <c:forEach var="person" items="${teachers}">
                                    <div class="person-row">
                                        <div class="person-avatar">
                                            <c:choose>
                                                <c:when test="${not empty person.userName}">
                                                    ${fn:toUpperCase(fn:substring(person.userName, 0, 1))}
                                                </c:when>
                                                <c:otherwise>
                                                    ?
                                                </c:otherwise>
                                            </c:choose>
                                        </div>

                                        <p class="person-name">
                                            <c:out value="${person.userName}" />
                                        </p>
                                    </div>
                                </c:forEach>
                            </c:when>

                            <c:otherwise>
                                <div class="empty-state">
                                    <i class="bi bi-people"></i>
                                    No teachers found.
                                </div>
                            </c:otherwise>
                        </c:choose>

                    </div>

                    <%-- Students Section --%>
                    <div class="gc-panel">

                        <div class="people-section-header">
                            <h4>
                                <i class="bi bi-mortarboard me-2"></i>Students
                            </h4>

                            <span class="people-count">
                                ${fn:length(students)}
                                <c:choose>
                                    <c:when test="${fn:length(students) == 1}">
                                        student
                                    </c:when>
                                    <c:otherwise>
                                        students
                                    </c:otherwise>
                                </c:choose>
                            </span>
                        </div>

                        <c:choose>
                            <c:when test="${not empty students}">
                                <c:forEach var="person" items="${students}">
                                    <div class="person-row">
                                        <div class="person-avatar student-avatar">
                                            <c:choose>
                                               <c:when test="${not empty person.userName}">
    ${fn:toUpperCase(fn:substring(person.userName, 0, 1))}
</c:when>
                                                <c:otherwise>
                                                    ?
                                                </c:otherwise>
                                            </c:choose>
                                        </div>

                                        <p class="person-name">
<c:out value="${person.userName}" />                                        </p>
                                    </div>
                                </c:forEach>
                            </c:when>

                            <c:otherwise>
                                <div class="empty-state">
                                    <i class="bi bi-person"></i>
                                    No students have joined this class yet.
                                </div>
                            </c:otherwise>
                        </c:choose>

                    </div>

                </div>
            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>