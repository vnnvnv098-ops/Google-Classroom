
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>${classroom.name} - Assignments</title>

    <%-- CSS Files --%>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <%-- Dashboard Layout --%>
    <style>
        .dashboard-layout {
            display: flex;
            min-height: calc(100vh - 60px);
        }

        .main-content {
            flex: 1;
            min-width: 0;
            padding: 20px;
        }
    </style>

</head>

<body>

    <%-- Dashboard Header --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Dashboard Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <%-- Main Content --%>
        <main class="main-content">

            <div class="container mt-4">

                <%-- Page Title --%>
                <div class="mb-4">
                    <h4 class="fw-semibold">Assignments</h4>

                    <p class="text-muted mb-0">
                        View and manage your classroom assignments.
                    </p>
                </div>

                <%-- Assignment Tabs --%>
                <ul class="nav nav-tabs mb-4">

                    <li class="nav-item">
                        <a class="nav-link ${activeTab == 'assigned' ? 'active' : ''}"
                           href="${pageContext.request.contextPath}/assignment/student/list/${classroom.classroomId}?tab=assigned">

                            Assigned

                            <span class="badge bg-secondary ms-1">
                                ${assignedAssignments.size()}
                            </span>
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link ${activeTab == 'missing' ? 'active' : ''}"
                           href="${pageContext.request.contextPath}/assignment/student/list/${classroom.classroomId}?tab=missing">

                            Missing

                            <span class="badge bg-secondary ms-1">
                                ${missingAssignments.size()}
                            </span>
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link ${activeTab == 'done' ? 'active' : ''}"
                           href="${pageContext.request.contextPath}/assignment/student/list/${classroom.classroomId}?tab=done">

                            Done

                            <span class="badge bg-secondary ms-1">
                                ${doneAssignments.size()}
                            </span>
                        </a>
                    </li>

                </ul>


                <%-- Assigned Tab --%>
                <c:if test="${activeTab == 'assigned'}">

                    <c:choose>

                        <c:when test="${not empty assignedAssignments}">

                            <c:forEach var="assignment" items="${assignedAssignments}">

                                <div class="card mb-3 shadow-sm">

                                    <div class="card-body">

                                        <div class="d-flex justify-content-between align-items-start">

                                            <div>
                                                <h6 class="fw-semibold mb-2">
                                                    <i class="bi bi-file-earmark-text me-2"></i>
                                                    ${assignment.title}
                                                </h6>

                                                <p class="text-muted small mb-0">
                                                    Assigned
                                                </p>
                                            </div>

                                            <span class="badge bg-primary">
                                                Assigned
                                            </span>

                                        </div>

                                        <c:if test="${not empty assignment.dueDate}">
                                            <div class="text-muted small mt-3">

                                                <i class="bi bi-clock me-1"></i>
                                                Due: ${assignment.dueDate}

                                            </div>
                                        </c:if>

                                        <div class="mt-3">
                                            <a href="${pageContext.request.contextPath}/assignment/student/detail/${assignment.assignmentId}"
                                               class="btn btn-sm btn-outline-primary">

                                                View assignment

                                            </a>
                                        </div>

                                    </div>

                                </div>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="text-center text-muted py-5">

                                <i class="bi bi-clipboard-check fs-1"></i>

                                <p class="mt-3 mb-0">
                                    No assigned work.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </c:if>


                <%-- Missing Tab --%>
                <c:if test="${activeTab == 'missing'}">

                    <c:choose>

                        <c:when test="${not empty missingAssignments}">

                            <c:forEach var="assignment" items="${missingAssignments}">

                                <div class="card mb-3 shadow-sm">

                                    <div class="card-body">

                                        <div class="d-flex justify-content-between align-items-start">

                                            <div>
                                                <h6 class="fw-semibold mb-2">
                                                    <i class="bi bi-file-earmark-text me-2"></i>
                                                    ${assignment.title}
                                                </h6>

                                                <p class="text-danger small mb-0">
                                                    Missing
                                                </p>
                                            </div>

                                            <span class="badge bg-danger">
                                                Missing
                                            </span>

                                        </div>

                                        <c:if test="${not empty assignment.dueDate}">
                                            <div class="text-muted small mt-3">

                                                <i class="bi bi-clock me-1"></i>
                                                Due: ${assignment.dueDate}

                                            </div>
                                        </c:if>

                                        

                                    </div>

                                </div>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="text-center text-muted py-5">

                                <i class="bi bi-check-circle fs-1"></i>

                                <p class="mt-3 mb-0">
                                    No missing work.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </c:if>


                <%-- Done Tab --%>
                <c:if test="${activeTab == 'done'}">

                    <c:choose>

                        <c:when test="${not empty doneAssignments}">

                            <c:forEach var="assignment" items="${doneAssignments}">

                                <div class="card mb-3 shadow-sm">

                                    <div class="card-body">

                                        <div class="d-flex justify-content-between align-items-start">

                                            <div>
                                                <h6 class="fw-semibold mb-2">
                                                    <i class="bi bi-file-earmark-check me-2"></i>
                                                    ${assignment.title}
                                                </h6>

                                                <p class="text-success small mb-0">
                                                    Completed
                                                </p>
                                            </div>

                                            <span class="badge bg-success">
                                                Done
                                            </span>

                                        </div>

                                        <c:if test="${not empty assignment.dueDate}">
                                            <div class="text-muted small mt-3">

                                                <i class="bi bi-clock me-1"></i>
                                                Due: ${assignment.dueDate}

                                            </div>
                                        </c:if>

                                        <div class="mt-3">
                                            <a href="${pageContext.request.contextPath}/assignment/student/detail/${assignment.assignmentId}"
                                               class="btn btn-sm btn-outline-primary">

                                                View assignment

                                            </a>
                                        </div>

                                    </div>

                                </div>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="text-center text-muted py-5">

                                <i class="bi bi-inbox fs-1"></i>

                                <p class="mt-3 mb-0">
                                    No completed work.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </c:if>

            </div>

        </main>

    </div>


    <%-- Bootstrap JS --%>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
