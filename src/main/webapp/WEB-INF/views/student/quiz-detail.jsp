
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>${quiz.title} - Quiz Details</title>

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
            background-color: #f8f9fa;
            color: #202124;
        }

        .quiz-detail-container {
            max-width: 920px;
            margin: 0 auto;
            padding: 32px 20px;
        }

        .quiz-detail-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            overflow: hidden;
        }

        .quiz-detail-header {
            background: #1a73e8;
            color: white;
            padding: 28px 30px;
        }

        .quiz-detail-header h2 {
            font-size: 25px;
            font-weight: 500;
            margin-bottom: 8px;
        }

        .quiz-detail-body {
            padding: 30px;
        }

        .quiz-info-item {
            display: flex;
            align-items: flex-start;
            gap: 14px;
            padding: 16px 0;
            border-bottom: 1px solid #eee;
        }

        .quiz-info-item:last-child {
            border-bottom: none;
        }

        .quiz-info-icon {
            width: 40px;
            height: 40px;
            min-width: 40px;
            border-radius: 50%;
            background: #e8f0fe;
            color: #1a73e8;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
        }

        .quiz-info-label {
            color: #5f6368;
            font-size: 13px;
            margin-bottom: 4px;
        }

        .quiz-info-value {
            color: #202124;
            font-size: 15px;
            font-weight: 500;
            overflow-wrap: anywhere;
        }

        .quiz-instructions {
            background: #f8f9fa;
            border-radius: 8px;
            padding: 18px;
            margin-top: 20px;
        }

        .quiz-action-area {
            border-top: 1px solid #eee;
            padding: 22px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 15px;
            flex-wrap: wrap;
        }

        .quiz-status {
            font-size: 14px;
            color: #5f6368;
        }

        .btn-start-quiz {
            background: #1a73e8;
            color: white;
            border: none;
            border-radius: 6px;
            padding: 10px 24px;
            font-weight: 500;
        }

        .btn-start-quiz:hover {
            background: #1557b0;
            color: white;
        }

        .btn-back {
            color: #1a73e8;
            text-decoration: none;
            font-weight: 500;
        }

        .btn-back:hover {
            text-decoration: underline;
        }

        @media (max-width: 576px) {
            .quiz-detail-container {
                padding: 20px 12px;
            }

            .quiz-detail-header,
            .quiz-detail-body {
                padding: 22px 18px;
            }

            .quiz-action-area {
                padding: 20px 18px;
                align-items: stretch;
            }

            .quiz-action-area .btn,
            .quiz-action-area form {
                width: 100%;
            }
        }
    </style>
</head>

<body>

    <%-- Dashboard Header --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Dashboard Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <main class="main-content">

            <%-- Student Classroom Header --%>
            <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                <jsp:param name="activeTab" value="quiz" />
            </jsp:include>

            <div class="quiz-detail-container">

                <%-- Back To Quiz List --%>
                <div class="mb-4">
                    <a class="btn-back"
                       href="${pageContext.request.contextPath}/quiz/student/classroom/${classroom.classroomId}">
                        <i class="bi bi-arrow-left me-2"></i>
                        Back to Quizzes
                    </a>
                </div>

                <%-- Quiz Detail Card --%>
                <div class="quiz-detail-card">

                    <%-- Header --%>
                    <div class="quiz-detail-header">
                        <div class="mb-2">
                            <i class="bi bi-ui-checks-grid fs-4"></i>
                        </div>

                        <h2>${quiz.title}</h2>

                        <div class="small opacity-75">
                            Quiz Details
                        </div>
                    </div>

                    <%-- Quiz Information --%>
                    <div class="quiz-detail-body">

                        <h5 class="mb-3">Quiz Information</h5>

                        <%-- Total Points --%>
                        <div class="quiz-info-item">
                            <div class="quiz-info-icon">
                                <i class="bi bi-star"></i>
                            </div>

                            <div>
                                <div class="quiz-info-label">
                                    Total Points
                                </div>

                                <div class="quiz-info-value">
                                    ${quiz.totalPoints} points
                                </div>
                            </div>
                        </div>

                        <%-- Due Date --%>
                        <div class="quiz-info-item">
                            <div class="quiz-info-icon">
                                <i class="bi bi-calendar-event"></i>
                            </div>

                            <div>
                                <div class="quiz-info-label">
                                    Due Date
                                </div>

                                <div class="quiz-info-value">
                                    <c:choose>
                                        <c:when test="${not empty quiz.dueDate}">
                                            ${quiz.dueDate}
                                        </c:when>
                                        <c:otherwise>
                                            No due date
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>

                        <%-- Time Limit --%>
                        <div class="quiz-info-item">
                            <div class="quiz-info-icon">
                                <i class="bi bi-clock"></i>
                            </div>

                            <div>
                                <div class="quiz-info-label">
                                    Time Limit
                                </div>

                                <div class="quiz-info-value">
                                    <c:choose>
                                        <c:when test="${quiz.timeLimitMinutes ne null and quiz.timeLimitMinutes gt 0}">
                                            ${quiz.timeLimitMinutes} minutes
                                        </c:when>
                                        <c:otherwise>
                                            No time limit
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>

                        <%-- Instructions --%>
                        <div class="quiz-instructions">
                            <h6 class="mb-2">
                                <i class="bi bi-info-circle me-2 text-primary"></i>
                                Instructions
                            </h6>

                            <div class="text-secondary"
                                 style="white-space: pre-line;">
                                <c:choose>
                                    <c:when test="${not empty quiz.instructions}">
                                        <c:out value="${quiz.instructions}" />
                                    </c:when>
                                    <c:otherwise>
                                        No additional instructions.
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>

                    </div>

                    <%-- Quiz Action Area --%>
                    <div class="quiz-action-area">

                        <div class="quiz-status">

                            <c:choose>

                                <c:when test="${empty existingAttempt}">
                                    <i class="bi bi-info-circle me-1"></i>
                                    You have not started this quiz yet.
                                </c:when>

                                <c:when test="${existingAttempt.status eq 'IN_PROGRESS'}">
                                    <span class="text-primary">
                                        <i class="bi bi-pencil-square me-1"></i>
                                        Your quiz is in progress.
                                    </span>
                                </c:when>

                                <c:when test="${existingAttempt.status eq 'SUBMITTED'}">
                                    <span class="text-success">
                                        <i class="bi bi-check-circle me-1"></i>
                                        Your quiz has been submitted.
                                    </span>
                                </c:when>

                                <c:when test="${existingAttempt.status eq 'GRADED'}">
                                    <span class="text-success">
                                        <i class="bi bi-award me-1"></i>
                                        Your quiz has been graded.
                                    </span>
                                </c:when>

                                <c:otherwise>
                                    Quiz Status: ${existingAttempt.status}
                                </c:otherwise>

                            </c:choose>

                        </div>

                        <div>

                            <c:choose>

                                <%-- Start Quiz --%>
                                <c:when test="${empty existingAttempt}">

                                    <form action="${pageContext.request.contextPath}/quiz/student/start"
                                          method="post">

                                        <input type="hidden"
                                               name="quizId"
                                               value="${quiz.quizId}">

                                        <button type="submit"
                                                class="btn btn-start-quiz">

                                            <i class="bi bi-play-fill me-1"></i>
                                            Start Quiz

                                        </button>

                                    </form>

                                </c:when>

                                <%-- Continue Quiz --%>
                                <c:when test="${existingAttempt.status eq 'IN_PROGRESS'}">

                                    <a href="${pageContext.request.contextPath}/quiz/student/attempt/${existingAttempt.attemptId}"
                                       class="btn btn-start-quiz">

                                        <i class="bi bi-arrow-right-circle me-1"></i>
                                        Continue Quiz

                                    </a>

                                </c:when>

                                <%-- Submitted / Graded --%>
                                <c:when test="${existingAttempt.status eq 'SUBMITTED'
                                               or existingAttempt.status eq 'GRADED'}">

                                    <a href="${pageContext.request.contextPath}/quiz/student/attempt-status/${existingAttempt.attemptId}"
                                       class="btn btn-start-quiz">

                                        <i class="bi bi-eye me-1"></i>

                                        <c:choose>
                                            <c:when test="${existingAttempt.status eq 'GRADED'}">
                                                View Result
                                            </c:when>
                                            <c:otherwise>
                                                View Submission
                                            </c:otherwise>
                                        </c:choose>

                                    </a>

                                </c:when>

                            </c:choose>

                        </div>

                    </div>

                </div>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
