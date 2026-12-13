
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>${quiz.title} - Quiz Attempt</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
          
            <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">
          

    <style>
        body {
            background: #f8f9fa;
            color: #202124;
            font-family: Arial, sans-serif;
        }

        .quiz-container {
            max-width: 900px;
            margin: 30px auto;
            padding: 0 18px;
        }

        .quiz-header,
        .question-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 10px;
            margin-bottom: 20px;
        }

        .quiz-header {
            padding: 25px;
            border-top: 6px solid #1a73e8;
        }

        .question-card {
            padding: 22px;
        }

        .question-title {
            font-size: 17px;
            font-weight: 600;
            margin-bottom: 18px;
            white-space: pre-wrap;
        }

        .question-meta {
            color: #5f6368;
            font-size: 13px;
        }

        .option-item {
            display: block;
            padding: 12px 15px;
            border: 1px solid #dadce0;
            border-radius: 8px;
            margin-bottom: 10px;
            cursor: pointer;
            transition: .2s;
        }

        .option-item:hover {
            background: #f1f6fe;
            border-color: #1a73e8;
        }

        .option-item input {
            margin-right: 10px;
        }

        .answer-text {
            min-height: 120px;
            resize: vertical;
        }

        .save-status {
            font-size: 13px;
            color: #5f6368;
        }

        .submit-area {
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 12px;
            margin: 25px 0 45px;
        }

        .btn-submit {
            background: #1a73e8;
            color: white;
            border: none;
            padding: 10px 24px;
            border-radius: 6px;
        }

        .btn-submit:hover {
            background: #1558b0;
            color: white;
        }

        .back-link {
            color: #1a73e8;
            text-decoration: none;
        }

        @media (max-width: 576px) {
            .submit-area {
                align-items: stretch;
                flex-direction: column;
            }
        }
    </style>
</head>

<body>

<jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

<div class="container-fluid">
    <div class="row">
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <main class="col">
            <div class="quiz-container">

                <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                    <jsp:param name="activeTab" value="quiz" />
                </jsp:include>

                <div class="quiz-header">
                    <a class="back-link"
                       href="${pageContext.request.contextPath}/quiz/student/classroom/${classroom.classroomId}">
                        <i class="bi bi-arrow-left"></i> Back to Quizzes
                    </a>

                    <h3 class="mt-3 mb-2">${quiz.title}</h3>

                    <div class="question-meta mb-3">
                        <span class="me-3">
                            <i class="bi bi-star"></i>
                            ${quiz.totalPoints} points
                        </span>

                        <c:if test="${quiz.timeLimitMinutes != null && quiz.timeLimitMinutes > 0}">
                            <span>
                                <i class="bi bi-clock"></i>
                                ${quiz.timeLimitMinutes} minutes
                            </span>
                        </c:if>
                    </div>

                    <c:if test="${not empty quiz.instructions}">
                        <hr>
                        <div style="white-space: pre-wrap;">${quiz.instructions}</div>
                    </c:if>
                </div>

                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h5 class="mb-0">Questions</h5>
                    <span class="question-meta">
                        ${questions.size()} questions
                    </span>
                </div>

                <c:if test="${empty questions}">
                    <div class="alert alert-info">
                        No questions available in this quiz.
                    </div>
                </c:if>

                <c:forEach items="${questions}" var="question" varStatus="status">

                    <div class="question-card"
                         data-question-id="${question.quizQuestionId}">

                        <div class="d-flex justify-content-between align-items-start">
                            <div class="question-title">
                                ${status.index + 1}. ${question.questionText}
                            </div>

                            <span class="badge bg-light text-dark border">
                                ${question.points} points
                            </span>
                        </div>

                        <div class="question-meta mb-3">
                            <c:choose>
                                <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'}">
                                    Multiple Choice
                                </c:when>
                                <c:when test="${question.questionType eq 'TRUE_FALSE'}">
                                    True / False
                                </c:when>
                                <c:when test="${question.questionType eq 'SHORT_ANSWER'}">
                                    Short Answer
                                </c:when>
                                <c:otherwise>
                                    ${question.questionType}
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <c:set var="savedAnswer"
                               value="${answerMap[question.quizQuestionId]}" />

                        <c:choose>

                            <%-- Multiple Choice and True/False --%>
                            <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'
                                            || question.questionType eq 'TRUE_FALSE'}">

                                <c:forEach items="${optionsMap[question.quizQuestionId]}"
                                           var="option">

                                    <label class="option-item">
                                        <input type="radio"
                                               name="answer-${question.quizQuestionId}"
                                               class="quiz-option"
                                               value="${option.quizOptionId}"
                                               data-question-id="${question.quizQuestionId}"
                                               <c:if test="${savedAnswer.quizOptionId eq option.quizOptionId}">
                                                   checked
                                               </c:if>>
                                        ${option.optionText}
                                    </label>

                                </c:forEach>

                                <c:if test="${empty optionsMap[question.quizQuestionId]}">
                                    <div class="text-muted small">
                                        No options available.
                                    </div>
                                </c:if>

                            </c:when>

                            <%-- Short Answer --%>
                            <c:when test="${question.questionType eq 'SHORT_ANSWER'}">

                                <textarea class="form-control answer-text quiz-text-answer"
                                          rows="4"
                                          placeholder="Type your answer here..."
                                          data-question-id="${question.quizQuestionId}">${savedAnswer.answerText}</textarea>

                            </c:when>

                        </c:choose>

                        <div class="save-status mt-3"
                             id="save-status-${question.quizQuestionId}">
                            <i class="bi bi-cloud-check"></i>
                            Answer saved
                        </div>

                    </div>

                </c:forEach>

                <div class="submit-area">
                    <span class="save-status" id="overall-save-status">
                        <i class="bi bi-cloud-check"></i>
                        Your answers are saved automatically.
                    </span>

                    <form id="submitQuizForm"
                          method="post"
                          action="${pageContext.request.contextPath}/quiz/student/submit">

                        <input type="hidden"
                               name="attemptId"
                               value="${attempt.attemptId}">

                        <button type="submit" class="btn-submit" id="submitQuizButton">
                            Submit Quiz <i class="bi bi-send ms-1"></i>
                        </button>
                    </form>
                </div>

            </div>
        </main>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
    const contextPath = '${pageContext.request.contextPath}';
    const attemptId = '${attempt.attemptId}';

    const csrfTokenElement = document.querySelector('meta[name="_csrf"]');
    const csrfHeaderElement = document.querySelector('meta[name="_csrf_header"]');

    const csrfToken = csrfTokenElement ? csrfTokenElement.content : null;
    const csrfHeader = csrfHeaderElement ? csrfHeaderElement.content : null;

    const saveTimers = {};

    function showSaveStatus(questionId, message, isError) {
        const status = document.getElementById('save-status-' + questionId);

        if (!status) return;

        status.innerHTML = isError
            ? '<i class="bi bi-exclamation-circle"></i> ' + message
            : '<i class="bi bi-cloud-check"></i> ' + message;

        status.style.color = isError ? '#dc3545' : '#5f6368';
    }

    async function saveAnswer(questionId, optionId, answerText) {
        showSaveStatus(questionId, 'Saving...', false);

        const formData = new URLSearchParams();
        formData.append('attemptId', attemptId);
        formData.append('quizQuestionId', questionId);

        if (optionId) {
            formData.append('quizOptionId', optionId);
        }

        if (answerText !== null) {
            formData.append('answerText', answerText);
        }

        const headers = {
            'Content-Type': 'application/x-www-form-urlencoded',
            'X-Requested-With': 'XMLHttpRequest'
        };

        if (csrfToken && csrfHeader) {
            headers[csrfHeader] = csrfToken;
        }

        try {
            const response = await fetch(contextPath + '/quiz/student/answer', {
                method: 'POST',
                headers: headers,
                body: formData
            });

            const result = await response.json();

            if (!response.ok || !result.success) {
                throw new Error(result.message || 'Unable to save answer.');
            }

            showSaveStatus(questionId, 'Answer saved', false);

        } catch (error) {
            showSaveStatus(questionId, 'Save failed. Please try again.', true);
            console.error(error);
        }
    }

    // Save selected option immediately
    document.querySelectorAll('.quiz-option').forEach(function(input) {
        input.addEventListener('change', function() {
            const questionId = this.dataset.questionId;
            saveAnswer(questionId, this.value, null);
        });
    });

    // Save short answer after typing stops
    document.querySelectorAll('.quiz-text-answer').forEach(function(textarea) {
        textarea.addEventListener('input', function() {
            const questionId = this.dataset.questionId;
            const answerText = this.value;

            clearTimeout(saveTimers[questionId]);

            showSaveStatus(questionId, 'Waiting to save...', false);

            saveTimers[questionId] = setTimeout(function() {
                saveAnswer(questionId, null, answerText);
            }, 700);
        });
    });

    // Confirm before submitting
    document.getElementById('submitQuizForm').addEventListener('submit', function(event) {
        const confirmed = confirm(
            'Are you sure you want to submit this quiz? You cannot change your answers after submitting.'
        );

        if (!confirmed) {
            event.preventDefault();
            return;
        }

        Object.keys(saveTimers).forEach(function(questionId) {
            clearTimeout(saveTimers[questionId]);
        });

        document.getElementById('submitQuizButton').disabled = true;
        document.getElementById('submitQuizButton').innerHTML =
            'Submitting... <span class="spinner-border spinner-border-sm"></span>';
    });
</script>

</body>
</html>
