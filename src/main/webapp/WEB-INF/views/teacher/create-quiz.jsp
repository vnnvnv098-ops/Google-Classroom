
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Create Quiz - ${classroom.name}</title>

    <%-- Common CSS --%>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <%-- Bootstrap --%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
          rel="stylesheet">

    <style>
        body {
            background: #f8f9fa;
        }

        .quiz-container {
            padding: 25px;
        }

        .quiz-page {
            max-width: 850px;
            margin: 10px auto;
        }

        .quiz-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 28px;
        }

        .quiz-title {
            border: none;
            border-bottom: 2px solid #1a73e8;
            border-radius: 0;
            font-size: 24px;
            font-weight: 500;
            padding: 12px 0;
        }

        .quiz-title:focus {
            box-shadow: none;
        }

        .form-label {
            font-weight: 500;
            color: #3c4043;
        }

        .form-control {
            border-radius: 8px;
            padding: 11px 12px;
        }

        .quiz-actions {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 25px;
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

            <%-- Teacher Classroom Header --%>
            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork"/>
            </jsp:include>

            <div class="quiz-container">

                <div class="quiz-page">

                    <%-- Back Button --%>
                    <div class="mb-3">
                        <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork"
                           class="text-decoration-none text-secondary">

                            <i class="bi bi-arrow-left me-2"></i>
                            Back to Classwork
                        </a>
                    </div>

                    <%-- Create Quiz Form --%>
                    <form action="${pageContext.request.contextPath}/quiz/create"
                          method="post">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div class="quiz-card">

                            <div class="d-flex align-items-center mb-4">

                                <div class="rounded-circle bg-primary-subtle
                                            text-primary p-3 me-3">

                                    <i class="bi bi-ui-checks fs-4"></i>
                                </div>

                                <div>
                                    <h4 class="mb-1">Create Quiz</h4>

                                    <small class="text-muted">
                                        ${classroom.name}
                                    </small>
                                </div>

                            </div>

                            <hr>

                            <%-- Quiz Title --%>
                            <div class="mb-4">

                                <label for="title"
                                       class="form-label">

                                    Quiz Title
                                    <span class="text-danger">*</span>

                                </label>

                                <input type="text"
                                       class="form-control quiz-title"
                                       id="title"
                                       name="title"
                                       placeholder="Enter quiz title"
                                       maxlength="255"
                                       required>

                            </div>

                            <%-- Instructions --%>
                            <div class="mb-4">

                                <label for="instructions"
                                       class="form-label">
                                    Instructions
                                </label>

                                <textarea class="form-control"
                                          id="instructions"
                                          name="instructions"
                                          rows="5"
                                          placeholder="Add instructions for students..."></textarea>

                            </div>

                            <%-- Due Date --%>
                            <div class="mb-4">

                                <label for="dueDate"
                                       class="form-label">
                                    Due Date
                                </label>

                                <input type="datetime-local"
                                       class="form-control"
                                       id="dueDate"
                                       name="dueDate">

                            </div>

                            <%-- Time Limit --%>
                            <div class="mb-3">

                                <label for="timeLimitMinutes"
                                       class="form-label">
                                    Time Limit (Minutes)
                                </label>

                                <input type="number"
                                       class="form-control"
                                       id="timeLimitMinutes"
                                       name="timeLimitMinutes"
                                       min="1"
                                       placeholder="Leave empty for no time limit">

                                <small class="text-muted">
                                    Leave empty if the quiz has no time limit.
                                </small>

                            </div>

                        </div>

                        <%-- Action Buttons --%>
                        <div class="quiz-actions">

                            <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork"
                               class="btn btn-outline-secondary px-4">

                                Cancel
                            </a>

                            <button type="submit"
                                    class="btn btn-primary px-4">

                                <i class="bi bi-check-lg me-1"></i>
                                Create Quiz

                            </button>

                        </div>

                    </form>

                </div>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
