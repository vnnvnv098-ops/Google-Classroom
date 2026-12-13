<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Quiz Submitted - ${quiz.title}</title>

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

        .dashboard-layout {
            display: flex;
            align-items: flex-start;
            width: 100%;
            overflow-x: hidden;
        }

        .dashboard-layout > aside,
        .dashboard-layout > nav,
        .dashboard-layout > .sidebar {
            flex-shrink: 0;
        }

        .dashboard-main {
            flex: 1 1 auto;
            min-width: 0;
            background: #f8f9fa;
            color: var(--gc-text);
        }

        .result-container {
            max-width: 750px;
            margin: 48px auto;
            padding: 0 18px;
        }

        .result-card {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 12px;
            padding: 40px 25px;
            text-align: center;
        }

        .success-icon {
            font-size: 65px;
            color: #188038;
        }

        .result-title {
            font-size: 26px;
            font-weight: 600;
            margin-top: 15px;
            color: var(--gc-text);
        }

        .result-text {
            color: var(--gc-muted);
            margin-top: 12px;
        }

        .score {
            font-size: 32px;
            font-weight: 600;
            color: var(--gc-blue);
            margin: 20px 0;
        }

        .btn-primary-custom {
            background: var(--gc-blue);
            color: #ffffff;
            padding: 10px 25px;
            border-radius: 6px;
            text-decoration: none;
            display: inline-block;
            transition: background-color 0.15s ease;
        }

        .btn-primary-custom:hover {
            background: #1558b0;
            color: #ffffff;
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

            <div class="result-container">

                <div class="result-card">

                    <c:choose>

                        <c:when test="${resultReleased}">
                            <i class="bi bi-check-circle-fill success-icon"></i>

                            <h3 class="result-title">
                                Quiz Graded Successfully!
                            </h3>

                            <p class="result-text">
                                Your quiz has been graded. You can now view your result.
                            </p>

                            <div class="score">
                                ${totalMarks} / ${quiz.totalPoints}
                            </div>

                            <p class="text-muted">
                                Your score
                            </p>
                        </c:when>

                        <c:otherwise>
                            <i class="bi bi-send-check success-icon"></i>

                            <h3 class="result-title">
                                Quiz Submitted Successfully!
                            </h3>

                            <p class="result-text">
                                Your answers have been submitted successfully.
                            </p>

                            <p class="text-muted mt-3">
                                Your result will be available after your teacher grades the quiz.
                            </p>

                            <span class="badge bg-warning text-dark mt-2">
                                Waiting for grading
                            </span>
                        </c:otherwise>

                    </c:choose>

                    <hr class="my-4">

                    <h5>${quiz.title}</h5>

                    <p class="text-muted mb-4">
                        Submission Status:
                        <strong>${attempt.status}</strong>
                    </p>

                    <a href="${pageContext.request.contextPath}/quiz/student/classroom/${classroom.classroomId}"
                       class="btn-primary-custom">
                        <i class="bi bi-arrow-left me-1"></i>
                        Back to Quizzes
                    </a>

                </div>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>