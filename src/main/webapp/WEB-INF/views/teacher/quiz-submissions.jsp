
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Quiz Submissions</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        body {
            background: #f8f9fa;
        }

        .quiz-container {
            padding: 25px;
        }

        .quiz-page {
            max-width: 900px;
            margin: 10px auto;
        }

        .page-header {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 20px;
        }

        .page-header h4 {
            font-weight: 600;
            margin-bottom: 8px;
        }

        .submission-list {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 20px;
        }

        .submission-item {
            border: 1px solid #dadce0;
            border-radius: 10px;
            transition: background 0.2s;
        }

        .submission-item:hover {
            background: #f8f9fa;
        }

        .student-icon {
            width: 42px;
            height: 42px;
            border-radius: 50%;
            background: #e8f0fe;
            color: #1967d2;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
        }

        .top-actions {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 12px;
            margin-bottom: 20px;
        }

        .empty-state {
            padding: 45px 20px;
            text-align: center;
            color: #6c757d;
        }

        @media (max-width: 768px) {
            .quiz-container {
                padding: 12px;
            }

            .page-header,
            .submission-list {
                padding: 18px;
            }
        }
    </style>
</head>

<body class="dashboard-body">

    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <main class="dashboard-main">

            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork"/>
            </jsp:include>

            <div class="quiz-container">

                <div class="quiz-page">

                    <%-- Top Actions --%>
                    <div class="top-actions">

                        <a href="${pageContext.request.contextPath}/quiz/detail/${quiz.quizId}"
                           class="btn btn-outline-secondary">

                            <i class="bi bi-arrow-left me-1"></i>
                            Back to Quiz

                        </a>

                    </div>

                    <%-- Quiz Information --%>
                    <div class="page-header">

                        <h4>
                            <i class="bi bi-people me-2 text-primary"></i>
                            Student Submissions
                        </h4>

                        <div class="fw-semibold">
                            <c:out value="${quiz.title}"/>
                        </div>

                        <div class="text-muted small mt-2">
                            ${quiz.totalPoints} Points
                        </div>

                    </div>

                    <%-- Submission List --%>
                    <div class="submission-list">

                        <div class="d-flex justify-content-between align-items-center mb-3">

                            <h5 class="fw-semibold mb-0">
                                All Submissions
                            </h5>

                            <span class="text-muted small">
                                ${attemptList.size()} Students
                            </span>

                        </div>

                        <c:choose>

                            <c:when test="${not empty attemptList}">

                                <c:forEach var="attempt" items="${attemptList}">

                                    <div class="submission-item d-flex align-items-center justify-content-between p-3 mb-2">

                                        <%-- Student Information --%>
                                        <div class="d-flex align-items-center">

                                            <div class="student-icon me-3">
                                                <i class="bi bi-person"></i>
                                            </div>

                                            <div>

                                                <div class="fw-semibold">
                                                    <c:out value="${attempt.studentName}"/>
                                                </div>

                                                <small class="text-muted">
                                                    Submitted:
                                                    <c:choose>
                                                        <c:when test="${not empty attempt.submittedAt}">
                                                            <c:out value="${attempt.submittedAt}"/>
                                                        </c:when>
                                                        <c:otherwise>
                                                            Not submitted yet
                                                        </c:otherwise>
                                                    </c:choose>
                                                </small>

                                            </div>

                                        </div>

                <%-- Status, Marks and View Answers --%>
<div class="text-end">

    <c:choose>
        <c:when test="${attempt.status eq 'GRADED'}">
            <span class="badge bg-success">Graded</span>
        </c:when>

        <c:when test="${attempt.status eq 'SUBMITTED'}">
            <span class="badge bg-primary">Submitted</span>
        </c:when>

        <c:otherwise>
            <span class="badge bg-secondary">In Progress</span>
        </c:otherwise>
    </c:choose>

    <div class="small text-muted mt-2">
        Marks:
        <c:choose>
            <c:when test="${not empty attempt.totalMarks}">
                ${attempt.totalMarks}
            </c:when>
            <c:otherwise>
                Pending
            </c:otherwise>
        </c:choose>
    </div>

    <c:if test="${attempt.status eq 'SUBMITTED' or attempt.status eq 'GRADED'}">
        <a href="${pageContext.request.contextPath}/quiz/teacher/review/${attempt.attemptId}"
           class="btn btn-sm btn-outline-primary mt-2">
            <i class="bi bi-eye me-1"></i>
            View Answers
        </a>
    </c:if>

</div>
                                    </div>

                                </c:forEach>

                            </c:when>

                            <c:otherwise>

                                <div class="empty-state">

                                    <i class="bi bi-inbox fs-1"></i>

                                    <h6 class="mt-3">
                                        No submissions yet
                                    </h6>

                                    <p class="mb-0">
                                        Students have not submitted this quiz yet.
                                    </p>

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
