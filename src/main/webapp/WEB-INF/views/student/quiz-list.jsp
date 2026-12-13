
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>${classroom.name} - Quizzes</title>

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
            --gc-hover: #f8f9fa;
        }

        .top-navbar {
            min-height: 64px;
            z-index: 1020;
        }

        .quiz-list-wrap {
            max-width: 920px;
            margin: 0 auto;
        }

        .quiz-heading {
            color: var(--gc-blue);
            font-weight: 500;
            font-size: 1.5rem;
        }

        .quiz-card {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 16px 20px;
            margin-bottom: 12px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 16px;
            transition: box-shadow 0.15s ease,
                        background-color 0.15s ease;
        }

        .quiz-card:hover {
            background-color: #fcfdff;
            box-shadow: 0 1px 4px rgba(60, 64, 67, 0.18);
        }

        .quiz-card-left {
            display: flex;
            align-items: center;
            gap: 14px;
            min-width: 0;
            flex: 1;
        }

        .quiz-icon {
            width: 42px;
            height: 42px;
            min-width: 42px;
            border-radius: 50%;
            background: var(--gc-blue);
            color: #ffffff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 19px;
        }

        .quiz-title {
            font-size: 1rem;
            font-weight: 500;
            color: var(--gc-text);
            margin-bottom: 4px;
            overflow-wrap: anywhere;
        }

        .quiz-description {
            font-size: 0.85rem;
            color: var(--gc-muted);
            overflow-wrap: anywhere;
            white-space: pre-wrap;
            line-height: 1.5;
        }

        .quiz-meta {
            display: flex;
            flex-direction: column;
            align-items: flex-end;
            gap: 7px;
            font-size: 0.82rem;
            color: var(--gc-muted);
            flex-shrink: 0;
        }

        .quiz-meta span {
            white-space: nowrap;
        }

        .quiz-arrow {
            color: var(--gc-muted);
            font-size: 18px;
            margin-left: 8px;
        }

        .empty-quiz {
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            background: #ffffff;
            padding: 56px 24px;
        }

        .empty-quiz i {
            font-size: 46px;
            color: var(--gc-blue);
        }

        @media (max-width: 767.98px) {
            .quiz-card {
                align-items: flex-start;
                flex-direction: column;
            }

            .quiz-meta {
                align-items: flex-start;
                padding-left: 56px;
            }

            .quiz-card-link {
                display: block;
            }
        }
        
        .quiz-card {
    height: 100px;
    box-sizing: border-box;
    overflow: hidden;
}

.quiz-description {
    font-size: 0.85rem;
    color: var(--gc-muted);
    overflow-wrap: anywhere;
    white-space: pre-wrap;
    line-height: 1.5;

    display: -webkit-box;
    -webkit-box-orient: vertical;
    -webkit-line-clamp: 2;
    overflow: hidden;
}
    </style>
</head>

<body class="dashboard-body">

    <!-- Top Navigation -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
        <main class="dashboard-main">

            <!-- Student Classroom Header -->
            <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                <jsp:param name="activeTab" value="quiz" />
            </jsp:include>

            <div class="container py-4">
                <div class="quiz-list-wrap">

                    <!-- Quiz Heading -->
                    <div class="d-flex justify-content-between align-items-center mb-4 pb-2 border-bottom">

                        <div>
                            <h4 class="quiz-heading mb-1">
                                <i class="bi bi-ui-checks-grid me-2"></i>
                                Quizzes
                            </h4>

                            <p class="text-muted small mb-0">
                                View and complete quizzes shared by your teacher.
                            </p>
                        </div>

                    </div>

                    <!-- Quiz List -->
                    <c:choose>

                        <c:when test="${not empty quizzes}">

                            <c:forEach var="quiz" items="${quizzes}">

                                <a href="${pageContext.request.contextPath}/quiz/student/detail/${quiz.quizId}"
                                   class="text-decoration-none text-dark">

                                    <div class="quiz-card">

                                        <div class="quiz-card-left">

                                            <div class="quiz-icon">
                                                <i class="bi bi-ui-checks"></i>
                                            </div>

                                            <div class="min-w-0">

                                                <div class="quiz-title">
                                                    <c:out value="${quiz.title}" />
                                                </div>

                                                <c:if test="${not empty quiz.instructions}">
                                                    <div class="quiz-description">
                                                        <c:out value="${quiz.instructions}" />
                                                    </div>
                                                </c:if>

                                            </div>

                                        </div>

                                        <div class="quiz-meta">

                                            <span>
                                                <i class="bi bi-star me-1"></i>
                                                <c:out value="${quiz.totalPoints}" /> points
                                            </span>

                                            <span>
                                                <i class="bi bi-calendar3 me-1"></i>
                                                Due:

                                                <c:choose>
                                                    <c:when test="${not empty quiz.dueDate}">
                                                        <c:out value="${quiz.dueDate}" />
                                                    </c:when>

                                                    <c:otherwise>
                                                        No due date
                                                    </c:otherwise>
                                                </c:choose>
                                            </span>

                                            <c:if test="${not empty quiz.timeLimitMinutes
                                                          and quiz.timeLimitMinutes gt 0}">
                                                <span>
                                                    <i class="bi bi-clock me-1"></i>
                                                    <c:out value="${quiz.timeLimitMinutes}" /> minutes
                                                </span>
                                            </c:if>

                                        </div>

                                        <i class="bi bi-chevron-right quiz-arrow"></i>

                                    </div>

                                </a>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="empty-quiz text-center">

                                <i class="bi bi-ui-checks"></i>

                                <h5 class="mt-3 text-dark fw-normal">
                                    No quizzes available
                                </h5>

                                <p class="text-muted mb-0 small">
                                    Your teacher hasn't added any available quizzes yet.
                                </p>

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
