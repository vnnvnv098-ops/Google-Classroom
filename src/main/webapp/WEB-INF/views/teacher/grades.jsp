<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title><c:out value="${classroom.name}" /> - Grades</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
          rel="stylesheet">

    <style>
        body {
            background: #f8f9fa;
        }

        .grades-container {
            padding: 25px;
        }

        .grades-card {
            background: #fff;
            border-radius: 12px;
            padding: 22px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
        }

        .table th,
        .table td {
            vertical-align: middle;
            text-align: center;
            min-width: 150px;
        }

        .table th:first-child,
        .table td:first-child {
            min-width: 200px;
            text-align: left;
            position: sticky;
            left: 0;
            background: #fff;
            z-index: 1;
        }

        .student-name {
            font-weight: 600;
            color: #333;
        }

        .grade-cell {
            display: block;
            padding: 10px;
            border-radius: 8px;
            color: inherit;
            text-decoration: none;
            transition: background 0.2s;
        }

        .grade-cell:hover {
            background: #f1f3f5;
        }

        .grade-points {
            font-weight: 700;
            font-size: 15px;
        }

        .grade-status {
            font-size: 12px;
            margin-top: 4px;
        }

        .empty-cell {
            color: #adb5bd;
            font-size: 13px;
        }

        .table-responsive {
            max-height: 70vh;
            overflow: auto;
        }

        .table thead th {
            position: sticky;
            top: 0;
            background: #f1f3f5;
            z-index: 2;
        }

        .table thead th:first-child {
            z-index: 3;
            background: #f1f3f5;
        }
    </style>
</head>

<body class="dashboard-body">

    <%-- Main Dashboard Header --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Dashboard Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <%-- Main Content --%>
        <main class="dashboard-main">

            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="grades" />
            </jsp:include>

            <div class="grades-container">

                <div class="d-flex justify-content-between align-items-center mb-4">
                    <div>
                        <h3 class="fw-bold mb-1">Gradebook</h3>
                        <p class="text-muted mb-0">
                            View student grades and assignment progress.
                        </p>
                    </div>
                </div>

                <div class="grades-card">

                    <c:choose>
                        <c:when test="${empty students}">
                            <div class="text-center py-5">
                                <i class="bi bi-people fs-1 text-muted"></i>
                                <h5 class="mt-3">No students found</h5>
                                <p class="text-muted">
                                    There are no students in this classroom yet.
                                </p>
                            </div>
                        </c:when>

                        <c:when test="${empty assignments}">
                            <div class="text-center py-5">
                                <i class="bi bi-journal-text fs-1 text-muted"></i>
                                <h5 class="mt-3">No assignments found</h5>
                                <p class="text-muted">
                                    Create an assignment to start grading.
                                </p>
                            </div>
                        </c:when>

                        <c:otherwise>

                            <div class="table-responsive">

                                <table class="table table-bordered table-hover mb-0">

                                    <thead>
                                        <tr>
                                            <th>Student</th>

                                            <c:forEach var="assignment" items="${assignments}">
                                                <th>
                                                    <div class="fw-semibold">
                                                        ${assignment.title}
                                                    </div>
                                                    <small class="text-muted">
                                                        <c:choose>
                                                            <c:when test="${not empty assignment.points}">
                                                                ${assignment.points} points
                                                            </c:when>
                                                            <c:otherwise>
                                                                No points
                                                            </c:otherwise>
                                                        </c:choose>
                                                    </small>
                                                </th>
                                            </c:forEach>
                                        </tr>
                                    </thead>

                                    <tbody>

                                        <c:forEach var="student" items="${students}">

                                            <tr>
                                                <td>
                                                    <div class="student-name">
                                                        ${student.userName}
                                                    </div>
                                                </td>

                                                <c:forEach var="assignment" items="${assignments}">

                                                    <c:set var="submission"
                                                           value="${submissionMap[student.userId][assignment.assignmentId]}" />

                                                    <c:choose>

                                                        <c:when test="${empty submission}">
                                                            <td>
                                                                <span class="empty-cell">
                                                                    Not submitted
                                                                </span>
                                                            </td>
                                                        </c:when>

                                                        <c:otherwise>

                                                            <c:set var="grade"
                                                                   value="${gradeMap[submission.submissionId]}" />

                                                            <td>
                                                                <a class="grade-cell"
                                                                   href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}?tab=student-work&submissionId=${submission.submissionId}">

                                                                    <c:choose>

                                                                        <c:when test="${submission.status eq 'DRAFT'}">
                                                                            <div class="grade-status text-secondary">
                                                                                Draft
                                                                            </div>
                                                                        </c:when>

                                                                        <c:when test="${submission.status eq 'TURNED_IN' and empty grade}">
                                                                            <div class="grade-status text-warning">
                                                                                Needs grading
                                                                            </div>
                                                                        </c:when>

                                                                        <c:when test="${not empty grade and grade.returned}">
                                                                            <div class="grade-points text-success">
                                                                                ${grade.points}
                                                                                <c:if test="${not empty assignment.points}">
                                                                                    / ${assignment.points}
                                                                                </c:if>
                                                                            </div>
                                                                            <div class="grade-status text-success">
                                                                                Returned
                                                                            </div>
                                                                        </c:when>

                                                                        <c:when test="${not empty grade}">
                                                                            <div class="grade-points">
                                                                                ${grade.points}
                                                                                <c:if test="${not empty assignment.points}">
                                                                                    / ${assignment.points}
                                                                                </c:if>
                                                                            </div>
                                                                            <div class="grade-status text-primary">
                                                                                Graded
                                                                            </div>
                                                                        </c:when>

                                                                        <c:otherwise>
                                                                            <div class="grade-status text-secondary">
                                                                                ${submission.status}
                                                                            </div>
                                                                        </c:otherwise>

                                                                    </c:choose>

                                                                </a>
                                                            </td>

                                                        </c:otherwise>

                                                    </c:choose>

                                                </c:forEach>

                                            </tr>

                                        </c:forEach>

                                    </tbody>

                                </table>

                            </div>

                        </c:otherwise>
                    </c:choose>

                </div>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>