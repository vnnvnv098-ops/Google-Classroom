
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quiz Details</title>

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

        .quiz-header,
        .question-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 20px;
        }

        .quiz-header h4 {
            font-weight: 600;
            margin-bottom: 12px;
        }

        .quiz-meta {
            display: flex;
            flex-wrap: wrap;
            gap: 18px;
            margin-top: 18px;
            color: #5f6368;
            font-size: 14px;
        }

        .question-card {
            position: relative;
        }

        .question-number {
            font-size: 16px;
            font-weight: 600;
        }

        .question-text {
            font-size: 16px;
            margin-top: 18px;
            margin-bottom: 18px;
            white-space: pre-wrap;
        }

        .option-row {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 12px 14px;
            border: 1px solid #dadce0;
            border-radius: 8px;
            margin-bottom: 10px;
        }

        .correct-option {
            background: #e8f5e9;
            border-color: #198754;
        }

        .correct-label {
            color: #198754;
            font-size: 13px;
            font-weight: 600;
            margin-left: auto;
        }

        .question-info {
            font-size: 13px;
            color: #6c757d;
        }

        .top-actions {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 12px;
            margin-bottom: 20px;
        }

        .bottom-actions {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 25px;
        }

        .empty-options {
            color: #6c757d;
            font-style: italic;
        }

        @media (max-width: 768px) {
            .quiz-container {
                padding: 12px;
            }

            .quiz-header,
            .question-card {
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

    <a href="${pageContext.request.contextPath}/quiz/teacher/list/${quiz.classroomId}"
       class="btn btn-outline-secondary">

        <i class="bi bi-arrow-left me-1"></i>
        Back to Quizzes

    </a>

    <div class="d-flex gap-2 flex-wrap">

        <%-- View Student Submissions --%>
        <a href="${pageContext.request.contextPath}/quiz/teacher/submissions/${quiz.quizId}"
           class="btn btn-outline-success">

            <i class="bi bi-people me-1"></i>
            View Submissions

        </a>

        <button type="button"
                class="btn btn-outline-primary"
                data-bs-toggle="modal"
                data-bs-target="#editQuizModal">

            <i class="bi bi-pencil me-1"></i>
            Edit Quiz

        </button>

        <button type="button"
                class="btn btn-outline-danger"
                data-bs-toggle="modal"
                data-bs-target="#deleteQuizModal">

            <i class="bi bi-trash me-1"></i>
            Delete

        </button>

    </div>

</div>

                    <%-- Quiz Information --%>
                    <div class="quiz-header">

                        <h4>
                            <i class="bi bi-ui-checks me-2 text-primary"></i>
                            <c:out value="${quiz.title}"/>
                        </h4>

                        <c:if test="${not empty quiz.instructions}">
                            <p class="text-muted mb-0">
                                <c:out value="${quiz.instructions}"/>
                            </p>
                        </c:if>

                        <div class="quiz-meta">

                            <span>
                                <i class="bi bi-star me-1"></i>
                                ${quiz.totalPoints} Points
                            </span>

                            <c:if test="${not empty quiz.timeLimitMinutes}">
                                <span>
                                    <i class="bi bi-clock me-1"></i>
                                    ${quiz.timeLimitMinutes} Minutes
                                </span>
                            </c:if>

                            <c:if test="${not empty quiz.dueDate}">
                                <span>
                                    <i class="bi bi-calendar-event me-1"></i>
                                    Due:
                                   <c:out value="${quiz.dueDate}"/>
                                </span>
                            </c:if>

                            <span>
                                <i class="bi bi-list-ol me-1"></i>
                                ${questions.size()} Questions
                            </span>

                        </div>
                    </div>

                    <%-- Questions --%>
                    <c:choose>

                        <c:when test="${not empty questions}">

                            <c:forEach var="question"
                                       items="${questions}"
                                       varStatus="status">

                                <div class="question-card">

                                    <div class="d-flex justify-content-between align-items-center">

                                        <div class="question-number">
                                            Question ${status.count}
                                        </div>

                                        <div class="question-info">
                                            ${question.points} Points
                                        </div>

                                    </div>

                                    <div class="question-text">
                                        <c:out value="${question.questionText}"/>
                                    </div>

                                    <div class="question-info mb-3">
                                        Type:
                                        <c:out value="${question.questionType}"/>
                                    </div>

                                  
<%-- Options --%>
<c:choose>
    <c:when test="${question.questionType ne 'SHORT_ANSWER'}">

        <c:forEach var="option"
                   items="${optionsMap[question.quizQuestionId]}">

            <div class="option-row ${option.correct ? 'correct-option' : ''}">

                <i class="${option.correct
                    ? 'bi bi-check-circle-fill text-success'
                    : 'bi bi-circle text-muted'}"></i>

                <span>
                    <c:out value="${option.optionText}"/>
                </span>

                <c:if test="${option.correct}">
                    <span class="correct-label">
                        Correct Answer
                    </span>
                </c:if>

            </div>

        </c:forEach>

    </c:when>

    <c:otherwise>
        <div class="alert alert-light border mb-0">
            <i class="bi bi-pencil-square me-2"></i>
            Student will enter a short answer.
        </div>
    </c:otherwise>
</c:choose>

                                </div>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="question-card text-center text-muted">
                                <i class="bi bi-inbox fs-2"></i>
                                <p class="mt-2 mb-0">
                                    No questions have been added to this quiz.
                                </p>

                                <a href="${pageContext.request.contextPath}/quiz/questions/${quiz.quizId}"
                                   class="btn btn-primary mt-3">
                                    Add Questions
                                </a>
                            </div>

                        </c:otherwise>

                    </c:choose>

                    <%-- Bottom Actions --%>
                    <div class="bottom-actions">

                        <a href="${pageContext.request.contextPath}/quiz/teacher/list/${quiz.classroomId}"
                           class="btn btn-outline-secondary">
                            Back
                        </a>

                        <a href="${pageContext.request.contextPath}/quiz/questions/${quiz.quizId}"
                           class="btn btn-primary">
                            <i class="bi bi-pencil-square me-1"></i>
                            Manage Questions
                        </a>

                    </div>

                </div>
            </div>

        </main>
    </div>

    <%-- Edit Quiz Modal --%>
    <div class="modal fade" id="editQuizModal" tabindex="-1">

        <div class="modal-dialog modal-dialog-centered">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/quiz/update"
                      method="post">

                    <div class="modal-header">
                        <h5 class="modal-title">Edit Quiz</h5>
                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"></button>
                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="quizId"
                               value="${quiz.quizId}">

                        <input type="hidden"
                               name="classroomId"
                               value="${quiz.classroomId}">

                        <div class="mb-3">
                            <label class="form-label">Quiz Title</label>
                            <input type="text"
                                   name="title"
                                   class="form-control"
                                   value="<c:out value='${quiz.title}'/>"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Instructions</label>
                            <textarea name="instructions"
                                      class="form-control"
                                      rows="3"><c:out value="${quiz.instructions}"/></textarea>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Due Date</label>
                            <input type="datetime-local"
                                   name="dueDate"
                                   class="form-control"
                                   value="${quiz.dueDate}">
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Time Limit (Minutes)</label>
                            <input type="number"
                                   name="timeLimitMinutes"
                                   class="form-control"
                                   min="0"
                                   value="${quiz.timeLimitMinutes}">
                        </div>

                    </div>

                    <div class="modal-footer">
                        <button type="button"
                                class="btn btn-secondary"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit"
                                class="btn btn-primary">
                            Save Changes
                        </button>
                    </div>

                </form>

            </div>
        </div>
    </div>

    <%-- Delete Quiz Modal --%>
    <div class="modal fade" id="deleteQuizModal" tabindex="-1">

        <div class="modal-dialog modal-dialog-centered">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/quiz/delete"
                      method="post">

                    <div class="modal-header">
                        <h5 class="modal-title">Delete Quiz</h5>
                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal"></button>
                    </div>

                    <div class="modal-body">

                        Are you sure you want to delete
                        <strong><c:out value="${quiz.title}"/></strong>?

                        <input type="hidden"
                               name="quizId"
                               value="${quiz.quizId}">

                        <input type="hidden"
                               name="classroomId"
                               value="${quiz.classroomId}">

                        <p class="text-muted small mt-2 mb-0">
                            This quiz will be moved to deleted status.
                        </p>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-secondary"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit"
                                class="btn btn-danger">
                            Delete Quiz
                        </button>

                    </div>

                </form>

            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
