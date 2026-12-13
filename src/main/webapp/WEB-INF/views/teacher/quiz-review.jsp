
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quiz Review</title>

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

        .review-header,
        .question-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 20px;
        }

        .review-header h4 {
            font-weight: 600;
            margin-bottom: 12px;
        }

        .review-meta {
            display: flex;
            flex-wrap: wrap;
            gap: 18px;
            margin-top: 15px;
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

        .answer-box {
            padding: 14px;
            border: 1px solid #dadce0;
            border-radius: 8px;
            margin-top: 12px;
        }

        .student-answer {
            background: #f8f9fa;
        }

        .correct-answer {
            background: #e8f5e9;
            border-color: #198754;
        }

        .answer-label {
            font-size: 13px;
            font-weight: 600;
            color: #5f6368;
            margin-bottom: 7px;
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

        .grade-info {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 20px;
            margin-top: 15px;
        }

        .empty-answer {
            color: #6c757d;
            font-style: italic;
        }

        @media (max-width: 768px) {
            .quiz-container {
                padding: 12px;
            }

            .review-header,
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

                        <a href="${pageContext.request.contextPath}/quiz/teacher/submissions/${quiz.quizId}"
                           class="btn btn-outline-secondary">
                            <i class="bi bi-arrow-left me-1"></i>
                            Back to Submissions
                        </a>

                    </div>

                    <%-- Student and Quiz Information --%>
                    <div class="review-header">

                        <h4>
                            <i class="bi bi-clipboard-check me-2 text-primary"></i>
                            Student Quiz Review
                        </h4>

                        <div class="fw-semibold">
                            <c:out value="${quiz.title}"/>
                        </div>

                        <div class="review-meta">

                            <span>
                                <i class="bi bi-person me-1"></i>
                                <c:out value="${attempt.studentName}"/>
                            </span>

                            <span>
                                <i class="bi bi-star me-1"></i>
                                ${quiz.totalPoints} Points
                            </span>

                            <span>
                                <i class="bi bi-award me-1"></i>
                                Status: ${attempt.status}
                            </span>

                            <span>
                                <i class="bi bi-check-circle me-1"></i>
                                Total Marks:
                                <c:choose>
                                    <c:when test="${not empty attempt.totalMarks}">
                                        ${attempt.totalMarks}
                                    </c:when>
                                    <c:otherwise>
                                        Pending
                                    </c:otherwise>
                                </c:choose>
                            </span>

                        </div>
                    </div>

                    <%-- Student Answers --%>
                    <c:choose>

                        <c:when test="${not empty answerList}">

                            <c:forEach var="answer"
                                       items="${answerList}"
                                       varStatus="status">

                                <div class="question-card">

                                    <div class="d-flex justify-content-between align-items-center">

                                        <div class="question-number">
                                            Question ${status.count}
                                        </div>

                                        <div class="question-info">
                                            ${answer.questionPoints} Points
                                        </div>

                                    </div>

                                    <div class="question-text">
                                        <c:out value="${answer.questionText}"/>
                                    </div>

                                    <div class="question-info mb-3">
                                        Type:
                                        <c:out value="${answer.questionType}"/>
                                    </div>

                                    <%-- Objective Answer --%>
                                    <c:choose>

                                        <c:when test="${answer.questionType ne 'SHORT_ANSWER'}">

                                            <div class="answer-box student-answer">

                                                <div class="answer-label">
                                                    Student's Selected Answer
                                                </div>

                                                <c:choose>
                                                    <c:when test="${not empty answer.selectedOptionText}">
                                                        <c:out value="${answer.selectedOptionText}"/>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="empty-answer">
                                                            Not answered
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>

                                            </div>

                                            <div class="answer-box correct-answer">

                                                <div class="answer-label text-success">
                                                    <i class="bi bi-check-circle-fill me-1"></i>
                                                    Correct Answer
                                                </div>

                                                <c:choose>
                                                    <c:when test="${not empty answer.correctOptionText}">
                                                        <c:out value="${answer.correctOptionText}"/>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="empty-answer">
                                                            No correct option configured
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>

                                            </div>

                                            <div class="mt-3">

                                                <c:choose>

                                                    <c:when test="${answer.isCorrect eq true}">
                                                        <span class="badge bg-success">
                                                            Correct
                                                        </span>
                                                    </c:when>

                                                    <c:when test="${answer.isCorrect eq false}">
                                                        <span class="badge bg-danger">
                                                            Incorrect
                                                        </span>
                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">
                                                            Not Graded
                                                        </span>
                                                    </c:otherwise>

                                                </c:choose>

                                                <span class="small text-muted ms-2">
                                                    Marks:
                                                    <c:choose>
                                                        <c:when test="${not empty answer.marks}">
                                                            ${answer.marks} / ${answer.questionPoints}
                                                        </c:when>
                                                        <c:otherwise>
                                                            Pending
                                                        </c:otherwise>
                                                    </c:choose>
                                                </span>

                                            </div>

                                        </c:when>

                                        <%-- Short Answer --%>
                                        <c:otherwise>

                                            <div class="answer-box student-answer">

                                                <div class="answer-label">
                                                    Student's Answer
                                                </div>

                                                <c:choose>
                                                    <c:when test="${not empty answer.answerText}">
                                                        <div style="white-space: pre-wrap;"><c:out value="${answer.answerText}"/></div>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="empty-answer">
                                                            Not answered
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>

                                            </div>

<div class="grade-info">

    <c:choose>

        <%-- Allow grading only for submitted attempts with an answer --%>
        <c:when test="${attempt.status eq 'SUBMITTED'
                        and not empty answer.answerText}">

            <div class="d-flex justify-content-between align-items-center mb-3">
                <strong>
                    <i class="bi bi-pencil-square me-1"></i>
                    Teacher Grading
                </strong>

                <span class="badge bg-warning text-dark">
                    Pending / Review
                </span>
            </div>

            <form action="${pageContext.request.contextPath}/quiz/teacher/grade-answer"
                  method="post">

                <input type="hidden"
                       name="quizAnswerId"
                       value="${answer.quizAnswerId}">

                <input type="hidden"
                       name="attemptId"
                       value="${attempt.attemptId}">

                <%-- Marks --%>
                <div class="mb-3">

                    <label class="form-label fw-semibold">
                        Marks
                    </label>

                    <div class="input-group">

                        <input type="number"
                               class="form-control"
                               name="marks"
                               min="0"
                               max="${answer.questionPoints}"
                               step="0.01"
                               value="${answer.marks}"
                               placeholder="Enter marks"
                               required>

                        <span class="input-group-text">
                            / ${answer.questionPoints}
                        </span>

                    </div>

                    <div class="form-text">
                        Enter marks between 0 and
                        ${answer.questionPoints}.
                    </div>

                </div>

                <%-- Correct / Incorrect --%>
                <div class="mb-3">

                    <label class="form-label fw-semibold">
                        Answer Result
                    </label>

                    <select class="form-select"
                            name="isCorrect"
                            required>

                        <option value="">
                            Select result
                        </option>

                        <option value="true"
                                ${answer.isCorrect eq true ? 'selected' : ''}>
                            Correct
                        </option>

                        <option value="false"
                                ${answer.isCorrect eq false ? 'selected' : ''}>
                            Incorrect
                        </option>

                    </select>

                </div>

                <%-- Feedback --%>
                <div class="mb-3">

                    <label class="form-label fw-semibold">
                        Feedback
                    </label>

                    <textarea class="form-control"
                              name="feedback"
                              rows="3"
                              placeholder="Write feedback for the student..."><c:out value="${answer.feedback}"/></textarea>

                </div>

                <%-- Submit --%>
                <div class="text-end">

                    <button type="submit"
                            class="btn btn-primary">

                        <i class="bi bi-check-circle me-1"></i>
                        Save Grade

                    </button>

                </div>

            </form>

        </c:when>

        <%-- Display saved grade or pending status --%>
        <c:otherwise>

            <div class="d-flex justify-content-between align-items-center mb-2">

                <strong>
                    <i class="bi bi-pencil-square me-1"></i>
                    Teacher Grading
                </strong>

                <c:choose>

                    <c:when test="${not empty answer.marks}">
                        <span class="badge bg-success">
                            Graded
                        </span>
                    </c:when>

                    <c:otherwise>
                        <span class="badge bg-warning text-dark">
                            Pending
                        </span>
                    </c:otherwise>

                </c:choose>

            </div>

            <div class="small text-muted">

                Marks:

                <c:choose>

                    <c:when test="${not empty answer.marks}">
                        ${answer.marks} / ${answer.questionPoints}
                    </c:when>

                    <c:otherwise>
                        Not graded yet
                    </c:otherwise>

                </c:choose>

            </div>

            <c:if test="${not empty answer.isCorrect}">

                <div class="mt-2">

                    <span class="badge bg-success">
                        Correct
                    </span>

                </div>

            </c:if>

            <c:if test="${answer.isCorrect eq false}">

                <div class="mt-2">

                    <span class="badge bg-danger">
                        Incorrect
                    </span>

                </div>

            </c:if>

            <c:if test="${not empty answer.feedback}">

                <div class="mt-2">

                    <strong class="small">
                        Feedback:
                    </strong>

                    <div class="text-muted">
                        <c:out value="${answer.feedback}"/>
                    </div>

                </div>

            </c:if>

        </c:otherwise>

    </c:choose>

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
                                    No answers found for this attempt.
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
